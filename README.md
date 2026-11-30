# Scene 逆向工程 + scene-daemon 重实现

Scene（`com.omarea.vtools`）N1 版本的完整逆向工作区，以及按外部行为重写的自研
`scene-daemon`。两部分同仓维护：逆向产物提供协议、控制律与配置的全部依据，
`scene-daemon/` 是可直接运行的行为等价原型。

此外融合了两个上游公开仓库：`11_星野HoshinoScene`（工程重建 / native 与 eBPF
源码级还原 / daemon 架构级脱壳，MIT）与 `12_scheduler-n1_原理文档`
（Scene 作者的配置框架原理文档与全平台基线）。三个来源的定位、对应关系与
阅读顺序见 **[FUSION.md](FUSION.md)**。

## 样本

| 项目 | 值 |
|---|---|
| 主样本 | `Scene_N1 2026.10 Beta14.apk` |
| 包名 | `com.omarea.vtools` |
| 大小 | 6,036,576 B |
| SHA-256 | `a046ee3ad38cd7faedb45df4c4dd3b6e77d2e14786bd7a4551906b05e095af72` |
| 对照样本 | `Scene 9.2.11.apk`（7,553,944 B） |

## 目录结构

```
00_报告与文档/         逆向报告、源码地图、类索引、daemon 协议、dore 对接分析、SoC CPU 配置总表
01_App源码_JADX反编译/  2994 个 .java（jadx 1.5.1 全量反编译，未裁剪）
02_App资源与DEX/       resources/（AndroidManifest、res、assets、lib、classes.dex）
03_daemon伪代码C/      1243 个 .c/.h（res/VN 加壳 ELF 逻辑重建）
04_daemon重实现/       Python 版 daemon 协议客户端与重实现骨架（原始位置）
05_daemon分析产物/     解包/修复后的 ELF、全量反汇编、字符串、xref 脚本
06_关键类摘录/         手工标注的核心类（云配置、FAS、限频、前台侦测等）
07_开源基线_vtools473/ helloklf/vtools 4.7.3 源码（含 powercfg 全套）
08_开源基线_fas-rs/    shadow3aaa/fas-rs 4.9.1 源码
09_提取产物/           APK 资源提取、方法级转储、云端配置、SoC powercfg 原文
10_工具脚本/           本次分析用的生成器/导出脚本，可重跑
11_星野HoshinoScene/  上游工程重建：Gradle 工程源码、native/eBPF 源码级还原、
                      daemon 脱壳产物与工具链、反混淆工具（MIT）
12_scheduler-n1_原理文档/ 上游原理文档：19 篇配置格式说明 + LP/HP/EP 全平台基线
FUSION.md              三来源定位、目录映射、还原深度对照与阅读顺序
scene-daemon/          自研 daemon（04 的独立副本 + 依赖说明，可直接运行）
```

## 关键结论

1. N1 是「App 前端 + 常驻 native daemon」：daemon 藏在 `res/VN`
   （1,892,688 B ELF64 AArch64，熵 8.0、无节表、常量运行时解密）。
2. FAS 是帧率闭环调度，N1 提供 系统 FEAS / Scene FAS / FAS Lite 三选一，
   另可外挂 fas-rs（写 `/dev/fas_rs/mode`）。
3. 控制律已还原：帧时间缓冲 → 目标帧率匹配 → margin/温控/util 修正 →
   P 控制量(kHz) → 簇约束 → 写 sysfs；默认 kp=0.0003，四档 margin 3/1/0/0 fps，
   温控阈值 80/90/95/95 ℃。
4. 配置从脚本迁到 `features/*.conf` 键值文件，旧 `/data/powercfg.sh`、
   `/data/powercfg.json` 仍兼容。
5. 云端调度配置走 `omarea.com/cloud-scheduler2`，AES-256-CBC，按 `machine`
   下发 LP/HP/EP 三套；`09_提取产物/cloud_profiles` 备齐 18 颗 SoC 全量解密结果。

## scene-daemon（自研）

`scene-daemon/scene_daemon.py` 是按外部行为重建的等价实现，不包含原二进制
任何片段：

- 传输协议：TCP 127.0.0.1:8788，4 字节大端长度 + AES-256(Base64URL)
- 命令集：`daemon-version` / `activate` / `exec-shell`，另加 `fas-control` 便于单测
- FAS 控制律：帧时间归一化 × kp + 温控/util 偏移 + margin
- 配置：读取 `features/fas.conf` 的 target_fps/margin/kp/温度阈值

运行：

```sh
pip install pycryptodome
python3 scene-daemon/scene_daemon.py --selftest
python3 scene-daemon/scene_daemon.py --port 8788 \
  --config-dir /data/data/com.omarea.vtools/files/features
```

## 说明

- 01 为 JADX 反编译产物：变量名混淆成 a/b/c，控制流可能被优化成 goto 形态，
  但结构与常量完整。
- `05_daemon分析产物/daemon_full.asm` 是 27 MB 全量反汇编，建议 grep / less，
  不要整文件打开。
- 07 / 08 为上游开源项目（vtools 4.7.3、fas-rs 4.9.1）工作树快照，已剔除 `.git`，
  版权与许可归原作者。
