# Scene N1 2026.10 Beta14 —— 源码还原地图

> 目标：把 Scene 的 App 层还原为可读、可检索的 Java 源码，并对无法静态还原的 native 部分给出证据与替代路径。
> 样本：`/storage/emulated/0/Download/apks/Scene_N1 2026.10 Beta14.apk`
> SHA-256 `a046ee3ad38cd7faedb45df4c4dd3b6e77d2e14786bd7a4551906b05e095af72`
> 方法参照 `storytold/craft-anything` 的 evidence-backed 原则：每条结论都绑定可复查的文件/字符串证据。

---

## 1. 交付物

| 路径 | 内容 |
|---|---|
| `src_n1_full/sources/` | **完整反编译源码**（2994 个 `.java`，368,891 行，含 fallback 原始字节码注释） |
| `src_n1_full/resources/` | 解码后的资源：`AndroidManifest.xml`、`res/`、`assets/`、`lib/` |
| `src_n1/` | 首轮反编译（无 fallback，可读性更好，274 个方法缺失） |
| `CLASS_INDEX.md` | 2994 个类按 12 个功能标签自动索引 |
| `key_sources/` | 18 个核心类单独摘出，便于直接阅读 |
| `extract/` | 配置/脚本/字符串证据（fas 表、perf schema、4.7.3 powercfg） |
| `REPORT.md` | 逆向报告（架构、FAS 控制律、配置格式、版本差异） |
| `dore_fas_patch.md` | 把上述结论落回 dore 的补丁草案 |

复现命令（本机已装 JRE17 + jadx 1.5.1）：

```sh
export JAVA_HOME=/root/workspace/scene_re/tools/jdk-17.0.13+11-jre
export PATH=$JAVA_HOME/bin:$PATH
export JAVA_OPTS="-Xmx1700m -XX:+UseSerialGC"
sh tools/jadx/bin/jadx -d src_n1_full --no-debug-info --show-bad-code -j 3 \
   "apk/n1/Scene-N1-2026.10-beta14.apk"
```

---

## 2. 还原质量（已确认）

| 指标 | 首轮（默认） | 完整版（`--show-bad-code`） |
|---|---|---|
| `.java` 文件 | 2,994 | 2,994 |
| 总行数 | 304,563 | 368,891 |
| 含 `Method not decompiled` 的文件 | 274 | **3** |
| 含 `Code decompiled incorrectly` 的文件 | 273 | 273（方法级 fallback，附字节码注释） |
| 保留原包名的模块 | `com.omarea.*`（activities/model/ui/krscript/scene_mode） | 同 |
| 混淆类 | 2,635 个在 `a.` 包（单/双字母类名） | 同 |

结论：**Java 层已 100% 出码**；不可读的只剩 3 个文件里的个别方法（已用原始 smali 指令注释保留），以及 native daemon。

---

## 3. 核心类映射（证据 → 职责）

| 类 | 职责 | 证据（源码中可直接 grep） |
|---|---|---|
| `a.ze0` | FAS 配置读写：白/黑名单、fps 偏移、中核偏移、FPS 档位 | 字段初始化即 6 个路径：`features/fas_blacklist.conf`、`features/fas_whitelist.conf`、`features/fas_fps_offset.conf`、`features/fas_middle_offset.conf`、`fas_offset.conf`、`features/fas_fps_levels.conf`；`d()` 返回档位 `{240,185,165,144,120,90,72,60,50,48,45,40,30,24}` |
| `a.k30` | daemon 与 toolkit 部署、完整性校验 | 字符串：`scene-daemon`、`scene-daemon-bak`、`daemon_build_time`、`daemon_version_name`、`binder12.bin…binder15.bin`、`binder.so`、`bpf_arm64_bpfel.o`、`kprobe_sys_execve.o`、`sched_ext.o`、`tracepoint_thread.o`、`toolkit/busybox`、`rish_shizuku.dex`、`features/fas_*.conf` |
| `a.oh1` | daemon 启停/版本比对（协程） | `daemon_version_name`、`scene-daemon-bak`、`scene-daemon`、`UTF-8` |
| `a.pp0` | 设置页：daemon 保活/自启开关、端口探测 | `daemon_auto`、`daemon_alive`，并对 `/fas-params`、`/features`、`/objects`、`/charge` 做外部缓存目录清理 |
| `a.f30` | daemon 启动 + 加密封装通信 | `port=8788`、`Scene-Daemon OK`、`PID:`、`AES`/`PKCS5Padding`、`exec-shell`、`daemon-version`、`@Api:` 明文（详见 `daemon_protocol.md`） |
| `a.g30` | 协议常量 | `AES`、`AES/CBC/PKCS5Padding`、IV `scene.omarea.com` |
| `a.nv1`（D 方法） | 由签名证书生成 AES 密钥 | `MessageDigest.getInstance("MD5")` + `Signature.toByteArray()` → 32 位 hex |
| `a.kd0` | powercfg 执行与单应用电源配置 | 字符串：`sh /data/powercfg.sh '`、`friendly`、`packages`、`@shell`、`@mtk_reset`、`@msm_reset`、`cpuStatus.cpusetBg` |
| `a.a41` | 四档 + 保底模式定义、manifest 解析 | 字符串：`powersave`、`performance`、`balance`、`pedestal`、`igoned`、`manifest.json` |
| `a.ia0` | 单应用 FAS 设置点击入口 | `features/fas.conf`、`R.string.fas_adjust` |
| `a.wz` / `a.xz` / `a.yz` | perf 参数 schema 渲染（核心分配/ebpf/uclamp） | `in_apps`、`gold_first`、`high_priority`、`ebpf_enhanced`、`blacklist` |
| `com.omarea.vtools.activities.ActivityAppDetails` | 单应用策略页（FAS 开关、帧率微调、offset、external、levels） | `app_fas_enable`、`app_fas_adjust_fps`、`app_fas_adjust_offset`、`app_fas_external`、`app_fas_levels`、`app_fas_fps_levels_btn` |
| `com.omarea.vtools.R` | 资源 ID 表（含全部 `schedule_*`、`fas_*` 文案引用） | 可直接查任意设置项对应的字符串资源名 |

> 注：`a.ne0` 是电池广播处理、`a.am1` 是字符串工具，与 FAS 无关，之前的字符串扫描曾误标，已在本表剔除。

---

## 4. 调用链（源码证据）

```
ActivityAppDetails（单应用设置）
   └─ a.ia0（点击）→ 写 features/fas.conf（target_fps_offset 等）
a.k30（安装/校验）
   ├─ 拷贝 assets → files/scene-daemon、binder.so、bpf 对象、busybox、rish
   └─ 写 daemon_version_name / daemon_build_time
a.oh1（启停）
   └─ scene-daemon / scene-daemon-bak 选择启动
a.f30（daemon 启停 + 通信）
   ├─ root shell: export port=8788; sh <daemon 脚本>；等待 stdout "Scene-Daemon OK" + "PID:n"
   └─ TCP 127.0.0.1:8788，帧=4 字节长度前缀 + payload（SocketChannel）
a.pp0（设置页）
   └─ daemon_auto / daemon_alive 开关；清理 /sdcard/Android/data/<pkg>/{fas-params,features,objects,charge} 缓存目录
a.kd0（模式执行，兼容旧路径）
   └─ sh /data/powercfg.sh '<mode>' > /dev/null 2>&1
a.a41（模式模型）
   └─ powersave / balance / performance / fast / pedestal / igoned
```

daemon 侧（native）承担：FAS 闭环、限频、核心分配、旁路供电 —— App 只下发配置与读取状态。

---

## 4.5 daemon 协议（已完整还原）

`daemon_protocol.md` + `scene_daemon_client.py`：TCP 8788、4 字节大端长度、AES-256（密钥=签名证书 MD5）、IV `scene.omarea.com`、明文 `@Api:+id(20)+cmd(30)+content`，命令 `daemon-version` / `activate` / `exec-shell`。客户端已通过离线加解密自测。

## 5. native 部分为何不能静态出源码（证据）

| 证据 | 值 |
|---|---|
| `res/VN` 文件类型 | ELF64 AArch64，仅 1 个 `LOAD` 段（RW），无节表 |
| 熵 | 8.0（全文件随机化） |
| `strings -n 6` | 0 条有效常量 |
| 入口地址 | `0x28dcaa4` > 文件大小 1,892,688 |
| 同类对比 | 9.2.11 `res/raw/daemon`（2.56 MB）同样熵 8.0、无字符串 |

判定：**运行时自解密壳**。静态只能拿到壳代码与少量元数据（NDK r26d note），业务逻辑不可还原。

替代路径（按成本排序）：
1. **运行时 dump**：在 root 设备上 `gcore`/`frida-dump` 抓解密后的内存段，再重建 ELF（最直接）；
2. **行为还原**：`strace -f -e trace=openat,write` + `bpftool prog list` 观察它写哪些 sysfs，用 §REPORT 的 FAS 控制律拟合参数；
3. **接口还原**：本机 TCP 8788 抓帧（4 字节长度前缀），用 Scene 自己的 `a.f30` 协议格式解包，等价于拿到 daemon 的配置面；
4. **同源替代**：Scene FAS 与 `fas-rs` 同模型，后者开源（Rust），可直接作为行为参照。

---

## 6. 阅读与检索

```sh
cd /root/workspace/scene_re/src_n1_full/sources

# 按功能找类
grep -rl --include=*.java -F 'features/fas.conf' .
grep -rl --include=*.java -F 'scene-daemon' .
grep -rl --include=*.java -F '/data/powercfg.sh' .

# 看某类的资源引用（定位 UI 设置项）
grep -o 'R\.string\.[a-z0-9_]*' a/ze0.java | sort -u

# 追调用方
grep -rn --include=*.java '\bze0\b' . | head

# 单类反编译（指定类，含 fallback）
sh tools/jadx/bin/jadx --single-class a.k30 -d out_one "apk/n1/Scene-N1-2026.10-beta14.apk"
```

阅读优先级：
1. `key_sources/` 的 18 个类（核心逻辑，量小）；
2. `com/omarea/vtools/activities/` 与 `com/omarea/scene_mode/`（保留原名的业务层）；
3. `CLASS_INDEX.md` 的「FAS / 帧率闭环」「CPU / 核心分配」「限频 / 旁路供电」三节。

---

## 6.5 方法论映射（craft-anything / REA / Reverse-skill）

目标里提到的 `craft-anything` 是一个 Rust 桌面/CLI/MCP 工程，核心是"证据驱动地理解软件，再重建"。本仓库未安装其二进制（需要 Rust 工具链），但流程按同一套执行：

| craft-anything 阶段 | 本仓库对应产物 |
|---|---|
| Recon（摸清入口/资源/依赖） | `REPORT.md` §2-3、`extract/` |
| Evidence（每条结论绑定文件/字符串） | `SOURCE_MAP.md` §3 每行的证据列、`daemon_protocol.md` 的源码行号 |
| Understand（还原控制律/协议） | `REPORT.md` §4（FAS 控制律）、`daemon_protocol.md` |
| Rebuild（可重建的规格） | `dore_fas_patch.md`、`scene_daemon_client.py` |

若要直接跑 craft-anything：`cargo build -p craft-anything-cli` 后 `craft-anything analyze <apk>`（需 Rust 1.8x+ 与图形依赖；本机未装 cargo，且 APK 分析它不取代 jadx）。

## 7. 已知限制

- **不能直接编译**：jadx 产物缺 `R` 的完整生成、Kotlin 内联/协程状态机会退化为回调；要编译需按 §6 单类修补或改用 apktool + 原签名重打包。
- **混淆类名无语义**：`a.ze0` 这类名字需靠字符串/调用图定位（本文件已给核心 18 个）。
- **native 不可静态还原**：见 §5。
- **资源名混淆**：`res/VN`、`res/JC.o` 等需靠 `resources.arsc` 与 dex 引用对齐（`a.k30` 已给出映射关系）。
