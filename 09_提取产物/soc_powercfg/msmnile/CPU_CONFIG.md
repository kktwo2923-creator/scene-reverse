# `msmnile` —— CPU 配置原文

对应 SoC：高通 SM8150 骁龙 855 / 855+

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
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_boost_top_app
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy0/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/rate_limit_us
echo 1209600 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 576000 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy4/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/rate_limit_us
echo 1612800 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy7/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/rate_limit_us
echo 1612800 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/pl
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 120 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:2323200 5:0 6:0 7:2323200" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo 400 > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo 1 > /sys/devices/system/cpu/cpu4/online
echo 1 > /sys/devices/system/cpu/cpu5/online
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
set_cpuset(){
echo $pid > /dev/cpuset/$2/cgroup.procs
echo $pid > /dev/stune/$2/cgroup.procs
set_cpuset surfaceflinger top-app
set_cpuset system_server top-app
set_cpuset vendor.qti.hardware.display.composer-service top-app
set_value 40000000 /proc/sys/kernel/sched_latency_ns
set_value 1000000 /proc/sys/kernel/sched_min_granularity_ns
```

## active.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1612800 / policy7 825600~1920000

```sh
ctl_on cpu4
ctl_on cpu7
sched_boost 1 0
sched_config "75 75" "87 90" "160" "260"
sched_limit 0 0 0 5000 0 5000
set_hispeed_freq 1209600 825600 940800
set_hispeed_load 90 90 90
cpuset '0-2' '0-3' '0-3' '0-7'
```

## active.sh → balance（均衡 balance）

簇：policy0 300000~1785600 / policy4 710400~1920000 / policy7 825600~2323200

```sh
ctl_on cpu4
ctl_on cpu7
sched_boost 1 0
sched_config "65 70" "80 87" "120" "200"
sched_limit 0 0 0 500 0 500
set_hispeed_freq 1478400 1056000 1286400
set_hispeed_load 80 90 90
cpuset '0-2' '0-3' '0-6' '0-7'
```

## active.sh → performance（性能 performance）

簇：policy0 300000~1785600 / policy4 710400~2419200 / policy7 825600~2841600

```sh
ctl_off cpu4
ctl_off cpu7
sched_boost 1 0
sched_config "60 70" "72 83" "85" "100"
sched_limit 0 0 0 0 0 0
set_hispeed_freq 1632000 1708800 2016000
set_hispeed_load 60 70 80
cpuset '0-2' '0-3' '0-6' '0-7'
```

## active.sh → fast（极速 fast）

簇：policy0 1036800~1785600 / policy4 1612800~2600000 / policy7 1708800~3200000

```sh
ctl_off cpu4
ctl_off cpu7
sched_boost 1 0
sched_config "55 69" "68 79" "300" "400"
sched_limit 50000 0 20000 0 20000 0
set_hispeed_freq 0 0 0
set_hispeed_load 50 60 70
cpuset '0-1' '0-3' '0-6' '0-7'
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 300000~1708800 / policy4 710400~1401600 / policy7 825600~1497600

```sh
ctl_on cpu4
ctl_on cpu7
sched_boost 0 0
sched_config "85 85" "96 96" "160" "260"
sched_limit 0 0 0 5000 0 5000
set_hispeed_freq 1209600 825600 940800
set_hispeed_load 80 90 90
cpuset '0-2' '0-3' '0-3' '0-7'
```

## conservative.sh → balance（均衡 balance）

簇：policy0 300000~1708800 / policy4 710400~1708800 / policy7 825600~1920000

```sh
ctl_on cpu4
ctl_on cpu7
sched_boost 1 0
sched_config "78 85" "89 96" "120" "200"
sched_limit 0 0 0 500 0 500
set_hispeed_freq 1478400 1056000 1286400
set_hispeed_load 80 90 90
cpuset '0-2' '0-3' '0-6' '0-7'
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1785600 / policy4 710400~2419200 / policy7 825600~2841600

```sh
ctl_off cpu4
ctl_off cpu7
sched_boost 1 0
sched_config "62 78" "72 85" "85" "100"
sched_limit 0 0 0 0 0 0
set_hispeed_freq 1632000 1708800 2016000
set_hispeed_load 60 70 80
cpuset '0-2' '0-3' '0-6' '0-7'
```

## conservative.sh → fast（极速 fast）

簇：policy0 1209600~1785600 / policy4 1497600~2600000 / policy7 1497600~3200000

```sh
ctl_off cpu4
ctl_off cpu7
sched_boost 1 0
sched_config "55 70" "68 79" "300" "400"
sched_limit 50000 0 20000 0 20000 0
set_hispeed_freq 0 0 0
set_hispeed_load 50 60 70
cpuset '0-1' '0-3' '0-6' '0-7'
```
