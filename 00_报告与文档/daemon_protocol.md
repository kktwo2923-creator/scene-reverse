# scene-daemon 协议（N1 2026.10 Beta14）

> 全部参数来自反编译源码，非猜测；括号内为源码位置。
> 客户端：`scene_daemon_client.py`（已内置下列参数，`--selftest` 可离线验证）。

---

## 1. 启动方式（`a/f30.java:O()`）

daemon 不是被 App 直接 `exec`，而是由 root shell 执行一个**脚本**，端口通过环境变量传入：

```sh
export port=<8788>
sh <daemon 脚本路径> 2>&1
sleep 0.3; echo -n 'PID:'; pidof scene-daemon
```

- 端口默认 `8788`（`a/f30.java:38  public static int c = 8788;`）
- 启动成功的判据：stdout 出现 `Scene-Daemon OK`，且能匹配 `PID:[0-9]+`（`a/f30.java:798`）
- 支持三种提权路径：`xsu`、`mqsas`、普通 root shell（`a/f30.java:766-772`）
- 失败重试：先 `killall scene-daemon` 再拉起（`a/f30.java:778`）

---

## 2. 传输层

| 项 | 值 | 证据 |
|---|---|---|
| 地址 | `127.0.0.1:<port>` | `a/f30.java:291` |
| 传输 | `SocketChannel`（TCP） | `a/f30.java:282` |
| 帧格式 | 4 字节**大端**长度 + payload | `a/f30.java:295`、`a/xk1.java:2935 z0()` |
| 加密 | AES/CBC/PKCS5Padding | `a/g30.java`（`b = "AES/CBC/PKCS5Padding"`） |
| 密钥 | `MD5(APK 签名证书 DER)` 的十六进制串（32 字节 → AES-256） | `com/omarea/Scene.java:95 f30.f = nv1.D(...)`；`a/nv1.java:D` 对 `Signature.toByteArray()` 做 MD5 hex |
| IV | `scene.omarea.com`（16 字节） | `a/g30.java`（`c` 的 int[] 解码） |
| 编码 | `Base64.URL_SAFE \| NO_WRAP \| NO_PADDING`（flags=11） | `a/f30.java:j()` |

本样本实测密钥：`34ea0e93b18c7df94decd663857bb3bf`
（证书 DER 719 B，取自 APK Signature Scheme v2；重签名的包需重新计算。）

---

## 3. 明文格式（`a/y20.java:i()`）

```
"@Api:" + pad(id, 20) + pad(command, 30) + content
```

- `id`：8 位 base36 随机串，用于响应匹配（`a/f30.java:N`）
- `pad`：不足补空格；**超过宽度时原样保留**（`a/am1.java:o2` 的实现如此，不截断）
- `command` / `content`：见下表

| command | 含义 | 参数 |
|---|---|---|
| `daemon-version` | 版本/构建时间 | 无 |
| `activate` | 激活/握手 | 内容串（`a/f30.java:g` 用 2500 ms 超时轮询，最多 6 s） |
| `exec-shell` | 执行 shell（daemon 以 root 运行） | 命令字符串；`l()` 带超时，`m()` 无超时 |

> `exec-shell` 等价于 **root 命令执行**。仅在自有设备、明确授权的情况下使用。

---

## 4. 客户端用法

```sh
python3 scene_daemon_client.py --selftest                 # 离线验证加解密
python3 scene_daemon_client.py version                    # 读 daemon 版本
python3 scene_daemon_client.py shell 'id; getenforce'     # root 命令
python3 scene_daemon_client.py --port 8788 --byteorder little raw <cmd> <content>
```

失败排查顺序：
1. `ConnectionRefused` → daemon 没起（Scene 未获 root、或 daemon 被系统杀）；
2. 连接成功但响应无法解密 → 包被重签名，按 §2 重算 MD5 密钥；
3. 响应为空/超时 → 先发 `activate` 握手，再发实际命令；
4. 大端解不出 → 用 `--byteorder little`（长度字段的字节序在少数 ROM 上可能不同）。

---

## 5. 已确认的边界

- 端口只在**启动脚本执行后**监听；App 冷启动时 daemon 不一定在跑（本机实测 8788 拒绝连接）。
- proot/Termux 内访问 `127.0.0.1` 取决于是否共享网络命名空间；本机实测为同一 loopback，但需 SELinux 允许 `untrusted_app` 连接该端口。
- 协议里的 AES 密钥绑定**签名证书**，换签名（重打包/魔改）会失效。
- 命令集只还原了 App 实际调用的 3 个；其余命令（如 FAS 参数写入）在 native 侧分发，静态不可见，可用 `exec-shell` 间接观察其效果（改 `/sys`、读 `features/*.conf`）。
