# Scene 逆向报告（N1 2026.10 Beta14）

> 样本：`/storage/emulated/0/Download/apks/Scene_N1 2026.10 Beta14.apk`
> SHA-256 `a046ee3ad38cd7faedb45df4c4dd3b6e77d2e14786bd7a4551906b05e095af72`（6,036,576 B）
> 包名 `com.omarea.vtools`，manifest `versionName="N1 2026.10 Beta14"`
> 对照样本：APKPure `Scene 9.2.11`（versionCode 920260406，7,553,944 B，SHA-256 `ce0b08ac…40657`）
> 源码对照：`helloklf/vtools` @ `d735955`（4.7.3，GPLv3）、`shadow3aaa/fas-rs` @ `09ba876`（4.9.1，GPLv3）
> 提取产物：`/root/workspace/scene_re/extract/`；方法级转储：`extract/n1_methods.txt`、`extract/dex_methods.txt`

---

## 0. 结论

1. **N1 仍是"App 前端 + 常驻 native daemon"架构**，但 daemon 被改名藏进资源：`res/VN`（1,892,688 B，ELF64 AArch64）就是 `scene-daemon`，静态加壳（熵 8.0、只有 1 个 RW LOAD 段、可打印字符串为 0），逻辑只能动态取。
2. **Scene FAS 是 9.x 引入的帧率感知调度**，N1 把它做成三选一：系统 FEAS / Scene FAS / Scene FAS Lite，另可外挂第三方 `fas-rs`（写 `/dev/fas_rs/mode`）。这三者是同一控制模型的三种落地。
3. **FAS 控制律已完整还原**（依据同源开源实现 fas-rs 4.9.1 + N1 dex 参数键交叉验证）：帧时间缓冲 → 目标帧率匹配 → margin/温控/util 修正 → P 控制量(kHz) → 簇频率约束 → 写 sysfs。默认 `kp=0.0003`，四档 margin `3/1/0/0 fps`，温控阈值 `80/90/95/95 ℃`。
4. **N1 新增 sched_ext 落地**：BPF 对象从 2 个（`bpf_arm64_bpfel.o`、`kprobe_sys_execve.o`）扩到 4 个（新增 `sched_ext.o`、`tracepoint_thread.o`），对应更新日志"8E5 使用 EP 时自动禁用 sched_ext"。
5. **配置从脚本迁移到 `features/*.conf` 键值文件**：`fas.conf / fas_whitelist.conf / fas_blacklist.conf / fas_fps_offset.conf / fas_middle_offset.conf / fas_fps_levels.conf / fas_idle_fps.conf / bypass_power.conf / limiter.conf`。旧 `/data/powercfg.sh` 与 `/data/powercfg.json` 仍兼容。
6. **前台识别改为 daemon 层窗口监测**（N1 文案："daemon层窗口监测和无障碍服务，建议只开启其中一个"），即不再强依赖 AccessibilityService —— 这正是 dore 这类自研进程需要补的机制。

---

## 1. 版本谱系与架构演进

| 版本 | 形态 | 调度核心 | 关键差异 |
|---|---|---|---|
| 4.7.3（开源） | 纯 App + shell | `/data/powercfg.sh <mode>`，四档固定脚本 | 场景=前台包名→模式映射；strict 模式把 `top_app` 传给脚本 |
| 9.2.11 | App + `scene-daemon`（`res/raw/daemon`，2.56 MB） | Scene FAS / FEAS / fas-rs；旧脚本兼容 | 新增 `powercfg.json`、perf 参数 schema、核心分配、bypass power |
| **N1 2026.10 Beta14** | App + `scene-daemon`（`res/VN`，1.89 MB） | 同上 + sched_ext + 多档目标帧率 | daemon 更名藏资源、配置迁 `features/*.conf`、daemon 层窗口监测、FAS 多档 FPS |

演进主线：**固定档位脚本（4.x）→ 帧率闭环（9.x）→ 帧率闭环 + BPF 调度/线程级分配（N1）**。

---

## 2. N1 包结构（已确认）

```
classes.dex                  3,230,772 B  3,121 类（9.2.11 为 3,815,104 B / 4,403 类）
resources.arsc               1,000,008 B  资源名混淆（res/VN、res/JC.o、res/8L.dex …）
assets/                       无 res/raw 目录（9.2.11 的 perf_*.json、rish、up 全在 res/raw）
  fas_whitelist.txt          14 项，值为 1/0（0=不启用）
  fas_blacklist.txt          com.tencent.tmgp.dfm=1、com.fastshare.remoteplay=1
  fas_fps_offset.txt         pubgmhd=auto、明潮=-20、cod=-10、dfm=-20（单位 fps）
  fas_idle_fps.txt           cod=10、dfm=30（空闲目标帧率，N1 新增）
  custom.json / custom_fas.json   version "N1 Customized"/versionCode 10000/features.fas=true
  fps.html                   FAS 帧率会话可视化页（WebView）
  toolkit/busybox            826,152 B ELF
  ksu.zip                    KernelSU 模块
res/VN                       1,892,688 B ELF64 AArch64 = scene-daemon（加壳）
res/JC.o 62,152 B / res/iW.o 57,960 B / res/P2.o 4,832 B / res/26.o 2,848 B  ELF（BPF/辅助）
res/8L.dex                   59,672 B = rish（Shizuku shell）dex
lib/arm64-v8a/libnative-lib.so  外壳加载器
```

**daemon 判定依据**（三条独立证据）：
- dex 中 `scene-daemon` / `scene-daemon-bak` / `daemon_build_time` / `daemon_version_name` 由安装类（`La/k30;`）写入，并同时拷贝 `binder12..15.bin → binder.so`；
- `La/k30;` 还会落 `bpf_arm64_bpfel.o`、`kprobe_sys_execve.o`、`sched_ext.o`、`tracepoint_thread.o`、`toolkit/busybox`；
- `res/VN` 的 ELF note 为 Android NDK r26d（build id 11579264…），与 9.2.11 `res/raw/daemon` 同族，仅文件名/大小变化。

**加壳事实**：`res/VN` 全文件熵 8.0，`readelf -S` 无节表，`strings` 无有效常量，唯一 `LOAD` 段为 RW 且 `Entry 0x28dcaa4 > 文件大小`。→ 常量段运行时解密，静态还原不可行；算法需动态验证（见 §11）。

---

## 3. 组件拓扑（N1）

```
AccessibilityService（可选）  ─┐
daemon 层窗口监测（默认）      ─┼→ 前台包名
                               │
        ┌──────────────────────┴──────────────────────┐
        │  Scene App（配置/UI/历史）                    │
        │  ├ features/*.conf 生成（La/ze0;）            │
        │  ├ daemon 部署/版本校验（La/k30; La/oh1;）     │
        │  └ TCP 客户端 → 127.0.0.1:8788（4B 长度前缀帧）│
        └──────────────────────┬──────────────────────┘
                               │ 本地 TCP 8788（N1 源码 a.f30 已确认）
                     scene-daemon（res/VN）
       ┌───────────────┬───────┴────────┬──────────────────┐
   FAS 引擎        核心分配/BPF      限频 limiter      旁路供电 bypass
   (帧率闭环)      (sched_ext/kprobe) (limiter.conf)   (bypass_power.conf)
```

- 外部实现二选一：`/dev/fas_rs/mode`（写模式给 fas-rs 模块）、`feas|fas|fas_lite`（内部引擎）。
- 生命周期开关：`settings_daemon_auto`（自启）、`settings_daemon_alive`（保活）。

---

## 4. FAS 控制律（完整还原）

> 依据：`fas-rs` 4.9.1 `src/framework/scheduler/**` 与 `src/cpu_common/**`；N1 dex 参数键（`target_fps_offset`、`FAS-TARGET-FPS-LEVELS`、`fas_middle_offset`）与之吻合。Scene 自研 daemon 未公开，但接口/参数一致，故视为同一模型（**推断**，差量在 PID 的 I/D 项与簇偏移细节）。

### 4.1 观测

- 每帧渲染时间入环形缓冲，容量 `target_fps × 5`；
- `current_fps_long = 1 / avg(全部帧)`；`current_fps_short = 1 / avg(最近 target_fps 帧)`；
- 目标帧率匹配：每 app 配置为单值或数组（N1：`FAS-TARGET-FPS-LEVELS` 多档）；规则
  `current_fps ≤ target + 3` 取第一个命中档；`current_fps < first_target - 10` 视为无效；
- 100 ms 重算一次目标；目标变化即清缓冲并标记不可用（1 s 后恢复）。

### 4.2 控制

```
margin   = base × target_fps / 60           # 或 per-target 覆盖
target'  = clamp(target + thermal_offset, 0, target)
adjusted = (target' + util_offset) - margin
frame_n  = max(last_frame, additional_frametime) × adjusted     # 归一化到 1 s 预算
control  = (frame_n - 1 s) × kp                                  # 单位 kHz，正=升频
```

- `kp = 0.0003`（`ControllerParams::default`）；
- **thermal_offset**：CPU 温度 > 档位阈值 → 每秒 `-0.1`，否则 `+0.1`；阈值 `powersave 80 ℃ / balance 90 ℃ / performance 95 ℃ / fast 95 ℃`；
- **util_offset**：每 1 s 采样进程最重线程 CPU 利用率 `util`：
  `util ≤ 0.1 → 0`；`util ≤ 0.55 → -0.1`；`util ≥ 0.65 → +0.1`；clamp `[-3, 0]`；
- **margin 默认**：`powersave 3 / balance 1 / performance 0 / fast 0`（按 60 fps 基准缩放）。

### 4.3 下发

```
for policy in clusters:
    target_freq = cur_fas_freq[policy] + control
    if !jank and util available:
        target_freq = min(target_freq, cur_freq × util / 0.5)   # 50% 利用率基准反推
    clamp 到 [min_freq, max_freq]
无 extra_policy 时：所有簇限制在 max(各簇目标) ±100 MHz（防簇间倒挂）
写入：关键簇（top 线程所在 cpuset）min=max=目标；其它簇只写 max，min 保持最低
```

### 4.4 状态机

| 事件 | 行为 |
|---|---|
| 目标 app 进入前台且已 attach | `Waiting`，3 s 后 `Working`，并 `init_game`（重置频率基线） |
| 帧数据中断 | 用 `additional_frametime` 继续算一次；仍无 → jank，忽略 util 限制 |
| freeform 窗口可见 | 立即 `disable_fas`（避免小窗误判） |
| 前台切换 | detach、恢复默认频率、卸载扩展钩子 |
| 分析器异常 | 1 s 后重挂 |

### 4.5 N1 的扩展开关（dex 证据）

| 键 | 含义 |
|---|---|
| `app_fas_enable` | 单应用启用 FAS |
| `app_fas_adjust` | 单应用目标帧率微调（‰） |
| `app_fas_adjust_fps` | 单应用目标 fps 覆写 |
| `app_fas_adjust_offset` | 单应用帧率偏移（fps） |
| `app_fas_external` | 单应用使用外部 FAS（fas-rs） |
| `app_fas_levels` / `app_fas_fps_levels_btn` | N1 多档目标帧率（`FAS-TARGET-FPS-LEVELS`） |
| `fas_middle_offset` | 中核频率 offset（更新日志：8G3 策略、888/8G1 等平台不支持） |
| `fas_idle_fps` | 空闲帧率（cod=10、dfm=30），降低待机渲染 |

---

## 5. 配置与持久化（N1）

私有目录 `files/`（或 `/data/data/com.omarea.vtools/files/`）下：

| 文件 | 格式 | 语义 |
|---|---|---|
| `features/fas.conf` | `app=...,target_fps_offset=0` 键值 | 全局/单应用 FAS 参数 |
| `features/fas_whitelist.conf` | `包名=1` | 强制启用名单（内置 14 项，`dfm=0` 表示内置不启用） |
| `features/fas_blacklist.conf` | `包名=1` | 强制禁用（dfm、fastshare.remoteplay） |
| `features/fas_fps_offset.conf` | `包名=±N` / `auto` | 目标 fps 偏移（pubgmhd=auto） |
| `features/fas_middle_offset.conf` | 中核 offset | 中核簇额外偏移 |
| `features/fas_fps_levels.conf` | 档位列表 | `FAS-TARGET-FPS-LEVELS` |
| `features/fas_idle_fps.conf` | `包名=N` | 空闲目标帧率 |
| `features/bypass_power.conf` | `enable/threshold/cpu_temp_check` | 性能/极速下绕过功耗限制；阈值默认 41（可调 30–43），可选 CPU 温度校验 |
| `features/limiter.conf` | `limiters_in_apps/games`、`stat_method` 1=`/proc/stat` 2=`/proc/schedstat` 3=perf event | 限频器开关与负载统计方式 |

兼容层：`/data/powercfg.sh`（模式脚本，仍以 `sh /data/powercfg.sh "$@"` 调用）、`/data/powercfg.json`（profile manifest/features/objects）、`/data/powercfg-base.sh`。

---

## 6. 前台识别

- **4.x（开源，已确认）**：AccessibilityService 收 `TYPE_WINDOW_STATE_CHANGED | TYPE_WINDOWS_CHANGED`，`FLAG_RETRIEVE_INTERACTIVE_WINDOWS`；
  - 过滤 overlay / 输入法 / 分屏分割线 / 系统窗口；
  - 竖屏取焦点窗口；横屏取面积最大且 ≥ 半屏（平板不过滤）——规避小窗聊天误判；
  - 横屏忽略输入法包；MIUI 多任务界面（含 `txtSmallWindowContainer`）不算切换；
  - 事件时间戳去重 + 窗口 ID LRU(10) 缓存，降低 `window.root` 开销；
  - 输入法、桌面、Magisk、安装器等默认 `igoned`（不触发模式切换）。
- **N1（推断+文案证据）**：daemon 自行做窗口监测（`accessibility-daemon`、`daemon层窗口监测和无障碍服务，建议只开启其中一个`），App 侧无障碍退化为可选。

---

## 7. 核心分配与 BPF

- `perf_core_allocation` 参数（9.2.11 schema）：`in_apps/in_games`、`gold_first`（主线程锁大核）、`high_priority`（重负载线程提优先级）、`ebpf_enhanced`（监听线程创建）、`blacklist`。
- N1 的 BPF 资产扩容：
  `bpf_arm64_bpfel.o`（帧调度基础）、`kprobe_sys_execve.o`（进程/线程 execve 监听）、`tracepoint_thread.o`（线程创建 tracepoint）、`sched_ext.o`（BPF 调度器类）。
- 与 dore 的关系：dore 目前只做 policy 级频率上限，没有线程级 affinity/优先级；若要对齐 N1，最小可用子集是"按 comm 名把 RenderThread/UnityMain 绑大核 + 重负载线程提优先级"（4.x `powercfg-utils.sh` 已有现成 taskset 实现，见下）。

---

## 8. 4.x powercfg 四档基线（lahaina / SD888，已确认）

`assets/powercfg/lahaina/active.sh`（性能风格）关键参数：

| 项 | powersave | balance | performance | fast |
|---|---|---|---|---|
| CPU 频率 小/中/大 (min-max) | 300000-1708800 / 710400-1555200 / 844800-1785600 | 300000-1804800 / 710400-1996800 / 844800-2380800 | 300000-1804800 / 710400-2419200 / 825600-2841600 | 1401600-1804800 / 1766400-2600000 / 1670400-3200000 |
| sched_upmigrate/downmigrate | 96/86, 85/75 | 89/82, 78/70 | 72/65, 62/55 | 70/50, 62/35 |
| schedutil hispeed 小/中/大 | 902400/710400/844800 | 1612800/1075200/1305600 | 0/0/0 | 0/0/0 |
| cpuset bg/sysbg/fg/top | 0-2 / 0-3 / 0-3 / 0-7 | 0-2 / 0-3 / 0-6 / 0-7 | 0-1 / 0-3 / 0-6 / 0-7 | 0 / 0-3 / 0-6 / 0-7 |
| uclamp top-app (min) | 0 | 0.25 | 0.5 | max |
| GPU pwrlevel | up 0 | up 0 | up 1 | up 2 |
| 其它 | bw_min、停 miuibooster | bw_down 2、启 miuibooster | bw_max、thermal_disguise 0 | bw_max_always、thermal_disguise 1、sched_boost 1/1 |

保守风格（`conservative.sh`）差异：同档位频率/迁移率更保守（如 balance 中核 1881600 vs 1996800、GPU up 0 vs 1、不启用 stune boost）。

游戏定向适配（`adjustment_by_top_app`）：
- 原神：`thermal_disguise 1`（写 `board_sensor_temp=36500`、禁 migt）、按档 set_cpu_freq/set_gpu_max_freq、`watch_app yuan_shen_opt_run` 持续给 UnityMain 绑 cpu7、GfxDevice 绑 4-6；
- 王者/和平：`set_cpu_pl 0`、`conservative_mode` 阈值、cpuset 收紧、`taskset` 分线程；
- 视频类：`echo 0-3 > foreground/cpus`、`set_cpu_pl 0`、按 app 区分 input boost。

这套是"固定档位"路线，与 FAS 闭环互为替代；dore 已有 `SceneLimiter`（场景→百分比上限）属于前者，`SceneLikeController` 想做后者但未实现。

---

## 9. 与 dore 的差距（源码级）

`/storage/emulated/0/3/限频/dore/src/scene_like_controller.cpp`：

- `decide_index()` 是空实现（`return 0`），且 `tick()` 并未调用它 —— 死代码；
- `tick()` 的 FAS 分支只做 `target_fps - smooth_fps` 的线性步进，缺：
  1. 帧时间归一化（应按"帧预算比例"而非 fps 差）；
  2. 温控 offset 的渐进项（现在是硬阈值直接降档）；
  3. util 门限（`min(cur_freq × util / 0.5)`）；
  4. margin 的按目标帧率缩放（应按 `target/60`）；
  5. jank 判定与"崩溃后忽略 util"；
  6. 簇间约束（±100 MHz 防倒挂）与关键簇 min=max 写入策略。

---

## 10. 改造建议（可直接落地）

### 10.1 参数键映射（dore 配置 → Scene 语义）

| dore 现有键 | 建议新增/替换 | Scene 对应 |
|---|---|---|
| `FAS_TARGET_FPS` | 保留，支持逗号数组（多档） | `fas_fps_levels` / 多档匹配 |
| `FAS_MARGIN_FPS` | 保留，另加 `FAS_MARGIN_BASE`（按 60 缩放） | `margin_fps` |
| — | `FAS_KP`（默认 0.0003） | `kp` |
| — | `FAS_UTIL_GATE_LOW/MID/HIGH`（0.1/0.55/0.65） | util 反馈 |
| `FAS_TEMP_C` | 改为 `FAS_TEMP_C` + `FAS_TEMP_STEP`（0.1/s） | thermal offset |
| — | `FAS_IDLE_FPS` | N1 `fas_idle_fps` |
| — | `FAS_JANK_MS`（默认 1000） | 缓冲不可用 |

### 10.2 控制律落点（dore 内实现）

```cpp
// 每秒一次：温控 + util 反馈，产出 target_fps_offset ∈ [-3, 0]
static double update_target_offset(double cur, double util, double temp_c,
                                   double temp_thresh, int dt_ms) {
  double step = 0.1 * (dt_ms / 1000.0);
  if (temp_thresh > 0 && temp_c > temp_thresh) cur -= step;
  else cur += step;
  if (util >= 0.0) {
    if (util <= 0.10) cur = 0.0;
    else if (util <= 0.55) cur -= step;
    else if (util >= 0.65) cur += step;
  }
  return std::clamp(cur, -3.0, 0.0);
}

// 每个采样周期：把帧时间误差换成 kHz 控制量
static long fas_control_khz(double frame_ms, double target_fps,
                            double margin_fps, double target_offset,
                            double kp) {
  double adjusted = std::clamp(target_fps + target_offset, 0.0, target_fps) - margin_fps;
  double budget   = 1000.0 / std::max(1.0, adjusted);     // ms
  return static_cast<long>((frame_ms - budget) * kp * 1000.0);
}
```

下发时按 §4.3：非 jank 且有 util 时 `freq = min(cur + control, cur * util / 0.5)`；关键簇 `min=max=freq`，其余簇只写 `max`。

> 完整补丁草案见 `dore_fas_patch.md`（含 `tick()` 替换与配置解析）。

---

## 11. 运行时验证（设备 root 环境执行）

```sh
# 1) daemon 是否在跑、版本
pidof scene-daemon; getprop | grep -i scene
# 2) 本地端口（默认 8788，见 a/f30.java:38；不是 8765）
ss -ltnp 2>/dev/null | grep 8788 || cat /proc/net/tcp | awk '{print $2,$10}'
# 抓一次握手：4 字节长度前缀 + payload（见 a/f30.java:291-295）
printf '\x00\x00\x00\x05hello' | nc 127.0.0.1 8788 | xxd | head
# 3) 参数落盘位置
ls -l /data/data/com.omarea.vtools/files/features/
cat  /data/data/com.omarea.vtools/files/features/fas.conf
# 4) 实时看它写了哪些 sysfs（抓 30 秒）
strace -f -e trace=openat,write -p $(pidof scene-daemon) 2>&1 | grep -E 'scaling_(min|max)_freq|uclamp|schedtune|max_pwrlevel'
# 5) BPF 装载
bpftool prog list | grep -i scene
# 6) 前台识别来源（daemon 层窗口监测）
dumpsys window | grep -E 'mCurrentFocus|mFocusedApp'
```

验证 FAS 是否生效：锁 60 fps 游戏，`watch -n0.5 'cat /sys/class/kgsl/kgsl-3d0/devfreq/cur_freq; cat /sys/devices/system/cpu/cpufreq/policy7/scaling_cur_freq'`，观察频率随帧时间波动而非阶梯跳档。

---

## 12. 附录：样本与产物

| 项 | 值 |
|---|---|
| N1 样本 SHA-256 | `a046ee3ad38cd7faedb45df4c4dd3b6e77d2e14786bd7a4551906b05e095af72` |
| N1 classes.dex | 3,230,772 B / 3,121 类 / 18,290 字符串 |
| N1 daemon | `res/VN` 1,892,688 B（加壳 ELF64） |
| 9.2.11 SHA-256 | `ce0b08ac72486857ce391205a9b73d4097607865839dd3f5ff227e5ba8740657` |
| 9.2.11 daemon | `res/raw/daemon` 2,561,116 B（加壳，熵 8.0） |
| vtools 4.7.3 | commit `d735955`（2022-01-03） |
| fas-rs | commit `09ba876`（4.9.1，2026-07-17） |

提取物：
- `extract/scene_n1_assets/`：N1 的 FAS 内置表、custom/outside.json、fps.html、refresh_rate.txt
- `extract/scene911_assets/` `extract/scene911_raw/`：9.2.11 的 fas_*、perf_* schema
- `extract/vtools473_powercfg/`：4.7.3 lahaina 四档脚本与工具函数
- `extract/n1_methods.txt` `extract/dex_methods.txt`：daemon/FAS 相关类的方法级转储
- `extract/scene911_res_strings/arsc_string_pool.txt`：9.2.11 资源字符串池（UI 语义）
