# Scene 逆向源码包

样本：`Scene_N1 2026.10 Beta14.apk`（包名 com.omarea.vtools，6,036,576 B，
SHA-256 a046ee3ad38cd7faedb45df4c4dd3b6e77d2e14786bd7a4551906b05e095af72）
对照：`Scene 9.2.11.apk`（7,553,944 B）

## 目录

| 目录 | 内容 |
|---|---|
| `00_报告与文档` | 逆向报告、源码地图、类索引、daemon 协议、dore 对接分析、SoC CPU 配置总表 |
| `01_App源码_JADX反编译` | 2994 个 .java（jadx 1.5.1，全量反编译，未裁剪） |
| `02_App资源与DEX` | 反编译出的 resources/（AndroidManifest、res、assets、lib、classes.dex） |
| `03_daemon伪代码C` | 1243 个 .c/.h：从 res/VN（加壳 ELF）动态取出的逻辑重建 |
| `04_daemon重实现` | Python 版 daemon 协议客户端与重实现骨架 |
| `05_daemon分析产物` | 解包/修复后的 ELF、全量反汇编、字符串、xref 脚本 |
| `06_关键类摘录` | 手工标注的核心类（云配置、FAS、限频、前台侦测等） |
| `07_开源基线_vtools473` | Scene 开源基线 helloklf/vtools 4.7.3 源码（含 powercfg 全套） |
| `08_开源基线_fas-rs` | shadow3aaa/fas-rs 4.9.1 源码（FAS 控制律的公开参考实现） |
| `09_提取产物` | APK 资源提取、方法级转储、云端配置、SoC powercfg 原文 |
| `10_工具脚本` | 本次分析用的生成器/导出脚本，可重跑 |

## 关键结论（摘自 REPORT.md）

1. N1 是「App 前端 + 常驻 native daemon」：daemon 藏在 `res/VN`（1,892,688 B ELF64 AArch64，熵 8.0、无节表、常量运行时解密）。
2. FAS 是帧率闭环调度，N1 提供 系统 FEAS / Scene FAS / FAS Lite 三选一，另可外挂 fas-rs（写 `/dev/fas_rs/mode`）。
3. 控制律已还原：帧时间缓冲 → 目标帧率匹配 → margin/温控/util 修正 → P 控制量(kHz) → 簇约束 → 写 sysfs；
   默认 kp=0.0003，四档 margin 3/1/0/0 fps，温控阈值 80/90/95/95 ℃。
4. 配置从脚本迁到 `features/*.conf` 键值文件，旧 `/data/powercfg.sh`、`/data/powercfg.json` 仍兼容。
5. 云端调度配置走 `omarea.com/cloud-scheduler2`，AES-256-CBC，按 `machine` 下发 LP/HP/EP 三套；
   已在 `09_提取产物/cloud_profiles` 备齐 18 颗 SoC 全量解密结果。

## 说明

- 源码为 JADX 反编译产物：变量名混淆成 a/b/c，控制流可能被优化成 goto 形态，但结构与常量完整。
- `05_daemon分析产物/daemon_full.asm` 是 27 MB 全量反汇编，用文本编辑器打开会卡，建议 grep / less。
- 开源基线（vtools / fas-rs）已剔除 `.git`，只留工作树。
