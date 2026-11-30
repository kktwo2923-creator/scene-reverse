# `kona` —— CPU 配置原文

对应 SoC：高通 SM8250 骁龙 865 / 865+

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
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us
echo 1248000 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1228800 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 691200 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl
echo "0:1324800" > /sys/devices/system/cpu/cpu_boost/input_boost_freq
echo 120 > /sys/devices/system/cpu/cpu_boost/input_boost_ms
echo "0:1804800 1:0 2:0 3:0 4:2342400 5:0 6:0 7:2361600" > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_freq
echo 400 > /sys/devices/system/cpu/cpu_boost/powerkey_input_boost_ms
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy4/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/up_rate_limit_us
echo 1574400 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy7/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us
echo 1632000 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 1612800 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/pl
set_cpuset(){
echo $pid > /dev/cpuset/$2/cgroup.procs
echo $pid > /dev/stune/$2/cgroup.procs
set_cpuset surfaceflinger top-app
set_cpuset system_server top-app
set_cpuset vendor.qti.hardware.display.composer-service top-app
disable_migt
```

## active.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1574400 / policy7 844800~1747200

```sh
sched_boost 0 0
set_hispeed_freq 1075200 710400 844800
sched_config "70 67" "86 80" "200" "400"
sched_limit 0 0 0 2000 0 1000
cpuset '0-2' '0-3' '0-3' '0-7'
```

## active.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy4 710400~2054400 / policy7 844800~2361600

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1056000 1305600
sched_config "53 65" "70 80" "200" "400"
sched_limit 0 0 0 0 0 0
cpuset '0-2' '0-3' '0-6' '0-7'
```

## active.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~3200000

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1766400 2073600
sched_config "50 63" "65 78" "200" "400"
sched_limit 0 0 0 0 0 0
cpuset '0-1' '0-3' '0-6' '0-7'
```

## active.sh → fast（极速 fast）

簇：policy0 1420800~1804800 / policy4 1766400~2600000 / policy7 1977600~3200000

```sh
set_hispeed_freq 0 0 0
sched_boost 1 1
sched_config "47 60" "60 78" "300" "400"
sched_limit 5000 0 2000 0 2000 0
cpuset '0' '0-3' '0-6' '0-7'
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1574400 / policy7 844800~1747200

```sh
sched_boost 0 0
set_hispeed_freq 1075200 710400 844800
sched_config "72 68" "90 80" "150" "400"
sched_limit 0 0 0 2000 0 1000
cpuset '0-2' '0-3' '0-3' '0-7'
```

## conservative.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy4 710400~1862400 / policy7 844800~2073600

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1056000 1305600
sched_config "70 67" "80 80" "150" "400"
sched_limit 0 0 0 500 0 500
cpuset '0-2' '0-3' '0-6' '0-7'
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy4 710400~2419200 / policy7 825600~2841600

```sh
sched_boost 1 0
set_hispeed_freq 1612800 1766400 2073600
sched_config "65 65" "75 80" "200" "400"
sched_limit 0 0 0 0 0 0
cpuset '0-1' '0-3' '0-6' '0-7'
```

## conservative.sh → fast（极速 fast）

簇：policy0 1248000~1804800 / policy4 1478400~2600000 / policy7 1516800~3200000

```sh
set_hispeed_freq 0 0 0
sched_boost 1 0
sched_config "62 62" "70 78" "300" "400"
sched_limit 5000 0 2000 0 2000 0
cpuset '0' '0-3' '0-6' '0-7'
```
