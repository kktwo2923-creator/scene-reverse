# 融合说明 — 三个来源如何拼成一份完整资料

本仓库不是单一来源：`00`～`10` 是本机对 Scene N1 的原始逆向，`11`～`12` 是从两个
上游公开仓库融合进来的工程重建与原理文档。三者时间点、样本版本、还原深度都不同，
这里说明各自定位、对应关系与阅读顺序，避免把不同来源的结论混为一谈。

## 一、来源清单

| 编号 | 来源 | 类型 | 许可 | 快照 |
|---|---|---|---|---|
| `00`～`10` | 本机逆向（Scene_N1 2026.10 Beta14，SHA-256 `a046ee3a…`） | jadx 全量反编译 + daemon 伪代码 + Python 重实现 | 自有整理 | 2026-11-18 |
| `11_星野HoshinoScene` | https://github.com/xingyeovo/HoshinoScene-oss | Gradle 工程重建 + native/eBPF 源码级还原 + daemon 架构级脱壳 + 反混淆工具链 | MIT | 2026-10-10 |
| `12_scheduler-n1_原理文档` | https://github.com/helloklf/scheduler-n1 | Scene 作者公开的配置框架原理文档 + 各平台配置基线 | 未声明 | 2026-11-14 |
| `scene-daemon` | 本仓库自研 | 按外部行为重写的 Python daemon 原型 | 自有 | 2026-11-30 |

## 二、同一件事在三个来源里的位置

| 主题 | 本仓库（逆向） | 星野（工程重建） | scheduler-n1（原理） |
|---|---|---|---|
| App 源码 | `01_App源码_JADX反编译/`（2994 java，未重构） | `app/src/main/java/`（可编译工程，L1 自有 174 类 + L2 混淆 2554 类） | — |
| native 库 | `03_daemon伪代码C/` 中的重建片段 | `11/native/src/`（`libnative-lib.so` 的 C++ 源码级还原） | — |
| eBPF | `03_daemon伪代码C/`、`05_daemon分析产物/` | `11/native/bpf/`（3 个 .o 的 C 源码还原 + BTF/reloc/symbol 分析） | — |
| scene-daemon 本体 | `05_daemon分析产物/`（ELF、27MB 反汇编、字符串） | `11/native/prebuilt-binaries/daemon/unpack/daemon.unpacked`（6.58MB 脱壳 Go 二进制 + 脱壳工具链） | — |
| daemon 协议 / 控制律 | `00_报告与文档/daemon_protocol.md`、`REPORT.md §4` | `11/docs/RECOVERY.md`（工程还原方法） | `12/docs/fas.md`（FAS 配置口径） |
| 配置格式 | `09_提取产物/cloud_profiles/`（18 颗 SoC 解密结果） | `11/native/prebuilt-binaries/scripts/`（res/raw 原文） | `12/docs/*.md`（19 篇权威定义）+ `12/1.0/`（LP/HP/EP 三大档全平台基线） |
| 云配置解密 | `00_报告与文档/` | — | — |
| 工具链 | `10_工具脚本/`（导出/生成器） | `11/tools/`（jadx 反混淆、R 映射、工程修复 90+ 脚本） | — |

## 三、还原深度对照（重要）

| 对象 | 本仓库 | 星野 | 合计结论 |
|---|---|---|---|
| `libnative-lib.so` | 未单独还原 | **源码级**（反汇编 + rodata 交叉定位） | 以星野为准 |
| 3 个 eBPF `.o` | 仅字符串/引用分析 | **源码级**（`kprobe_sys_execve.c` ~99%、`scheduler_fas_bpf.c` ~97%、`tracepoint_thread.c` 语义等价 ~90%） | 以星野为准 |
| `scene-daemon`（Go） | 行为级重实现（Python） | **架构级**（脱壳成品 + 模块聚类，函数名/包名未恢复） | 二进制看星野，行为看本仓库 `scene-daemon/` |
| App Java 层 | 全量反编译（未重构） | 可编译工程（已重构/补全） | 查实现看本仓库，编译验证看星野 |

> 星野 `native/ARCHITECTURE.md` 明确声明 daemon 只做到「架构级」，不声称源码还原；
> 本仓库 `scene-daemon/` 同样只做行为等价。两者都不应被引用为「daemon 源码」。

## 四、建议阅读顺序

1. **先看原理**：`12_scheduler-n1_原理文档/docs/0index.md` → `cpuset.md` → `features.md`
   → `cpu_freq.md` → `fas.md`（建立配置模型）。
2. **再看 App 实现**：`01_App源码_JADX反编译/` 配合 `06_关键类摘录/` 与
   `00_报告与文档/SOURCE_MAP.md` 定位类。
3. **看 native / eBPF**：`11_星野HoshinoScene/native/ARCHITECTURE.md` →
   `native/src/native-lib.cpp` → `native/bpf/src/*.c`。
4. **看 daemon**：`00_报告与文档/daemon_protocol.md` →
   `11_星野HoshinoScene/native/prebuilt-binaries/daemon/`（脱壳产物与工具链）→
   `05_daemon分析产物/`（反汇编/字符串）→ `scene-daemon/`（可运行的行为等价原型）。
5. **对照配置**：`12/1.0/{lp,hp,ep}/` 与 `09_提取产物/cloud_profiles/` 逐平台比对。

## 五、许可与引用

- `11_星野HoshinoScene/`：MIT License（版权 2026 星野Scene），原 `LICENSE` 已保留在目录内。
- `12_scheduler-n1_原理文档/`：上游未声明许可，仅作学习研究引用，版权归 helloklf。
- `07_开源基线_vtools473/`、`08_开源基线_fas-rs/`：各自上游许可，已剔除 `.git`。
- 其余（`00`～`06`、`09`、`10`、`scene-daemon/`）为本仓库整理/自研内容。

## 六、星野仓库未纳入的部分

融合时只取文档、native 还原、daemon 脱壳与工具链，以下部分**有意未复制**
（体积大或与既有目录重复），需要时直接取上游：

| 上游路径 | 体量 | 未纳入原因 |
|---|---|---|
| `app/` | 4905 文件（约 30 MB） | 可编译 Gradle 工程，与 `01_App源码_JADX反编译/` 内容重叠；星野版已做重构补全，构建验证请用上游 |
| `decompiled/*.7z` | 2 × 4.7 MB | 各版本完整反编译归档，与 `01`、`02` 重复 |
| `release/` | — | APK 产物归档，非源码 |
| `signing/` | — | 仅 `README.md` 纳入，签名材料不入库 |
| `gradle/`、根级构建脚本 | — | 属于 `app/` 构建配套 |

如上游更新，重新同步目标目录并在本文件记录快照日期即可。
