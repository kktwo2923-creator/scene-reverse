# scene-daemon 行为等价重建

## 这是什么

Scene 的 `scene-daemon`（APK 内 `res/VN`）是一个**加壳的 Go 二进制**：全文件熵 8.0、只有 ELF 头与 note 是明文、两个 PT_LOAD 的 `p_offset` 都写成 0。静态无法还原其代码，因此本目录按**外部行为**重建了一个等价实现：

| 维度 | 依据 | 实现 |
|---|---|---|
| 传输协议 | `daemon_protocol.md`（a/f30.java、a/g30.java、a/y20.java） | TCP 127.0.0.1:8788，4 字节大端长度 + AES-256(Base64URL) |
| 命令集 | 同上（`daemon-version` / `activate` / `exec-shell`） | 三条全实现，另加 `fas-control` 便于单测 |
| FAS 控制律 | `REPORT.md` §4（fas-rs 4.9.1 源码 + N1 参数键） | 帧时间归一化 × kp + 温控/util 偏移 + margin |
| 配置 | `a/ze0.java`（features/fas*.conf）、`assets/fas_*.txt` | 读取 `features/fas.conf` 的 target_fps/margin/kp/温度阈值 |

## 运行

```sh
python3 scene_daemon.py --selftest        # 控制律 + 协议端到端
python3 scene_daemon.py --port 8788       # 起服务
python3 scene_daemon.py --port 8788 --config-dir /data/data/com.omarea.vtools/files/features
```

配套客户端：`../scene_daemon_client.py`（`version` / `shell` / `raw`）。

实测输出：

```
selftest passed: up=53999kHz down=-52200kHz exec='scene-reimpl'
reimpl-1.0 build=reimpl
e2e-ok
0
```

## 与原 daemon 的边界

- **等价的是行为，不是代码**：不包含原二进制任何片段。
- 原 daemon 的「核心分配 / sched_ext / 限频 / 旁路供电」在 native 侧，本重建尚未实现；它们的配置面（`features/limiter.conf`、`bypass_power.conf`、`perf_*.json`）已在 `extract/` 与 `REPORT.md` 中还原，可继续补。
- 原 daemon 以 root 运行；本原型不加降权，`exec-shell` 会执行任意命令（与原始行为一致）。
- 若后续在设备 root 环境 dump 到明文，应以 dump 结果替换本重建，而不是继续猜。
