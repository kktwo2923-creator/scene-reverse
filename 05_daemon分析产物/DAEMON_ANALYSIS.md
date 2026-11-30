# scene-daemon 脱壳与结构还原（N1 2026.10 Beta14）

> 样本：`res/VN`（1,892,688 B，UPX 变体加壳）
> 运行时：PID 11656，`/data/user/0/com.omarea.vtools/files/scene-daemon`，uid 0，SELinux `u:r:ksu:s0`（KernelSU）
> 产物：`daemon_full.bin`（6,076,032 B，已解压可执行 ELF）、`daemon_strings.txt`（4,461 条）、`daemon_full.asm`（反汇编）

---

## 1. 脱壳过程（可复现）

1. **静态失败**：文件熵 8.0、只有 ELF 头明文、两个 `PT_LOAD` 的 `p_offset` 都是 0、`upx -d` 报 `NotPackedException`（自定义 UPX 变体）。
2. **运行时定位**：`/proc/11656/maps` 里出现
   - `r--p /data/.../scene-daemon`（4 KB，壳头）
   - `r-xs /memfd:upx (deleted)`（2.9 MB，**解压后的代码段**）
   - `r--p anon`（3 MB，**解压后的 ELF 头 + 只读数据**）
3. **取内存**：root agent（`u:r:ksu:s0`）通过 `/proc/11656/map_files/<range>` 直接复制映射文件，拿到
   - `memfd_code.bin` 2,994,176 B（代码段）
   - `daemon_unpacked.bin` 3,084,288 B（含 ELF header 的只读段）
4. **拼装**：按 ELF program headers 拼接 `LOAD#0`（0x2f0680）+ `LOAD#1`（0x2d9ac0）→ `daemon_full.bin`
   校验：ELF64 DYN / EM_AARCH64 / entry `0x2f1680` / 11 个 program headers；入口反汇编为合法 ARM64（`stp/strb/bl/b`）。

---

## 2. 二进制画像

| 项 | 值 |
|---|---|
| 语言/版本 | **Go 1.24.0**（`go1.24.0` 字符串；运行时符号 `runtime.main` 等齐全） |
| 混淆 | **garble**：包/函数名随机化（`Bubaq5.BWamQ3NX0`、`A4Ea3Pe9KzB/cgroup.go`），但 **225 个 `.go` 文件名保留** |
| 体积 | 解压后 6.0 MB（代码段 2.9 MB） |
| 依赖 | `cilium/ebpf`（BTF/kfunc/struct_ops、sched_ext）、cgroup、AES/ed25519/chacha8（网络协议与签名校验） |
| 加壳 | 自定义 UPX 变体（memfd 自解压） |

`pclntab` 的 magic 未在已 dump 的段中出现（可能落在未导出的 RW 段），因此**函数名表不可直接读**；但字符串池、文件表、sysfs 路径都是明文。

---

## 3. 功能清单（字符串证据）

| 模块 | 证据字符串 |
|---|---|
| **FAS 引擎** | `Scene FAS`、`Scene FAS Lite`、`Native FAS`、`fas_engine`、`fas_scheduler`、`features/fas.conf`、`features/fas_whitelist.conf`、`features/fas_blacklist.conf`、`features/fas_fps_offset.conf`、`features/fas_fps_levels.conf`、`features/fas_idle_fps.conf`、`features/fas_target_fps.conf`、`FAS STOP`、`FAS [OFF], overheating!`、`The target frame rate has increased.`、`FAS has been disabled for this game`、`Downloading, FAS paused` |
| **限频** | `CPU Limiters`、`Limiter`、`max_cpus`、`min_cpus`、`features/limiter.conf`、`limiter_in_apps`、`limiter_in_games` |
| **核心分配** | `HeaviestCores`、`HeaviestThread`、`ThreadOverride`、`gold_first`、`CoreCtl`、`core_ctl_0/4/6/7`、`/core_ctl/min_partial_cpus`、`sched_assist_enabled` |
| **sched_ext / BPF** | `sched_ext`、`sched_scx`、`scx_bpf_*`、`struct_ops`、`[scx] attached`、`kprobe`/`uprobe`/`fentry`、`bpftool` 风格错误、`ZLoader causes Scene FAS to fail to load ebpf program.` |
| **温控** | `TEMP_AWARE`、`cpu_temp_check`、`thermal_limit_refresh_rate`、`/proc/driver/thermal/tzcpu|tzwmt|tzbts|tzbattery`、`/sys/module/pandora_kfas/parameters/*` |
| **刷新率** | `features/refresh_rate.conf`、`vsyncRate=`、`/sys/class/drm/card0-sde-crtc-0/measured_fps`、`dumpsys display` |
| **旁路供电** | `Bypass power supply [ON/OFF]`、`features/bypass_power.conf`、`/sys/class/qcom-battery/input_suspend` |
| **内存/ZRAM** | `/dev/memcg`、`memory.force_swapout_percent`、`/sys/block/zram0/*`、`cm_mgr_enable` |
| **进程/前台** | `mFocusedWindow`、`ActivityRecord{`、`com.miui.freeform`、`/proc/<pid>/stat`、`/proc/<pid>/task/*/comm` |
| **命令集** | `daemon-version`、`activate`、`exec-shell`、`get-kernel-prop`、`set-kernel-prop`、`get-prop`、`set-prop`、`shell-bg-cancel`、`adb-monitor-*`、`install-*`、`app-backup`、`pull-*`、`path-zip/unzip`、`share-stop` |
| **协议** | `@Api:`、`127.0.0.1:`、`ListenTCP error`、`Client disconnected: pid=%d pkg=%s`、`json:` 系列（JSON 载荷） |

---

## 4. 协议（与 App 侧一致）

- TCP `127.0.0.1:8788`，4 字节大端长度 + AES-256(Base64URL) 载荷
- 密钥 = APK 签名证书 DER 的 MD5（`34ea0e93…b3bf`），IV `scene.omarea.com`
- 明文 `@Api:` + id(20) + command(30) + content
- 已确认命令：`daemon-version`、`activate`、`exec-shell`（详见 `../daemon_protocol.md`）

---

## 5. 还原程度与边界

| 层 | 状态 |
|---|---|
| 字符串/配置/sysfs 面 | **完整**（4461 条字符串、225 个源文件名） |
| 模块划分 | **完整**（上表） |
| 控制流（函数边界） | 需反汇编逐点分析；garble 后无函数名，只能按 xref 重建 |
| Go 源码 | **不可完整还原**：编译优化 + 标识符混淆 + 无 DWARF；只能得到"行为等价重建" |
| 协议/命令 | **完整可用**（客户端已跑通） |

---

## 6. 复现命令

```sh
# 1) 起 root agent（MT 里执行一次）
# 2) 从 map_files 取映射
cat > /sdcard/scene_daemon/cmd.sh <<'SH'
PID=$(pidof scene-daemon)
for f in /proc/$PID/map_files/*; do
  case "$(readlink "$f")" in *memfd:upx*|*scene-daemon*)
    cp "$f" "/sdcard/scene_re_mapfiles_$(basename "$f").bin";; esac; done
SH
# 3) 拼接（LOAD#0 0x2f0680 + LOAD#1 0x2d9ac0）
python3 - <<'PY'
a=open("daemon_unpacked.bin","rb").read()[:0x2f0680]
m=open("memfd_code.bin","rb").read()
open("daemon_full.bin","wb").write(a+m)
PY
# 4) 校验
readelf -h daemon_full.bin | head -6
```

---

## 7. 下一步（可选）

1. 反汇编 `daemon_full.asm`，按 `features/*.conf` 与 sysfs 字符串做 xref，定位 FAS 更新函数与 limiter 写入点；
2. 从 `runtime.moduledata`（`0xef380` 附近）恢复 `types`/`itab`，配合 GoReSym 类工具还原类型名；
3. 补齐 dump 中缺的 RW 段（LOAD#2/#3）后重跑 pclntab 解析，可恢复被 garble 保留的运行时函数名。

---

## 附录：Ghidra 反编译尝试（服务器 43.131.227.76）

- 环境：Ghidra 11.3.2 + JDK 21，`-Xmx1400M`，2 核 / 1.9 GB + 6 GB swap
- 输入：`daemon_fixed.bin`（手工重建 section headers 的版本）
- 结果：分析完成，但对 19 个关键地址全部返回 `no function at 0x...`
  - 原因：手工构造的节表 + PIE 基址使 Ghidra 的函数识别没有覆盖 `.text`（反汇编分析产生了大量 pcode 错误），不是地址错误
- 结论：Ghidra 这条线在该环境（2 GB 内存、无调试信息、garble 混淆）收益低于预期
- 替代产物：`daemon_pseudo_c/`（craft-anything 内置反编译器，1242 个函数、98,502 行伪 C）
  - 生成命令：`craft-anything-cli --deep native-source-folder-write daemon_fixed.bin --folder daemon_pseudo_c`
- 若要继续 Ghidra：先在 8 GB+ 内存机器上用原始 `daemon_full3.bin`（不重建节表）加载，手动指定 image base = 0，再跑 `analyzeHeadless` 并 `-postScript` 按入口点反编译
