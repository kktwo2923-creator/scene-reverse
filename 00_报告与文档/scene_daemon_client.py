#!/usr/bin/env python3
"""scene-daemon 客户端（N1 2026.10 Beta14 协议）

协议来源（全部为反编译源码证据）：
  a/f30.java:38   port = 8788
  a/f30.java:41   f 由 Scene 初始化覆盖：MD5(APK 签名证书 DER) hex（a/nv1.java:D）
  a/y20.java:i    明文 = "@Api:" + pad(id,20) + pad(command,30) + content
  a/g30.java      alg  = AES/CBC/PKCS5Padding, IV = "scene.omarea.com"
  a/f30.java:j()  payload = Base64(URL_SAFE|NO_WRAP|NO_PADDING, AES(payload))
  a/f30.java:295  帧 = 4 字节长度 + 密文
  a/f30.java:l()  命令 "exec-shell"（带超时）、m() 无超时
  a/f30.java:o()  命令 "daemon-version"
  a/f30.java:g()  命令 "activate"

用法：
  python3 scene_daemon_client.py --port 8788 version
  python3 scene_daemon_client.py --port 8788 shell 'id; getenforce'
  python3 scene_daemon_client.py --port 8788 raw daemon-version
  python3 scene_daemon_client.py --selftest          # 离线验证加解密回环

注意：daemon 以 root 运行，`exec-shell` 等价于 root 命令执行。仅在自有设备上使用。
"""
import argparse
import base64
import socket
import struct
import sys

from Crypto.Cipher import AES
from Crypto.Util.Padding import pad, unpad

KEY = b"34ea0e93b18c7df94decd663857bb3bf"  # MD5(签名证书 DER)，见 a/nv1.java:D + com/omarea/Scene.java:95-97
IV = b"scene.omarea.com"
DEFAULT_PORT = 8788


def _b64(data: bytes) -> bytes:
    # Android Base64.NO_WRAP | NO_PADDING | URL_SAFE == 11
    return base64.urlsafe_b64encode(data).rstrip(b"=")


def _unb64(data: bytes) -> bytes:
    data = data.strip()
    return base64.urlsafe_b64decode(data + b"=" * (-len(data) % 4))


def encrypt(text: str) -> bytes:
    cipher = AES.new(KEY, AES.MODE_CBC, IV)
    return _b64(cipher.encrypt(pad(text.encode("utf-8"), 16)))


def decrypt(blob: bytes) -> str:
    cipher = AES.new(KEY, AES.MODE_CBC, IV)
    return unpad(cipher.decrypt(_unb64(blob)), 16).decode("utf-8", "replace")


def recv_exact(sock: socket.socket, n: int) -> bytes:
    buf = b""
    while len(buf) < n:
        chunk = sock.recv(n - len(buf))
        if not chunk:
            raise ConnectionError("daemon closed the connection")
        buf += chunk
    return buf


def _pad(text: str, width: int) -> str:
    """复刻 am1.o2：不足补空格；超过时原样返回（源码实现如此）。"""
    return text if len(text) >= width else text + " " * (width - len(text))


def _request_id() -> str:
    """复刻 a/f30.N：8 位 base36 随机串。"""
    alphabet = "0123456789abcdefghijklmnopqrstuvwxyz"
    return "".join(alphabet[int.from_bytes(__import__("os").urandom(1), "big") % 36]
                   for _ in range(8))


def request(host: str, port: int, command: str, content: str,
            timeout: float = 5.0, byteorder: str = "big") -> str:
    # 明文格式（a/y20.java:i）："@Api:" + pad(id,20) + pad(command,30) + content
    plain = "@Api:" + _pad(_request_id(), 20) + _pad(command, 30) + content
    payload = encrypt(plain)
    frame = struct.pack((">" if byteorder == "big" else "<") + "I", len(payload)) + payload
    with socket.create_connection((host, port), timeout=timeout) as sock:
        sock.settimeout(timeout)
        sock.sendall(frame)
        head = recv_exact(sock, 4)
        size = struct.unpack((">" if byteorder == "big" else "<") + "I", head)[0]
        if size <= 0 or size > 8 << 20:
            raise ValueError(f"unexpected response size {size}")
        body = recv_exact(sock, size)
    try:
        return decrypt(body)
    except Exception:
        return body.decode("utf-8", "replace")


def selftest() -> int:
    for text in ["@Api:" + _pad("ab12cd34", 20) + _pad("daemon-version", 30) + "",
                 "@Api:" + _pad("ab12cd34", 20) + _pad("exec-shell", 30) + "id; getenforce",
                 "中文测试"]:
        enc = encrypt(text)
        dec = decrypt(enc)
        assert dec == text, (text, dec)
        print(f"OK {text!r} -> {enc[:24]!r}… -> {dec!r}")
    print("selftest passed")
    return 0


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--host", default="127.0.0.1")
    ap.add_argument("--port", type=int, default=DEFAULT_PORT)
    ap.add_argument("--timeout", type=float, default=8.0)
    ap.add_argument("--byteorder", choices=["big", "little"], default="big")
    ap.add_argument("--selftest", action="store_true")
    sub = ap.add_subparsers(dest="action")
    sub.add_parser("version")
    p_raw = sub.add_parser("raw")
    p_raw.add_argument("command")
    p_raw.add_argument("content", nargs="?", default="")
    p_shell = sub.add_parser("shell")
    p_shell.add_argument("command")
    args = ap.parse_args()

    if args.selftest:
        return selftest()
    if args.action == "version":
        print(request(args.host, args.port, "daemon-version", "", args.timeout, args.byteorder))
    elif args.action == "shell":
        print(request(args.host, args.port, "exec-shell", args.command, args.timeout, args.byteorder))
    elif args.action == "raw":
        print(request(args.host, args.port, args.command, args.content, args.timeout, args.byteorder))
    else:
        ap.print_help()
    return 0


if __name__ == "__main__":
    sys.exit(main())
