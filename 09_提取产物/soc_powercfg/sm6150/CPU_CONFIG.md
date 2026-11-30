# `sm6150` —— CPU 配置原文

对应 SoC：高通 SM6150 骁龙 675 / 678

目录文件：active.sh, conservative.sh, powercfg-base.sh, powercfg-utils.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_max_freq |
| `set_hispeed_freq` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq → /sys/devices/system/cpu/cpufreq/policy6/schedutil/hispeed_freq |
| `set_hispeed_load` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_load → /sys/devices/system/cpu/cpufreq/policy6/schedutil/hispeed_load |
| `sched_config` | /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate |
| `sched_limit` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy6/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy6/schedutil/up_rate_limit_us |
| `cpuset` | /dev/cpuset/background/cpus → /dev/cpuset/system-background/cpus → /dev/cpuset/foreground/cpus → /dev/cpuset/top-app/cpus |
| `sched_boost` | /proc/sys/kernel/sched_boost_top_app → /proc/sys/kernel/sched_boost |
| `set_cpu_pl` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/pl → /sys/devices/system/cpu/cpufreq/policy6/schedutil/pl |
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
echo 0-4 > /dev/cpuset/system-background/cpus
echo 6-7 > /dev/cpuset/foreground/boost/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

## active.sh → powersave（省电 powersave）

簇：policy0 5000~1612800 / policy6 5000~1555200

```sh
set_hispeed_freq 1248000 806400
sched_boost 0 0
ctl_on cpu0
ctl_on cpu6
sched_config 75 92 380 500
sched_limit 0 0 500 1000
cpuset '0-1' '0-3' '0-3' '0-7'
```

## active.sh → balance（均衡 balance）

簇：policy0 5000~1708800 / policy6 5000~1843200

```sh
set_hispeed_freq 1248000 1209600
sched_boost 1 0
ctl_off cpu0
ctl_on cpu6
sched_config 68 82 300 400
sched_limit 0 0 0 0
cpuset '0-1' '0-3' '0-5' '0-7'
```

## active.sh → performance（性能 performance）

簇：policy0 300000~2500000 / policy6 300000~2750000

```sh
set_hispeed_freq 1708800 1209600
sched_boost 1 0
ctl_off
ctl_off
sched_config 60 78 300 400
sched_limit 2000 1000 0 0
cpuset '0-1' '0-3' '0-5' '0-7'
```

## active.sh → fast（极速 fast）

簇：policy0 1708800~2500000 / policy6 1209600~2750000

```sh
set_hispeed_freq 300000 300000
sched_boost 1 1
ctl_off
ctl_off
sched_config 50 75 300 400
sched_limit 5000 2000 0 0
cpuset '0-1' '0-3' '0-5' '0-7'
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 5000~1612800 / policy6 5000~1555200

```sh
set_hispeed_freq 1248000 806400
sched_boost 0 0
ctl_on cpu0
ctl_on cpu6
sched_config 85 96 380 500
sched_limit 0 500 0 1000
cpuset '0-1' '0-3' '0-3' '0-7'
```

## conservative.sh → balance（均衡 balance）

簇：policy0 5000~1708800 / policy6 5000~1708800

```sh
set_hispeed_freq 1248000 1209600
sched_boost 1 0
ctl_off cpu0
ctl_on cpu6
sched_config 70 85 300 400
sched_limit 0 0 0 1000
cpuset '0-1' '0-3' '0-5' '0-7'
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy6 300000~2208000

```sh
set_hispeed_freq 1708800 1209600
sched_boost 1 0
ctl_off cpu0
ctl_off cpu6
sched_config 60 78 300 400
sched_limit 1000 0 0 0
cpuset '0-1' '0-3' '0-5' '0-7'
```

## conservative.sh → fast（极速 fast）

簇：policy0 1708800~2500000 / policy6 1209600~2750000

```sh
set_hispeed_freq 300000 300000
sched_boost 1 1
ctl_off cpu0
ctl_off cpu6
sched_config 57 75 300 400
sched_limit 3000 2000 0 0
cpuset '0-1' '0-3' '0-5' '0-7'
```
