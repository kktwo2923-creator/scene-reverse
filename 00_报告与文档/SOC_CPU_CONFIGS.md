# Scene 全部 SoC 的 CPU 性能配置

数据来源：`vtools` 4.7.3（helloklf/vtools，GPLv3，Scene 的开源基线）`app/src/main/assets/powercfg/`。
逐平台、逐模式、逐簇解析；原文脚本已原样复制到 `extract/soc_powercfg/<平台>/`，
结构化数据在 `extract/soc_powercfg/soc_cpu_configs.json`，生成器 `tools/extract_soc_cpu.py`。

## 0. 机制

Scene 的「按 SoC 走不同性能配置」全部落在这 15 个平台目录 + 1 个模板里：每个平台 =
2 套风格（`active` 激进 / `conservative` 保守）× 4 个模式（`powersave` / `balance` / `performance` / `fast`）。
切换模式时 Scene 以 `sh powercfg.sh <模式>` 调起脚本；CPU 部分做的事固定是这三件：

1. 写每簇 `scaling_min_freq` / `scaling_max_freq`（高通走 `cpufreq/policyN`，MTK 走 `/proc/ppm/policy/hard_userlimit_*`）；
2. 补 governor 参数：`schedutil` 的 `hispeed_freq`、上下行 `rate_limit_us`，老平台是 `interactive` 的 `hispeed_freq/target_loads/go_hispeed_load`；
3. 补调度与分组：`sched_upmigrate/downmigrate`、`cpuset` 四组、`schedtune/cpuctl` boost、`core_ctl`、`msm_performance/cpu_max_freq` 兜底。

注意：9.2.11 与 N1 的 APK 里已经没有这些 per-SoC 脚本，只剩 `perf_*.json` 配置项 schema，它们的 CPU 配置面见 §4。

## 1. 平台 / SoC 清单

| # | 平台代号 | 对应 SoC | 目录内容 | 簇节点 |
|---|---|---|---|---|
| 1 | `exynos5` | 三星 Exynos 5 Octa（5420/5422 等） | active-base, active, conservative-base, conservative | cpu0, cpu4 |
| 2 | `kona` | 高通 SM8250 骁龙 865 / 865+ | active, conservative, powercfg-base, powercfg-utils, powercfg\_extra.json | policy0, policy4, policy7 |
| 3 | `lahaina` | 高通 SM8350 骁龙 888 / 888+ | active, conservative, powercfg-base, powercfg-utils, powercfg\_extra.json | policy0, policy4, policy7 |
| 4 | `lito` | 高通 SM7250 骁龙 765 / 765G / 768G | active, conservative, powercfg-base | policy0, policy4, policy6, policy7 |
| 5 | `msm8952` | 高通 MSM8952 骁龙 617（含 msm8976：骁龙 650/652/653/660） | active-base, active, conservative-base, conservative, info.txt | cpu0, cpu4 |
| 6 | `msm8953` | 高通 MSM8953 骁龙 625 / 626 / 630 | active-base, active, conservative-base, conservative | cpu0 |
| 7 | `msm8974` | 高通 MSM8974 骁龙 800 / 801 | active-base, active, conservative-base, conservative | cpu0 |
| 8 | `msm8996` | 高通 MSM8996 骁龙 820 / 821 | active-base, active, conservative-base, conservative | cpu0, cpu2 |
| 9 | `msm8998` | 高通 MSM8998 骁龙 835 | active, conservative, powercfg-base | cpu0, cpu4 |
| 10 | `msmnile` | 高通 SM8150 骁龙 855 / 855+ | active, conservative, powercfg-base, powercfg-utils, powercfg\_extra.json | policy0, policy4, policy7 |
| 11 | `mt6873` | 联发科 MT6873 天玑 800（同族 MT6875=820、MT6885=1000L、MT6889=1000+） | active, conservative, info.txt, powercfg-base | ppm-cluster0, ppm-cluster1 |
| 12 | `mt6885` | 联发科 MT6885 天玑 1000L（同族见 mt6873/info.txt） | active, conservative, info.txt, powercfg-base | ppm-cluster0, ppm-cluster1 |
| 13 | `powercfg-template` | 模板（任意平台自建） | active, conservative, powercfg-base, powercfg-utils, readme.md | — |
| 14 | `sdm710` | 高通 SDM710 骁龙 710 | active, conservative, powercfg-base | cpu0, cpu6, policy0, policy6 |
| 15 | `sdm845` | 高通 SDM845 骁龙 845 | active, conservative, powercfg-base | cpu0, cpu4 |
| 16 | `sm6150` | 高通 SM6150 骁龙 675 / 678 | active, conservative, powercfg-base, powercfg-utils | policy0, policy6 |

## 2. 每个 SoC 的 CPU 配置矩阵

格式：`簇 min~max`，单位 kHz；`—` 表示该平台这个模式没有直接写频率（靠 governor 或省略）。

### `exynos5` — 三星 Exynos 5 Octa（5420/5422 等）

基线 `active-base.sh`（init 时执行一次，CPU 相关行）：

```sh
set_value "interactive" /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
set_value "interactive" /sys/devices/system/cpu/cpu4/cpufreq/scaling_governor
set_value 1 /sys/devices/system/cpu/cpu0/online
set_value 1 /sys/devices/system/cpu/cpu1/online
set_value 1 /sys/devices/system/cpu/cpu2/online
set_value 1 /sys/devices/system/cpu/cpu3/online
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 1 /sys/devices/system/cpu/cpu6/online
set_value 1 /sys/devices/system/cpu/cpu7/online
set_value 75 /sys/devices/system/cpu/cpu0/cpufreq/interactive/go_hispeed_load
set_value 1170000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/interactive/boost
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
set_value 80 /sys/devices/system/cpu/cpu4/cpufreq/interactive/go_hispeed_load
set_value 1170000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/interactive/boost
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
cluster1="/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster1_volt_table"
set_value 130000 /sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster1_min_freq
cluster0="/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster0_volt_table"
set_value 130000 /sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster0_min_freq
set_value '0-3' /dev/cpuset/system-background/cpus
set_value '0-1' /dev/cpuset/background/cpus
set_value '4-7' /dev/cpuset/foreground/boost/cpus
set_value '0-7' /dev/cpuset/foreground/cpus
set_value '0-7' /dev/cpuset/top-app/cpus
set_value "2-7" /dev/cpuset/dex2oat/cpus
set_value 0 /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

基线 `conservative-base.sh`（init 时执行一次，CPU 相关行）：

```sh
set_value "interactive" /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
set_value "interactive" /sys/devices/system/cpu/cpu4/cpufreq/scaling_governor
set_value 1 /sys/devices/system/cpu/cpu0/online
set_value 1 /sys/devices/system/cpu/cpu1/online
set_value 1 /sys/devices/system/cpu/cpu2/online
set_value 1 /sys/devices/system/cpu/cpu3/online
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 1 /sys/devices/system/cpu/cpu6/online
set_value 1 /sys/devices/system/cpu/cpu7/online
set_value 75 /sys/devices/system/cpu/cpu0/cpufreq/interactive/go_hispeed_load
set_value 1170000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/interactive/boost
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
set_value 80 /sys/devices/system/cpu/cpu4/cpufreq/interactive/go_hispeed_load
set_value 1170000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/interactive/boost
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
cluster1="/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster1_volt_table"
set_value 130000 /sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster1_min_freq
cluster0="/sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster0_volt_table"
set_value 130000 /sys/devices/system/cpu/cpufreq/mp-cpufreq/cluster0_min_freq
set_value '0-3' /dev/cpuset/system-background/cpus
set_value '0-1' /dev/cpuset/background/cpus
set_value '4-7' /dev/cpuset/foreground/boost/cpus
set_value '0-7' /dev/cpuset/foreground/cpus
set_value '0-7' /dev/cpuset/top-app/cpus
set_value "2-7" /dev/cpuset/dex2oat/cpus
set_value 0 /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 50000~1900000 / cpu4 50000~1040000 | cpu0 50000~1900000 / cpu4 50000~1040000 | 546000, 520000 | — | — | — |
| **均衡 balance** | cpu0 100000~1690000 / cpu4 100000~1872000 | cpu0 100000~1900000 / cpu4 100000~1456000 | 962000, 936000 | — | — | — |
| **性能 performance** | cpu0 100000~1900000 / cpu4 100000~2392000 | cpu0 100000~1900000 / cpu4 100000~2392000 | 1378000, 1456000 | — | — | — |
| **极速 fast** | cpu0 100000~3000000 / cpu4 1248000~2900000 | cpu0 100000~3000000 / cpu4 936000~2900000 | 1482000, 1872000 | — | — | — |

### `kona` — 高通 SM8250 骁龙 865 / 865+

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
core_ctl_init() {
echo 2 > /sys/devices/system/cpu/cpu4/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu4/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu4/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu4/core_ctl/offline_delay_ms
echo 3 > /sys/devices/system/cpu/cpu4/core_ctl/task_thres
echo 0 > /sys/devices/system/cpu/cpu7/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu7/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu7/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu7/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/task_thres
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/nr_prev_assist_thresh
echo 0 > /sys/devices/system/cpu/cpu0/core_ctl/enable
echo 95 95 > /proc/sys/kernel/sched_upmigrate
echo 85 85 > /proc/sys/kernel/sched_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 85 > /proc/sys/kernel/sched_group_downmigrate
echo 1 > /proc/sys/kernel/sched_walt_rotate_big_tasks
echo 400000000 > /proc/sys/kernel/sched_coloc_downmigrate_ns
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_boost_top_app
echo 51 > /proc/sys/kernel/sched_min_task_util_for_boost
echo 35 > /proc/sys/kernel/sched_min_task_util_for_colocation
echo 1 > /proc/sys/kernel/sched_conservative_pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy0/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us
# …共 57 行，全文见 extract/soc_powercfg/kona/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 300000~1708800 / policy4 710400~1574400 / policy7 844800~1747200 | policy0 300000~1708800 / policy4 710400~1574400 / policy7 844800~1747200 | 1075200 710400 844800 | "70 67" "86 80" "200" "400" | 0 0 0 2000 0 1000 | '0-2' '0-3' '0-3' '0-7' |
| **均衡 balance** | policy0 300000~1804800 / policy4 710400~2054400 / policy7 844800~2361600 | policy0 300000~1804800 / policy4 710400~1862400 / policy7 844800~2073600 | 1612800 1056000 1305600 | "53 65" "70 80" "200" "400" | 0 0 0 0 0 0 | '0-2' '0-3' '0-6' '0-7' |
| **性能 performance** | policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~3200000 | policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600 | 1612800 1766400 2073600 | "50 63" "65 78" "200" "400" | 0 0 0 0 0 0 | '0-1' '0-3' '0-6' '0-7' |
| **极速 fast** | policy0 1420800~1804800 / policy4 1766400~2600000 / policy7 1977600~3200000 | policy0 1248000~1804800 / policy4 1478400~2600000 / policy7 1516800~3200000 | 0 0 0 | "47 60" "60 78" "300" "400" | 5000 0 2000 0 2000 0 | '0' '0-3' '0-6' '0-7' |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave set_cpu_pl=0
active/powersave sched_boost=0 0
active/powersave stune_top_app=0 0
active/balance set_cpu_pl=1
active/balance sched_boost=1 0
active/balance stune_top_app=0 0
active/performance set_cpu_pl=1
active/performance sched_boost=1 0
active/performance stune_top_app=1 0
active/fast set_cpu_pl=1
active/fast sched_boost=1 1
active/fast stune_top_app=1 50
conservative/powersave set_cpu_pl=0
conservative/powersave sched_boost=0 0
conservative/powersave stune_top_app=0 0
conservative/balance set_cpu_pl=0
conservative/balance sched_boost=1 0
conservative/balance stune_top_app=0 0
conservative/performance set_cpu_pl=1
conservative/performance sched_boost=1 0
conservative/performance stune_top_app=0 0
conservative/fast set_cpu_pl=1
conservative/fast sched_boost=1 0
conservative/fast stune_top_app=1 0
```

### `lahaina` — 高通 SM8350 骁龙 888 / 888+

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
core_ctl_init(){
echo 2 > /sys/devices/system/cpu/cpu4/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu4/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu4/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu4/core_ctl/offline_delay_ms
echo 3 > /sys/devices/system/cpu/cpu4/core_ctl/task_thres
echo 1 1 1 > /sys/devices/system/cpu/cpu4/core_ctl/not_preferred
echo 0 > /sys/devices/system/cpu/cpu7/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu7/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu7/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu7/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/task_thres
echo 1 > /sys/devices/system/cpu/cpu4/core_ctl/not_preferred
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/nr_prev_assist_thresh
echo 95 95 > /proc/sys/kernel/sched_upmigrate
echo 85 85 > /proc/sys/kernel/sched_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 85 > /proc/sys/kernel/sched_group_downmigrate
echo 1 > /proc/sys/kernel/sched_walt_rotate_big_tasks
echo 400000000 > /proc/sys/kernel/sched_coloc_downmigrate_ns
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_boost_top_app
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy0/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us
echo 300000 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
# …共 55 行，全文见 extract/soc_powercfg/lahaina/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 300000~1708800 / policy4 710400~1555200 / policy7 844800~1785600 | policy0 300000~1708800 / policy4 710400~1555200 / policy7 844800~1785600 | 902400 710400 844800 | "85 75" "96 86" "150" "400" | 0 0 0 2000 0 1000 | '0-2' '0-3' '0-3' '0-7' |
| **均衡 balance** | policy0 300000~1804800 / policy4 710400~1996800 / policy7 844800~2380800 | policy0 300000~1804800 / policy4 710400~1881600 / policy7 844800~2035200 | 1612800 1075200 1305600 | "78 70" "89 82" "150" "400" | 0 0 0 500 0 500 | '0-2' '0-3' '0-6' '0-7' |
| **性能 performance** | policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600 | policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600 | 0 0 0 | "62 55" "72 65" "200" "400" | 0 0 0 0 0 0 | '0-1' '0-3' '0-6' '0-7' |
| **极速 fast** | policy0 1401600~1804800 / policy4 1766400~2600000 / policy7 1670400~3200000 | policy0 1401600~1804800 / policy4 1440000~2600000 / policy7 1555200~3200000 | 0 0 0 | "62 35" "70 50" "300" "400" | 5000 0 2000 0 2000 0 | '0' '0-3' '0-6' '0-7' |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave set_cpu_pl=0
active/powersave sched_boost=0 0
active/powersave stune_top_app=0 0
active/powersave cpuctl=foreground 0 0 0 1 background 0 0 0 0 top-app 0 0 0 max
active/balance set_cpu_pl=0
active/balance sched_boost=1 0
active/balance stune_top_app=0 0
active/balance cpuctl=foreground 0 1 0 max background 0 1 0 1 top-app 0 1 0.25 max
active/performance set_cpu_pl=1
active/performance sched_boost=1 0
active/performance stune_top_app=1 0
active/performance cpuctl=foreground 0 1 0 max background 0 1 0 max top-app 0 1 0.5 max
active/fast set_cpu_pl=1
active/fast sched_boost=1 1
active/fast stune_top_app=1 50
active/fast cpuctl=foreground 0 1 0 max background 0 1 0 max top-app 0 1 max max
conservative/powersave set_cpu_pl=0
conservative/powersave sched_boost=0 0
conservative/powersave stune_top_app=0 0
conservative/powersave cpuctl=foreground 0 0 0 1 background 0 0 0 0 top-app 0 0 0 max
conservative/balance set_cpu_pl=0
conservative/balance sched_boost=1 0
conservative/balance stune_top_app=0 0
conservative/balance cpuctl=foreground 0 1 0 max background 0 1 0 1 top-app 0 1 0 max
conservative/performance set_cpu_pl=1
conservative/performance sched_boost=1 0
conservative/performance stune_top_app=0 0
conservative/performance cpuctl=foreground 0 1 0 max background 0 1 0 max top-app 0 1 0.25 max
conservative/fast set_cpu_pl=1
conservative/fast sched_boost=1 0
conservative/fast stune_top_app=1 0
conservative/fast cpuctl=foreground 0 1 0 max background 0 1 0 max top-app 0 1 max max
```

### `lito` — 高通 SM7250 骁龙 765 / 765G / 768G

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/nr_prev_assist_thresh
echo 0 > /sys/devices/system/cpu/cpu0/core_ctl/enable
echo 1 > /sys/devices/system/cpu/cpu6/core_ctl/enable
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/enable
echo 0 > /sys/devices/system/cpu/cpu6/core_ctl/min_cpus
echo 0 > /sys/devices/system/cpu/cpu7/core_ctl/min_cpus
echo 95 95 > /proc/sys/kernel/sched_upmigrate
echo 85 85 > /proc/sys/kernel/sched_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 85 > /proc/sys/kernel/sched_group_downmigrate
echo 1 > /proc/sys/kernel/sched_walt_rotate_big_tasks
echo 400000000 > /proc/sys/kernel/sched_coloc_downmigrate_ns
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_boost_top_app
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy0/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us
echo 1516800 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 300000 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl
echo "0:1516800" > /sys/devices/system/cpu/cpu_boost/input_boost_freq
echo 120 > /sys/devices/system/cpu/cpu_boost/input_boost_ms
echo "0:1804800 1:0 2:0 3:0 4:0 5:0 6:2208000 7:2400000" > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_freq
echo 400 > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_ms
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy6/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/down_rate_limit_us
# …共 38 行，全文见 extract/soc_powercfg/lito/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800 | policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800 | 1651200, 1152000, 1401600 | "78 78" "96 96" "300" "400" | 0 500 0 1000 0 1000 | — |
| **均衡 balance** | policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800 | policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800 | 1651200, 1152000, 1401600 | "68 68" "78 78" "300" "400" | 0 0 0 500 0 500 | — |
| **性能 performance** | policy0 300000~1804800 / policy6 652800~2208000 / policy7 806400~2400000 | policy0 300000~1804800 / policy6 652800~2208000 / policy7 806400~2400000 | 1651200, 1478400, 1996800 | "65 65" "75 75" "300" "400" | 0 0 0 0 0 0 | — |
| **极速 fast** | policy0 300000~1804800 / policy6 1152000~2208000 / policy7 1401600~2400000 | policy0 300000~1804800 / policy6 1152000~2208000 / policy7 1401600~2400000 | 1651200, 1478400, 2188800 | "55 55" "68 68" "300" "400" | 5000 0 2000 0 2000 0 | — |

### `msm8952` — 高通 MSM8952 骁龙 617（含 msm8976：骁龙 650/652/653/660）

平台备注（原 `info.txt`）：msm8952 { 617 ... msm8976: { 650 652 653 660 } }

基线 `active-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 3 > /proc/sys/kernel/sched_window_stats_policy
echo 3 > /proc/sys/kernel/sched_ravg_hist_size
echo 20000000 > /proc/sys/kernel/sched_ravg_window
echo 20 > /proc/sys/kernel/sched_small_task
echo 30 > /sys/devices/system/cpu/cpu0/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu1/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu2/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu3/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu4/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu5/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu6/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu7/sched_mostly_idle_load
echo 3 > /sys/devices/system/cpu/cpu0/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu1/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu2/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu3/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu4/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu5/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu6/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu7/sched_mostly_idle_nr_run
echo 0 > /sys/devices/system/cpu/cpu0/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu1/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu2/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu3/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu4/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu5/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu6/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu7/sched_prefer_idle
echo "cpufreq" > $devfreq_gov
echo 0 > /sys/module/msm_thermal/core_control/enabled
# …共 176 行，全文见 extract/soc_powercfg/msm8952/active-base.sh
```

基线 `conservative-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 3 > /proc/sys/kernel/sched_window_stats_policy
echo 3 > /proc/sys/kernel/sched_ravg_hist_size
echo 20000000 > /proc/sys/kernel/sched_ravg_window
echo 20 > /proc/sys/kernel/sched_small_task
echo 30 > /sys/devices/system/cpu/cpu0/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu1/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu2/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu3/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu4/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu5/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu6/sched_mostly_idle_load
echo 30 > /sys/devices/system/cpu/cpu7/sched_mostly_idle_load
echo 3 > /sys/devices/system/cpu/cpu0/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu1/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu2/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu3/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu4/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu5/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu6/sched_mostly_idle_nr_run
echo 3 > /sys/devices/system/cpu/cpu7/sched_mostly_idle_nr_run
echo 0 > /sys/devices/system/cpu/cpu0/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu1/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu2/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu3/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu4/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu5/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu6/sched_prefer_idle
echo 0 > /sys/devices/system/cpu/cpu7/sched_prefer_idle
echo "cpufreq" > $devfreq_gov
echo 0 > /sys/module/msm_thermal/core_control/enabled
# …共 176 行，全文见 extract/soc_powercfg/msm8952/conservative-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 5000~1280000 / cpu4 5000~1280000 | cpu0 5000~1280000 / cpu4 5000~1280000 | — | — | — | — |
| **均衡 balance** | cpu0 5000~1500000 / cpu4 5000~1500000 | cpu0 5000~1500000 / cpu4 5000~1500000 | — | — | — | — |
| **性能 performance** | cpu0 5000~1800000 / cpu4 5000~1800000 | cpu0 5000~1800000 / cpu4 5000~1800000 | — | — | — | — |
| **极速 fast** | cpu0 960000~3072000 / cpu4 5000~3072000 | cpu0 960000~3072000 / cpu4 5000~3072000 | — | — | — | — |

### `msm8953` — 高通 MSM8953 骁龙 625 / 626 / 630

基线 `active-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 3 > /proc/sys/kernel/sched_window_stats_policy
echo 3 > /proc/sys/kernel/sched_ravg_hist_size
echo 15 > /proc/sys/kernel/sched_init_task_load
echo 3 > /proc/sys/kernel/sched_spill_nr_run
echo 1 > /proc/sys/kernel/sched_restrict_cluster_spill
echo 1 > /sys/devices/system/cpu/cpu0/online
echo "interactive" > /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
echo "19000 1401600:39000" > /sys/devices/system/cpu/cpufreq/interactive/above_hispeed_delay
echo 85 > /sys/devices/system/cpu/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpufreq/interactive/timer_rate
echo 1401600 > /sys/devices/system/cpu/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpufreq/interactive/io_is_busy
echo "85 1401600:80" > /sys/devices/system/cpu/cpufreq/interactive/target_loads
echo 39000 > /sys/devices/system/cpu/cpufreq/interactive/min_sample_time
echo 40000 > /sys/devices/system/cpu/cpufreq/interactive/sampling_down_factor
echo 652800 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 85 > /proc/sys/kernel/sched_upmigrate
echo 85 > /proc/sys/kernel/sched_downmigrate
echo 19 > /proc/sys/kernel/sched_upmigrate_min_nice
echo 1 > /sys/devices/system/cpu/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpufreq/interactive/use_migration_notif
echo 200000 > /proc/sys/kernel/sched_freq_inc_notify
echo 200000 > /proc/sys/kernel/sched_freq_dec_notify
# …共 32 行，全文见 extract/soc_powercfg/msm8953/active-base.sh
```

基线 `conservative-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 3 > /proc/sys/kernel/sched_window_stats_policy
echo 3 > /proc/sys/kernel/sched_ravg_hist_size
echo 15 > /proc/sys/kernel/sched_init_task_load
echo 3 > /proc/sys/kernel/sched_spill_nr_run
echo 1 > /proc/sys/kernel/sched_restrict_cluster_spill
echo 1 > /sys/devices/system/cpu/cpu0/online
echo "interactive" > /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
echo "19000 1401600:39000" > /sys/devices/system/cpu/cpufreq/interactive/above_hispeed_delay
echo 85 > /sys/devices/system/cpu/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpufreq/interactive/timer_rate
echo 1401600 > /sys/devices/system/cpu/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpufreq/interactive/io_is_busy
echo "85 1401600:80" > /sys/devices/system/cpu/cpufreq/interactive/target_loads
echo 39000 > /sys/devices/system/cpu/cpufreq/interactive/min_sample_time
echo 40000 > /sys/devices/system/cpu/cpufreq/interactive/sampling_down_factor
echo 652800 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
echo 1 > /sys/module/msm_thermal/core_control/enabled
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 85 > /proc/sys/kernel/sched_upmigrate
echo 85 > /proc/sys/kernel/sched_downmigrate
echo 19 > /proc/sys/kernel/sched_upmigrate_min_nice
echo 1 > /sys/devices/system/cpu/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpufreq/interactive/use_migration_notif
echo 200000 > /proc/sys/kernel/sched_freq_inc_notify
# …共 33 行，全文见 extract/soc_powercfg/msm8953/conservative-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 152800~1840000 | cpu0 5000~1401600 | 1036800 | — | — | — |
| **均衡 balance** | cpu0 152800~2016000 | cpu0 5000~1560000 | 1401600 | — | — | — |
| **性能 performance** | cpu0 652800~2016000 | cpu0 152800~2016000 | 1401600 | — | — | — |
| **极速 fast** | cpu0 2016000~2900000 | cpu0 1401600~2560000 | 1840000 | — | — | — |

### `msm8974` — 高通 MSM8974 骁龙 800 / 801

基线 `active-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
stop thermal-engine
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo N > /sys/module/msm_thermal/parameters/enabled
```

基线 `conservative-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
stop thermal-engine
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo N > /sys/module/msm_thermal/parameters/enabled
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 300000~1958400 | cpu0 300000~1958400 | — | — | — | — |
| **均衡 balance** | cpu0 300000~2457600 | cpu0 300000~2265600 | — | — | — | — |
| **性能 performance** | cpu0 960000~2457600 | cpu0 300000~2457600 | — | — | — | — |
| **极速 fast** | cpu0 1574400~2457600 | cpu0 960000~2457600 | — | — | — | — |

### `msm8996` — 高通 MSM8996 骁龙 820 / 821

基线 `active-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo "interactive" > /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_migration_notif
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/above_hispeed_delay
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 960000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/devices/system/cpu/cpu2/online
echo "interactive" > /sys/devices/system/cpu/cpu2/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/use_migration_notif
echo "19000 1036800:39000 1324800:19000" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/above_hispeed_delay
echo 97 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 940000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
echo "85 1500000:90 1800000:70" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu2/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/module/msm_thermal/core_control/enabled
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
# …共 71 行，全文见 extract/soc_powercfg/msm8996/active-base.sh
```

基线 `conservative-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo "interactive" > /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_migration_notif
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/above_hispeed_delay
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 700000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/devices/system/cpu/cpu2/online
echo "interactive" > /sys/devices/system/cpu/cpu2/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/use_migration_notif
echo "19000 1036800:39000 1324800:19000" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/above_hispeed_delay
echo 97 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 940000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
echo "85 1500000:90 1800000:87" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu2/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/module/msm_thermal/core_control/enabled
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
# …共 67 行，全文见 extract/soc_powercfg/msm8996/conservative-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 300000~850000 / cpu2 300000~960000 | cpu0 300000~850000 / cpu2 300000~960000 | 480000, 480000 | — | — | — |
| **均衡 balance** | cpu0 300000~1824000 / cpu2 300000~1824000 | cpu0 300000~1248000 / cpu2 300000~1555000 | 94000, 96000 | — | — | — |
| **性能 performance** | cpu0 300000~2500000 / cpu2 300000~2500000 | cpu0 300000~1824000 / cpu2 300000~1824000 | 1150000, 1248000 | — | — | — |
| **极速 fast** | cpu0 300000~2500000 / cpu2 300000~2500000 | cpu0 300000~2500000 / cpu2 300000~2500000 | 1150000, 1248000 | — | — | — |

### `msm8998` — 高通 MSM8998 骁龙 835

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
chmod 0755 /sys/devices/system/cpu/cpu0/online
chmod 0755 /sys/devices/system/cpu/cpu1/online
chmod 0755 /sys/devices/system/cpu/cpu2/online
chmod 0755 /sys/devices/system/cpu/cpu3/online
chmod 0755 /sys/devices/system/cpu/cpu4/online
chmod 0755 /sys/devices/system/cpu/cpu5/online
chmod 0755 /sys/devices/system/cpu/cpu6/online
chmod 0755 /sys/devices/system/cpu/cpu7/online
echo 1 > /proc/sys/kernel/sched_migration_fixup
echo 95 > /proc/sys/kernel/sched_upmigrate
echo 90 > /proc/sys/kernel/sched_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 95 > /proc/sys/kernel/sched_group_downmigrate
echo 0 > /proc/sys/kernel/sched_select_prev_cpu_us
echo 400000 > /proc/sys/kernel/sched_freq_inc_notify
echo 400000 > /proc/sys/kernel/sched_freq_dec_notify
echo 5 > /proc/sys/kernel/sched_spill_nr_run
echo 1 > /proc/sys/kernel/sched_restrict_cluster_spill
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 1 > /sys/devices/system/cpu/cpu0/online
echo "interactive" > /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_sched_load
# …共 76 行，全文见 extract/soc_powercfg/msm8998/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 5000~1401600 / cpu4 5000~1497600 | cpu0 5000~1401600 / cpu4 5000~1344000 | 518400, 576000 | — | — | — |
| **均衡 balance** | cpu0 5000~1670400 / cpu4 5000~1804800 | cpu0 5000~1401600 / cpu4 5000~1497600 | 960000, 1056000 | — | — | — |
| **性能 performance** | cpu0 5000~1900800 / cpu4 5000~2457600 | cpu0 300000~1900800 / cpu4 300000~2035200 | 1478400, 1267200 | — | — | — |
| **极速 fast** | cpu0 300000~2500000 / cpu4 1056000~2750000 | cpu0 300000~2500000 / cpu4 300000~2750000 | 1036800, 1497600 | — | — | — |

### `msmnile` — 高通 SM8150 骁龙 855 / 855+

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
chmod 0755 /sys/devices/system/cpu/cpu0/online
chmod 0755 /sys/devices/system/cpu/cpu1/online
chmod 0755 /sys/devices/system/cpu/cpu2/online
chmod 0755 /sys/devices/system/cpu/cpu3/online
chmod 0755 /sys/devices/system/cpu/cpu4/online
chmod 0755 /sys/devices/system/cpu/cpu5/online
chmod 0755 /sys/devices/system/cpu/cpu6/online
chmod 0755 /sys/devices/system/cpu/cpu7/online
echo 2 > /sys/devices/system/cpu/cpu4/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu4/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu4/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu4/core_ctl/offline_delay_ms
echo 3 > /sys/devices/system/cpu/cpu4/core_ctl/task_thres
echo 0 > /sys/devices/system/cpu/cpu7/core_ctl/min_cpus
echo 60 > /sys/devices/system/cpu/cpu7/core_ctl/busy_up_thres
echo 30 > /sys/devices/system/cpu/cpu7/core_ctl/busy_down_thres
echo 100 > /sys/devices/system/cpu/cpu7/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/task_thres
echo 1 > /sys/devices/system/cpu/cpu7/core_ctl/nr_prev_assist_thresh
echo 0 > /sys/devices/system/cpu/cpu0/core_ctl/enable
echo 95 95 > /proc/sys/kernel/sched_upmigrate
echo 85 85 > /proc/sys/kernel/sched_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 95 > /proc/sys/kernel/sched_group_downmigrate
echo 1 > /proc/sys/kernel/sched_walt_rotate_big_tasks
echo 0-2     > /dev/cpuset/background/cpus
echo 0-3     > /dev/cpuset/system-background/cpus
echo 4-7     > /dev/cpuset/foreground/boost/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7     > /dev/cpuset/top-app/cpus
# …共 65 行，全文见 extract/soc_powercfg/msmnile/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 300000~1708800 / policy4 710400~1612800 / policy7 825600~1920000 | policy0 300000~1708800 / policy4 710400~1401600 / policy7 825600~1497600 | 1209600 825600 940800 | "75 75" "87 90" "160" "260" | 0 0 0 5000 0 5000 | '0-2' '0-3' '0-3' '0-7' |
| **均衡 balance** | policy0 300000~1785600 / policy4 710400~1920000 / policy7 825600~2323200 | policy0 300000~1708800 / policy4 710400~1708800 / policy7 825600~1920000 | 1478400 1056000 1286400 | "65 70" "80 87" "120" "200" | 0 0 0 500 0 500 | '0-2' '0-3' '0-6' '0-7' |
| **性能 performance** | policy0 300000~1785600 / policy4 710400~2419200 / policy7 825600~2841600 | policy0 300000~1785600 / policy4 710400~2419200 / policy7 825600~2841600 | 1632000 1708800 2016000 | "60 70" "72 83" "85" "100" | 0 0 0 0 0 0 | '0-2' '0-3' '0-6' '0-7' |
| **极速 fast** | policy0 1036800~1785600 / policy4 1612800~2600000 / policy7 1708800~3200000 | policy0 1209600~1785600 / policy4 1497600~2600000 / policy7 1497600~3200000 | 0 0 0 | "55 69" "68 79" "300" "400" | 50000 0 20000 0 20000 0 | '0-1' '0-3' '0-6' '0-7' |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave ctl_on=cpu4 cpu7
active/powersave set_cpu_pl=0
active/powersave sched_boost=1 0
active/powersave stune_top_app=0 0
active/powersave set_hispeed_load=90 90 90
active/balance ctl_on=cpu4 cpu7
active/balance set_cpu_pl=1
active/balance sched_boost=1 0
active/balance stune_top_app=0 0
active/balance set_hispeed_load=80 90 90
active/performance ctl_off=cpu4 cpu7
active/performance set_cpu_pl=1
active/performance sched_boost=1 0
active/performance stune_top_app=0 0
active/performance set_hispeed_load=60 70 80
active/fast ctl_off=cpu4 cpu7
active/fast set_cpu_pl=1
active/fast sched_boost=1 0
active/fast stune_top_app=1 0
active/fast set_hispeed_load=50 60 70
conservative/powersave ctl_on=cpu4 cpu7
conservative/powersave set_cpu_pl=0
conservative/powersave sched_boost=0 0
conservative/powersave stune_top_app=0 0
conservative/powersave set_hispeed_load=80 90 90
conservative/balance ctl_on=cpu4 cpu7
conservative/balance set_cpu_pl=1
conservative/balance sched_boost=1 0
conservative/balance stune_top_app=0 0
conservative/balance set_hispeed_load=80 90 90
conservative/performance ctl_off=cpu4 cpu7
conservative/performance set_cpu_pl=1
conservative/performance sched_boost=1 0
conservative/performance stune_top_app=0 0
conservative/performance set_hispeed_load=60 70 80
conservative/fast ctl_off=cpu4 cpu7
conservative/fast set_cpu_pl=1
conservative/fast sched_boost=1 0
conservative/fast stune_top_app=1 0
conservative/fast set_hispeed_load=50 60 70
```

### `mt6873` — 联发科 MT6873 天玑 800（同族 MT6875=820、MT6885=1000L、MT6889=1000+）

平台备注（原 `info.txt`）：mt6889：天玑1000（+） mt6885：天玑1000l mt6875：天玑820 mt6873：天玑800

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
ged enable_cpu_boost 0
ged gx_force_cpu_boost 0
echo 0 > /sys/kernel/debug/eara_thermal/enable
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | ppm-cluster0 500000~1812000 / ppm-cluster1 774000~1933000 | ppm-cluster0 500000~1812000 / ppm-cluster1 774000~1933000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **均衡 balance** | ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2433000 | ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2266000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **性能 performance** | ppm-cluster0 1181000~2000000 / ppm-cluster1 1300000~2600000 | ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2600000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **极速 fast** | ppm-cluster0 1812000~2000000 / ppm-cluster1 1933000~2600000 | ppm-cluster0 1812000~2000000 / ppm-cluster1 1633000~2600000 | — | — | — | 0 0-3 0-7 0-7 0-3 |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave max_freq=1812000 1933000
active/powersave min_freq=500000 774000
active/powersave eas=0 2
active/powersave cpufreq=1 0
active/balance max_freq=2000000 2433000
active/balance min_freq=500000 774000
active/balance eas=0 0
active/balance cpufreq=0 0
active/performance max_freq=2000000 2600000
active/performance min_freq=1181000 1300000
active/performance eas=20 0
active/performance cpufreq=3 1
active/fast max_freq=2000000 2600000
active/fast min_freq=1812000 1933000
active/fast eas=50 0
active/fast cpufreq=3 1
conservative/powersave max_freq=1812000 1933000
conservative/powersave min_freq=500000 774000
conservative/powersave eas=0 2
conservative/powersave cpufreq=1 0
conservative/balance max_freq=2000000 2266000
conservative/balance min_freq=500000 774000
conservative/balance eas=0 0
conservative/balance cpufreq=0 0
conservative/performance max_freq=2000000 2600000
conservative/performance min_freq=500000 774000
conservative/performance eas=10 0
conservative/performance cpufreq=3 1
conservative/fast max_freq=2000000 2600000
conservative/fast min_freq=1812000 1633000
conservative/fast eas=20 0
conservative/fast cpufreq=3 1
```

### `mt6885` — 联发科 MT6885 天玑 1000L（同族见 mt6873/info.txt）

平台备注（原 `info.txt`）：mt6889：天玑1000（+） mt6885：天玑1000l mt6875：天玑820 mt6873：天玑800

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1927000 | ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1622000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **均衡 balance** | ppm-cluster0 500000~2000000 / ppm-cluster1 730000~2433000 | ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1927000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **性能 performance** | ppm-cluster0 1181000~2000000 / ppm-cluster1 1367000~2600000 | ppm-cluster0 500000~2000000 / ppm-cluster1 730000~2600000 | — | — | — | 0-1 0-3 0-7 0-7 0-3 |
| **极速 fast** | ppm-cluster0 1791000~2000000 / ppm-cluster1 1927000~2600000 | ppm-cluster0 1791000~2000000 / ppm-cluster1 1622000~2600000 | — | — | — | 0 0-3 0-7 0-7 0-3 |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave max_freq=2000000 1927000
active/powersave min_freq=500000 730000
active/balance max_freq=2000000 2433000
active/balance min_freq=500000 730000
active/performance max_freq=2000000 2600000
active/performance min_freq=1181000 1367000
active/fast max_freq=2000000 2600000
active/fast min_freq=1791000 1927000
conservative/powersave max_freq=2000000 1622000
conservative/powersave min_freq=500000 730000
conservative/balance max_freq=2000000 1927000
conservative/balance min_freq=500000 730000
conservative/performance max_freq=2000000 2600000
conservative/performance min_freq=500000 730000
conservative/fast max_freq=2000000 2600000
conservative/fast min_freq=1791000 1622000
```

### `sdm710` — 高通 SDM710 骁龙 710

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
chmod 0755 /sys/devices/system/cpu/cpu0/online
chmod 0755 /sys/devices/system/cpu/cpu1/online
chmod 0755 /sys/devices/system/cpu/cpu2/online
chmod 0755 /sys/devices/system/cpu/cpu3/online
chmod 0755 /sys/devices/system/cpu/cpu4/online
chmod 0755 /sys/devices/system/cpu/cpu5/online
chmod 0755 /sys/devices/system/cpu/cpu6/online
chmod 0755 /sys/devices/system/cpu/cpu7/online
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:0 5:0 6:2208000 7:0" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo 400 > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo 'Y' > /sys/module/cpu_boost/parameters/sched_boost_on_powerkey_input
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 0-1 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 6-7 > /dev/cpuset/foreground/boost/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 5000~1612800 / policy6 5000~5000 | policy0 5000~1612800 / policy6 5000~5000 | 1209600, 825600 | 100 120 300 400 | — | — |
| **均衡 balance** | policy0 5000~1708800 / policy6 5000~2208000 | policy0 5000~1708800 / policy6 5000~1996800 | 1324800, 1132800 | 89 99 300 400 | — | — |
| **性能 performance** | policy0 300000~2500000 / policy6 300000~2750000 | policy0 300000~1708800 / policy6 300000~2208000 | 1478400, 1267200 | 89 98 300 400 | — | — |
| **极速 fast** | policy0 1708800~2500000 / policy6 1267200~2750000 | policy0 1516800~2500000 / policy6 1267200~2750000 | 1708800, 2208000 | 75 96 320 420 | — | — |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave set_input_boost_freq=0 0 0
active/balance set_input_boost_freq=1209600 0 40
active/performance set_input_boost_freq=1324800 1536000 40
active/fast set_input_boost_freq=1708800 2208000 120
conservative/powersave set_input_boost_freq=0 0 0
conservative/balance set_input_boost_freq=1209600 0 40
conservative/performance set_input_boost_freq=1324800 1536000 40
conservative/fast set_input_boost_freq=1708800 2208000 40
```

### `sdm845` — 高通 SDM845 骁龙 845

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
chmod 0755 /sys/devices/system/cpu/cpu0/online
chmod 0755 /sys/devices/system/cpu/cpu1/online
chmod 0755 /sys/devices/system/cpu/cpu2/online
chmod 0755 /sys/devices/system/cpu/cpu3/online
chmod 0755 /sys/devices/system/cpu/cpu4/online
chmod 0755 /sys/devices/system/cpu/cpu5/online
chmod 0755 /sys/devices/system/cpu/cpu6/online
chmod 0755 /sys/devices/system/cpu/cpu7/online
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:2208000 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo 400 > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:2208000 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo "40" > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo 'Y' > /sys/module/cpu_boost/parameters/sched_boost_on_powerkey_input
echo 0-1 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 4-7 > /dev/cpuset/foreground/boost/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
# …共 32 行，全文见 extract/soc_powercfg/sdm845/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | cpu0 5000~1516800 / cpu4 5000~1612800 | cpu0 5000~1420800 / cpu4 5000~1459200 | 518400, 652800 | — | — | — |
| **均衡 balance** | cpu0 5000~1766400 / cpu4 5000~1996800 | cpu0 5000~1516800 / cpu4 5000~1612800 | 960000, 1056000 | — | — | — |
| **性能 performance** | cpu0 5000~1766400 / cpu4 5000~2649600 | cpu0 5000~1766400 / cpu4 5000~2323200 | 1478400, 1267200 | — | — | — |
| **极速 fast** | cpu0 5000~2500000 / cpu4 1267200~3500000 | cpu0 5000~2500000 / cpu4 1267200~3500000 | 1036800, 1420800 | — | — | — |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave set_input_boost_freq=0 0 0
active/balance set_input_boost_freq=1228800 0 40
active/performance set_input_boost_freq=1689600 1459200 80
active/fast set_input_boost_freq=1689600 1804800 80
conservative/powersave set_input_boost_freq=0 0 0
conservative/balance set_input_boost_freq=1228800 0 40
conservative/performance set_input_boost_freq=1689600 1459200 80
conservative/fast set_input_boost_freq=1689600 1804800 80
```

### `sm6150` — 高通 SM6150 骁龙 675 / 678

基线 `powercfg-base.sh`（init 时执行一次，CPU 相关行）：

```sh
chmod 0755 /sys/devices/system/cpu/cpu0/online
chmod 0755 /sys/devices/system/cpu/cpu1/online
chmod 0755 /sys/devices/system/cpu/cpu2/online
chmod 0755 /sys/devices/system/cpu/cpu3/online
chmod 0755 /sys/devices/system/cpu/cpu4/online
chmod 0755 /sys/devices/system/cpu/cpu5/online
chmod 0755 /sys/devices/system/cpu/cpu6/online
chmod 0755 /sys/devices/system/cpu/cpu7/online
echo 0 0 1 1 1 1 > /sys/devices/system/cpu/cpu0/core_ctl/not_preferred
echo 2 > /sys/devices/system/cpu/cpu0/core_ctl/min_cpus
echo 70 > /sys/devices/system/cpu/cpu0/core_ctl/busy_up_thres
echo 50 > /sys/devices/system/cpu/cpu0/core_ctl/busy_down_thres
echo 0 > /sys/devices/system/cpu/cpu0/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu0/core_ctl/enable
echo 1 1 > /sys/devices/system/cpu/cpu6/core_ctl/not_preferred
echo 0 > /sys/devices/system/cpu/cpu6/core_ctl/min_cpus
echo 85 > /sys/devices/system/cpu/cpu6/core_ctl/busy_up_thres
echo 65 > /sys/devices/system/cpu/cpu6/core_ctl/busy_down_thres
echo 20 > /sys/devices/system/cpu/cpu6/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu6/core_ctl/enable
echo 65 > /proc/sys/kernel/sched_downmigrate
echo 71 > /proc/sys/kernel/sched_upmigrate
echo 85 > /proc/sys/kernel/sched_group_downmigrate
echo 100 > /proc/sys/kernel/sched_group_upmigrate
echo 1 > /proc/sys/kernel/sched_walt_rotate_big_tasks
echo -6 >  /sys/devices/system/cpu/cpu6/sched_load_boost
echo -6 >  /sys/devices/system/cpu/cpu7/sched_load_boost
echo 85 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_load
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
# …共 47 行，全文见 extract/soc_powercfg/sm6150/powercfg-base.sh
```

| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |
|---|---|---|---|---|---|---|
| **省电 powersave** | policy0 5000~1612800 / policy6 5000~1555200 | policy0 5000~1612800 / policy6 5000~1555200 | 1248000 806400 | 75 92 380 500 | 0 0 500 1000 | '0-1' '0-3' '0-3' '0-7' |
| **均衡 balance** | policy0 5000~1708800 / policy6 5000~1843200 | policy0 5000~1708800 / policy6 5000~1708800 | 1248000 1209600 | 68 82 300 400 | 0 0 0 0 | '0-1' '0-3' '0-5' '0-7' |
| **性能 performance** | policy0 300000~2500000 / policy6 300000~2750000 | policy0 300000~1804800 / policy6 300000~2208000 | 1708800 1209600 | 60 78 300 400 | 2000 1000 0 0 | '0-1' '0-3' '0-5' '0-7' |
| **极速 fast** | policy0 1708800~2500000 / policy6 1209600~2750000 | policy0 1708800~2500000 / policy6 1209600~2750000 | 300000 300000 | 50 75 300 400 | 5000 2000 0 0 | '0-1' '0-3' '0-5' '0-7' |

其余 CPU 动作（全量，`profile/模式 函数=参数`）：

```
active/powersave ctl_on=cpu0 cpu6
active/powersave sched_boost=0 0
active/powersave stune_top_app=0 0
active/powersave set_input_boost_freq=0 0 0
active/balance ctl_on=cpu6
active/balance ctl_off=cpu0
active/balance sched_boost=1 0
active/balance stune_top_app=0 0
active/balance set_input_boost_freq=0 0 0
active/performance sched_boost=1 0
active/performance stune_top_app=0 0
active/performance set_input_boost_freq=1804800 1939200 120
active/fast sched_boost=1 1
active/fast stune_top_app=1 20
active/fast set_input_boost_freq=1804800 1939200 500
conservative/powersave ctl_on=cpu0 cpu6
conservative/powersave sched_boost=0 0
conservative/powersave stune_top_app=0 0
conservative/powersave set_input_boost_freq=0 0 0
conservative/balance ctl_on=cpu6
conservative/balance ctl_off=cpu0
conservative/balance sched_boost=1 0
conservative/balance stune_top_app=0 0
conservative/balance set_input_boost_freq=0 0 0
conservative/performance ctl_off=cpu0 cpu6
conservative/performance sched_boost=1 0
conservative/performance stune_top_app=1 0
conservative/performance set_input_boost_freq=0 0 0
conservative/fast ctl_off=cpu0 cpu6
conservative/fast sched_boost=1 1
conservative/fast stune_top_app=1 30
conservative/fast set_input_boost_freq=1804800 1939200 120
```


## 3. 跨 SoC 对照：性能/极速档的硬件上限用法

| 平台 | SoC | performance 各簇上限 | fast（极速）各簇上限 |
|---|---|---|---|
| `exynos5` | 三星 Exynos 5 Octa（5420/5422 等） | cpu0=1900000 / cpu4=2392000 | cpu0=3000000 / cpu4=2900000 |
| `kona` | 高通 SM8250 骁龙 865 / 865+ | policy0=1804800 / policy4=2419200 / policy7=3200000 | policy0=1804800 / policy4=2600000 / policy7=3200000 |
| `lahaina` | 高通 SM8350 骁龙 888 / 888+ | policy0=1804800 / policy4=2419200 / policy7=2841600 | policy0=1804800 / policy4=2600000 / policy7=3200000 |
| `lito` | 高通 SM7250 骁龙 765 / 765G / 768G | policy0=1804800 / policy6=2208000 / policy7=2400000 | policy0=1804800 / policy6=2208000 / policy7=2400000 |
| `msm8952` | 高通 MSM8952 骁龙 617（含 msm8976：骁龙 650/652/653/660） | cpu0=1800000 / cpu4=1800000 | cpu0=3072000 / cpu4=3072000 |
| `msm8953` | 高通 MSM8953 骁龙 625 / 626 / 630 | cpu0=2016000 | cpu0=2900000 |
| `msm8974` | 高通 MSM8974 骁龙 800 / 801 | cpu0=2457600 | cpu0=2457600 |
| `msm8996` | 高通 MSM8996 骁龙 820 / 821 | cpu0=2500000 / cpu2=2500000 | cpu0=2500000 / cpu2=2500000 |
| `msm8998` | 高通 MSM8998 骁龙 835 | cpu0=1900800 / cpu4=2457600 | cpu0=2500000 / cpu4=2750000 |
| `msmnile` | 高通 SM8150 骁龙 855 / 855+ | policy0=1785600 / policy4=2419200 / policy7=2841600 | policy0=1785600 / policy4=2600000 / policy7=3200000 |
| `mt6873` | 联发科 MT6873 天玑 800（同族 MT6875=820、MT6885=1000L、MT6889=1000+） | ppm-cluster0=2000000 / ppm-cluster1=2600000 | ppm-cluster0=2000000 / ppm-cluster1=2600000 |
| `mt6885` | 联发科 MT6885 天玑 1000L（同族见 mt6873/info.txt） | ppm-cluster0=2000000 / ppm-cluster1=2600000 | ppm-cluster0=2000000 / ppm-cluster1=2600000 |
| `sdm710` | 高通 SDM710 骁龙 710 | policy0=2500000 / policy6=2750000 | policy0=2500000 / policy6=2750000 |
| `sdm845` | 高通 SDM845 骁龙 845 | cpu0=1766400 / cpu4=2649600 | cpu0=2500000 / cpu4=3500000 |
| `sm6150` | 高通 SM6150 骁龙 675 / 678 | policy0=2500000 / policy6=2750000 | policy0=2500000 / policy6=2750000 |

## 4. Scene 9.2.11 / N1 的 CPU 配置面（已无 per-SoC 脚本）

9.x 起 Scene 不再按 SoC 下发脚本，改为「运行时读拓扑 + 统一的参数项」，CPU 相关项共 36 个，全部是 sysfs/proc 直写：

| 分组文件 | 项 | 节点 | 类型 |
|---|---|---|---|
| `perf_controller` | downmigrate/upmigrate / sched_downmigrate | /proc/sys/kernel/sched_downmigrate | string |
| `perf_controller` | downmigrate/upmigrate / sched_upmigrate | /proc/sys/kernel/sched_upmigrate | string |
| `perf_controller` | downmigrate/upmigrate / sched_group_downmigrate | /proc/sys/kernel/sched_group_downmigrate | string |
| `perf_controller` | downmigrate/upmigrate / sched_group_upmigrate | /proc/sys/kernel/sched_group_upmigrate | string |
| `perf_controller` | mask force / sched_force_lb_enable | /proc/sys/kernel/sched_force_lb_enable | boolean |
| `perf_controller` | mask force / sched_lib_name | /proc/sys/kernel/sched_lib_mask_force | string |
| `perf_controller` | mask force / sched_lib_name | /proc/sys/kernel/sched_lib_name | string |
| `perf_controller` | boost / sched_boost | /proc/sys/kernel/sched_boost | number |
| `perf_controller` | * / sched_energy_aware | /proc/sys/kernel/sched_energy_aware | boolean |
| `perf_stune` | * / boost | /dev/stune/cpu.schedtune.boost | number |
| `perf_stune` | * / prefer_idle | /dev/stune/schedtune.prefer_idle | boolean |
| `perf_stune` | * / sched_boost_no_override | /dev/stune/schedtune.sched_boost_no_override | boolean |
| `perf_stune` | background / boost | /dev/stune/background/cpu.schedtune.boost | number |
| `perf_stune` | background / prefer_idle | /dev/stune/background/schedtune.prefer_idle | boolean |
| `perf_stune` | background / sched_boost_no_override | /dev/stune/background/schedtune.sched_boost_no_override | boolean |
| `perf_stune` | foreground / boost | /dev/stune/foreground/cpu.schedtune.boost | number |
| `perf_stune` | foreground / prefer_idle | /dev/stune/foreground/schedtune.prefer_idle | boolean |
| `perf_stune` | foreground / sched_boost_no_override | /dev/stune/foreground/schedtune.sched_boost_no_override | boolean |
| `perf_stune` | top-app / boost | /dev/stune/top-app/cpu.schedtune.boost | number |
| `perf_stune` | top-app / prefer_idle | /dev/stune/top-app/schedtune.prefer_idle | boolean |
| `perf_stune` | top-app / sched_boost_no_override | /dev/stune/top-app/schedtune.sched_boost_no_override | boolean |
| `perf_uclamp` | background / uclamp.min | /dev/cpuctl/background/cpu.uclamp.min | decimal |
| `perf_uclamp` | background / uclamp.max | /dev/cpuctl/background/cpu.uclamp.max | decimal |
| `perf_uclamp` | background / latency_sensitive | /dev/cpuctl/background/cpu.uclamp.latency_sensitive | boolean |
| `perf_uclamp` | background / sched_boost_no_override | /dev/cpuctl/background/cpu.uclamp.sched_boost_no_override | boolean |
| `perf_uclamp` | background / cpu.shares | /dev/cpuctl/background/cpu.shares | number |
| `perf_uclamp` | foreground / uclamp.min | /dev/cpuctl/foreground/cpu.uclamp.min | decimal |
| `perf_uclamp` | foreground / uclamp.max | /dev/cpuctl/foreground/cpu.uclamp.max | decimal |
| `perf_uclamp` | foreground / latency_sensitive | /dev/cpuctl/foreground/cpu.uclamp.latency_sensitive | boolean |
| `perf_uclamp` | foreground / sched_boost_no_override | /dev/cpuctl/foreground/cpu.uclamp.sched_boost_no_override | boolean |
| `perf_uclamp` | foreground / cpu.shares | /dev/cpuctl/foreground/cpu.shares | number |
| `perf_uclamp` | top-app / uclamp.min | /dev/cpuctl/top-app/cpu.uclamp.min | decimal |
| `perf_uclamp` | top-app / uclamp.max | /dev/cpuctl/top-app/cpu.uclamp.max | decimal |
| `perf_uclamp` | top-app / latency_sensitive | /dev/cpuctl/top-app/cpu.uclamp.latency_sensitive | boolean |
| `perf_uclamp` | top-app / sched_boost_no_override | /dev/cpuctl/top-app/cpu.uclamp.sched_boost_no_override | boolean |
| `perf_uclamp` | top-app / cpu.shares | /dev/cpuctl/top-app/cpu.shares | number |

另外两项 CPU 侧配置不在 schema 里，而在 `features/*.conf`（N1）与 `/data/powercfg.json`（9.x 兼容）：

- `limiter.conf`：限频器（每簇上限、负载计算方法、温控门限）；
- `fas.conf`：帧率闭环调度（目标帧率、margin、kp、温控阈值），CPU 频率由它算出来；
- `bypass_power.conf`：旁路供电（充电时绕过限频）。

## 5. 怎么用

1. 只想要某台机器的配置：直接打开 `extract/soc_powercfg/<平台>/`，四个脚本就是 Scene 干活的全部内容；
2. 想在别的机器上生效：把该平台的 `active.sh`（或 `conservative.sh`）、`powercfg-base.sh`、`powercfg-utils.sh` 一起丢到 `/data/powercfg/`，
   软链/复制成 `/data/powercfg.sh`，`chmod 0644`，Scene 会优先用它；
3. 想移植到自研模块（如 dore）：照 §3 把四个模式的上限换算成百分比（`上限 / hardware_max`），
   就得到 Scene 各档的等效比例，可直接写进 profile 的 `soft_limit_pct` / `floor_pct`；
4. 频率档位本身不在这套脚本里（Scene 读 `scaling_available_frequencies`），所以换档不会失效；失效的只有设备专属节点（`msm_performance`、`core_ctl`、`ppm`）。

## 6. 文件清单

| 路径 | 说明 |
|---|---|
| `extract/soc_powercfg/<平台>/` | 原文脚本（15 平台 + 模板，逐字节复制） |
| `extract/soc_powercfg/<平台>/CPU_CONFIG.md` | 该平台全部 CPU 配置原文 + 函数→节点映射 |
| `extract/soc_powercfg/soc_cpu_configs.json` | 结构化数据（平台/模式/簇/参数） |
| `tools/extract_soc_cpu.py` | 生成器（可重跑） |
| `SOC_CPU_CONFIGS.md` | 本文档 |
