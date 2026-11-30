# `lahaina` —— CPU 配置原文

对应 SoC：高通 SM8350 骁龙 888 / 888+

目录文件：active.sh, conservative.sh, powercfg-base.sh, powercfg-utils.sh, powercfg_extra.json

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy4/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy4/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy7/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy7/scaling_max_freq |
| `set_hispeed_freq` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq → /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq → /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq |
| `set_hispeed_load` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_load → /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_load → /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_load |
| `sched_config` | /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate |
| `sched_limit` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy4/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy4/schedutil/up_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us |
| `cpuset` | /dev/cpuset/background/cpus → /dev/cpuset/system-background/cpus → /dev/cpuset/foreground/cpus → /dev/cpuset/top-app/cpus |
| `sched_boost` | /proc/sys/kernel/sched_boost_top_app → /proc/sys/kernel/sched_boost |
| `set_cpu_pl` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl → /sys/devices/system/cpu/cpufreq/policy4/schedutil/pl → /sys/devices/system/cpu/cpufreq/policy7/schedutil/pl |
| `ctl_on` | /sys/devices/system/cpu/$1/core_ctl/enable → /sys/devices/system/cpu/$1/core_ctl/min_cpus → /sys/devices/system/cpu/$1/core_ctl/min_cpus |
| `ctl_off` | /sys/devices/system/cpu/$1/core_ctl/enable |
| `set_ctl` | /sys/devices/system/cpu/$1/core_ctl/busy_up_thres → /sys/devices/system/cpu/$1/core_ctl/busy_down_thres → /sys/devices/system/cpu/$1/core_ctl/offline_delay_ms |

## powercfg-base.sh（init 基线，CPU 相关行）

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
echo 1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl
echo "0:1708800" > /sys/devices/system/cpu/cpu_boost/input_boost_freq
echo 120 > /sys/devices/system/cpu/cpu_boost/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:2342400 5:0 6:0 7:2496000" > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_freq
echo 400 > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_ms
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy4/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/up_rate_limit_us
echo 1555200 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy7/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us
echo 1670400 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/pl
set_cpuset(){
echo $pid > /dev/cpuset/$2/cgroup.procs
echo $pid > /dev/stune/$2/cgroup.procs
set_cpuset surfaceflinger top-app
set_cpuset system_server top-app
set_cpuset vendor.qti.hardware.display.composer-service top-app
ctl_off cpu0
ctl_off cpu4
ctl_off cpu7
disable_migt
```

## active.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1555200 / policy7 844800~1785600

```sh
sched_boost 0 0
set_hispeed_freq 902400 710400 844800
sched_config "85 75" "96 86" "150" "400"
sched_limit 0 0 0 2000 0 1000
cpuset '0-2' '0-3' '0-3' '0-7'
cpuctl foreground 0 0 0 1
cpuctl background 0 0 0 0
cpuctl top-app 0 0 0 max
thermal_disguise 0
```

## active.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy4 710400~1996800 / policy7 844800~2380800

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1075200 1305600
sched_config "78 70" "89 82" "150" "400"
sched_limit 0 0 0 500 0 500
cpuset '0-2' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 1
cpuctl top-app 0 1 0.25 max
thermal_disguise 0
```

## active.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600

```sh
sched_boost 1 0
set_hispeed_freq 0 0 0
sched_config "62 55" "72 65" "200" "400"
sched_limit 0 0 0 0 0 0
cpuset '0-1' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 max
cpuctl top-app 0 1 0.5 max
thermal_disguise 0
```

## active.sh → fast（极速 fast）

簇：policy0 1401600~1804800 / policy4 1766400~2600000 / policy7 1670400~3200000

```sh
set_hispeed_freq 0 0 0
sched_boost 1 1
sched_config "62 35" "70 50" "300" "400"
sched_limit 5000 0 2000 0 2000 0
cpuset '0' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 max
cpuctl top-app 0 1 max max
thermal_disguise 1
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1555200 / policy7 844800~1785600

```sh
sched_boost 0 0
set_hispeed_freq 902400 710400 844800
sched_config "85 75" "96 86" "150" "400"
sched_limit 0 2000 0 5000 0 1000
cpuset '0-2' '0-3' '0-3' '0-7'
cpuctl foreground 0 0 0 1
cpuctl background 0 0 0 0
cpuctl top-app 0 0 0 max
thermal_disguise 0
```

## conservative.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy4 710400~1881600 / policy7 844800~2035200

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1075200 1305600
sched_config "78 75" "89 86" "150" "400"
sched_limit 0 0 0 500 0 500
cpuset '0-2' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 1
cpuctl top-app 0 1 0 max
thermal_disguise 0
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1766400 2035200
sched_config "65 65" "75 78" "200" "400"
sched_limit 0 0 0 0 0 0
cpuset '0-1' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 max
cpuctl top-app 0 1 0.25 max
thermal_disguise 0
```

## conservative.sh → fast（极速 fast）

簇：policy0 1401600~1804800 / policy4 1440000~2600000 / policy7 1555200~3200000

```sh
set_hispeed_freq 0 0 0
sched_boost 1 0
sched_config "62 40" "70 52" "300" "400"
sched_limit 5000 0 2000 0 2000 0
cpuset '0' '0-3' '0-6' '0-7'
cpuctl foreground 0 1 0 max
cpuctl background 0 1 0 max
cpuctl top-app 0 1 max max
thermal_disguise 1
```
