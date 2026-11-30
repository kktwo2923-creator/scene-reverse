#!/usr/bin/env python3
"""scene-daemon 行为等价重建（原型）

依据（全部来自本仓库的分析，非猜测）：
  * 协议：daemon_protocol.md / a/f30.java（TCP 8788、4B 大端长度、AES-256、@Api: 明文）
  * 控制律：REPORT.md §4（fas-rs 4.9.1 源码 + N1 参数键）
  * 配置：a/ze0.java（features/fas*.conf）、assets/fas_*.txt

与原 daemon 的差别：
  * 原 daemon 是加壳 Go 二进制（res/VN），本文件是按外部行为重建的 Python 原型；
    不包含原二进制的任何代码，等价性靠协议/控制律/配置三项对齐。
  * 仅实现 daemon-version / activate / exec-shell 三条已确认命令。

运行：
  python3 scene_daemon.py --port 8788 --config-dir /data/data/com.omarea.vtools/files/features
  python3 scene_daemon.py --selftest        # 本地起服务 + 自测协议

安全：exec-shell 会执行任意命令（原 daemon 以 root 运行）。默认只监听 127.0.0.1。
"""
import argparse
import base64
import os
import socket
import struct
import subprocess
import sys
import threading
import time
from dataclasses import dataclass, field

from Crypto.Cipher import AES
from Crypto.Util.Padding import pad, unpad

KEY = b"34ea0e93b18c7df94decd663857bb3bf"  # MD5(签名证书 DER)
IV = b"scene.omarea.com"
VERSION = "reimpl-1.0"


# ---------------------------------------------------------------- 协议层

def encrypt(text: str) -> bytes:
    return base64.urlsafe_b64encode(
        AES.new(KEY, AES.MODE_CBC, IV).encrypt(pad(text.encode(), 16))).rstrip(b"=")


def decrypt(blob: bytes) -> str:
    blob = blob.strip()
    blob += b"=" * (-len(blob) % 4)
    return unpad(AES.new(KEY, AES.MODE_CBC, IV).decrypt(base64.urlsafe_b64decode(blob)), 16).decode(
        "utf-8", "replace")


def recv_exact(conn: socket.socket, n: int) -> bytes:
    buf = b""
    while len(buf) < n:
        chunk = conn.recv(n - len(buf))
        if not chunk:
            raise ConnectionError("peer closed")
        buf += chunk
    return buf


def parse_plain(plain: str) -> tuple[str, str, str]:
    """@Api: + id(20) + command(30) + content"""
    body = plain[len("@Api:"):] if plain.startswith("@Api:") else plain
    rid, rest = body[:20], body[20:]
    command, content = rest[:30].strip(), rest[30:]
    return rid.strip(), command.strip(), content


# ---------------------------------------------------------------- FAS 控制器

@dataclass
class FasParams:
    target_fps: float = 60.0
    margin_fps: float = 1.0
    kp: float = 0.0003
    temp_thresh_c: float = 90.0
    temp_step: float = 0.1
    util_low: float = 0.10
    util_mid: float = 0.55
    util_high: float = 0.65
    offset_min: float = -3.0


@dataclass
class FasState:
    target_offset: float = 0.0
    last_control_khz: int = 0
    last_frame_ms: float = 0.0
    jank: bool = False
    sample_ts: float = field(default_factory=time.time)


class FasController:
    """帧时间闭环：control = (frame_ms - budget_ms) * kp，budget = 1000/(target+offset-margin)"""

    def __init__(self, params: FasParams):
        self.p = params
        self.s = FasState()

    def update_offset(self, util: float, temp_c: float, dt_s: float) -> None:
        s, p = self.s, self.p
        step = p.temp_step * max(dt_s, 0.0)
        if p.temp_thresh_c > 0 and temp_c >= p.temp_thresh_c:
            s.target_offset -= step
        else:
            s.target_offset += step
        if util >= 0.0:
            if util <= p.util_low:
                s.target_offset = 0.0
            elif util <= p.util_mid:
                s.target_offset -= step
            elif util >= p.util_high:
                s.target_offset += step
        s.target_offset = max(p.offset_min, min(0.0, s.target_offset))

    def control_khz(self, frame_ms: float) -> int:
        """帧时间先按目标帧率归一化到 1 s 预算，再乘 kp（ns→kHz）。

        fas-rs: control = (last_frame * adjusted_target - 1s) * kp，单位 kHz。
        等价写法：(frame_ms * adjusted - 1000) * kp * 1e6。
        """
        p, s = self.p, self.s
        adjusted = max(0.0, min(p.target_fps, p.target_fps + s.target_offset)) - p.margin_fps
        s.last_frame_ms = frame_ms
        if adjusted <= 0:
            s.last_control_khz = 0
        else:
            s.last_control_khz = int((frame_ms * adjusted - 1000.0) * p.kp * 1e6)
        return s.last_control_khz


# ---------------------------------------------------------------- 命令层

def load_conf(path: str) -> dict:
    out = {}
    try:
        with open(path, encoding="utf-8", errors="replace") as f:
            for line in f:
                line = line.strip()
                if not line or line.startswith("#") or "=" not in line:
                    continue
                k, v = line.split("=", 1)
                out[k.strip()] = v.strip()
    except OSError:
        pass
    return out


def fas_params_from_dir(path: str) -> FasParams:
    p = FasParams()
    conf = load_conf(os.path.join(path, "fas.conf"))
    for key, attr, cast in (
        ("target_fps", "target_fps", float), ("margin_fps", "margin_fps", float),
        ("kp", "kp", float), ("core_temp_thresh", "temp_thresh_c", float),
        ("temp_step", "temp_step", float),
    ):
        if key in conf:
            try:
                setattr(p, attr, cast(conf[key]))
            except ValueError:
                pass
    return p


def handle_command(command: str, content: str, ctl: FasController) -> str:
    if command == "daemon-version":
        return f"{VERSION} build=reimpl"
    if command == "activate":
        return "Scene-Daemon OK"
    if command == "exec-shell":
        try:
            out = subprocess.run(content, shell=True, capture_output=True, text=True,
                                 timeout=10)
            return (out.stdout + out.stderr)[-65536:]
        except subprocess.TimeoutExpired:
            return "timeout"
        except Exception as e:  # noqa: BLE001
            return f"error: {e}"
    if command == "fas-control":  # 扩展：直接测控制律
        try:
            return str(ctl.control_khz(float(content)))
        except ValueError:
            return "error"
    return f"unknown command: {command}"


def serve_client(conn: socket.socket, ctl: FasController) -> None:
    try:
        size = struct.unpack(">I", recv_exact(conn, 4))[0]
        if size <= 0 or size > (8 << 20):
            return
        plain = decrypt(recv_exact(conn, size))
        rid, command, content = parse_plain(plain)
        reply = handle_command(command, content, ctl)
        payload = encrypt({"id": rid, "result": reply} and reply)
        conn.sendall(struct.pack(">I", len(payload)) + payload)
    except Exception:  # noqa: BLE001
        pass
    finally:
        conn.close()


# ---------------------------------------------------------------- 自测

def selftest() -> int:
    p = FasParams()
    ctl = FasController(p)
    # 帧时间 20ms（50fps）对 60fps 目标应给出正控制量（升频）
    up = ctl.control_khz(20.0)
    down = ctl.control_khz(14.0)
    assert up > 0 > down, (up, down)
    # 温控：连续高于阈值应把 offset 压到 -3
    for _ in range(60):
        ctl.update_offset(0.5, 95.0, 1.0)
    assert ctl.s.target_offset <= -2.9, ctl.s.target_offset
    for _ in range(60):
        ctl.update_offset(0.05, 70.0, 1.0)
    assert ctl.s.target_offset == 0.0, ctl.s.target_offset

    srv = socket.socket()
    srv.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    srv.bind(("127.0.0.1", 0))
    srv.listen(1)
    port = srv.getsockname()[1]
    threading.Thread(target=lambda: serve_client(srv.accept()[0], ctl), daemon=True).start()

    plain = "@Api:" + "ab12cd34".ljust(20) + "exec-shell".ljust(30) + "echo scene-reimpl"
    payload = encrypt(plain)
    cli = socket.create_connection(("127.0.0.1", port), timeout=5)
    cli.sendall(struct.pack(">I", len(payload)) + payload)
    n = struct.unpack(">I", recv_exact(cli, 4))[0]
    result = decrypt(recv_exact(cli, n))
    assert "scene-reimpl" in result, result
    print(f"selftest passed: up={up}kHz down={down}kHz exec={result.strip()!r}")
    srv.close()
    return 0


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--host", default="127.0.0.1")
    ap.add_argument("--port", type=int, default=8788)
    ap.add_argument("--config-dir", default="")
    ap.add_argument("--selftest", action="store_true")
    a = ap.parse_args()
    if a.selftest:
        return selftest()
    params = fas_params_from_dir(a.config_dir) if a.config_dir else FasParams()
    ctl = FasController(params)
    srv = socket.socket()
    srv.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    srv.bind((a.host, a.port))
    srv.listen(16)
    print(f"scene-daemon(reimpl) listening {a.host}:{a.port} kp={params.kp} "
          f"target={params.target_fps} margin={params.margin_fps}")
    while True:
        conn, _ = srv.accept()
        threading.Thread(target=serve_client, args=(conn, ctl), daemon=True).start()


if __name__ == "__main__":
    sys.exit(main())
