# `sdm710` —— CPU 配置原文

对应 SoC：高通 SDM710 骁龙 710

目录文件：active.sh, conservative.sh, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_max_freq |
| `sched_config` | /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate |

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

## active.sh → powersave（省电 powersave）

簇：policy0 5000~1612800 / policy6 5000~5000

```sh
echo 0 > /sys/devices/system/cpu/cpu6/online
echo 0 > /sys/devices/system/cpu/cpu7/online
echo 1209600 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 825600 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 100 120 300 400
echo 0-3 > /dev/cpuset/foreground/cpus
```

## active.sh → balance（均衡 balance）

簇：policy0 5000~1708800 / policy6 5000~2208000

```sh
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1324800 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1132800 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 89 99 300 400
echo 0-5 > /dev/cpuset/foreground/cpus
```

## active.sh → performance（性能 performance）

簇：policy0 300000~2500000 / policy6 300000~2750000

```sh
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1478400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1267200 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 89 98 300 400
echo 0-7 > /dev/cpuset/foreground/cpus
```

## active.sh → fast（极速 fast）

簇：policy0 1708800~2500000 / policy6 1267200~2750000

```sh
echo "0:$2 1:$2 2:$2 3:$2 4:$2 5:$2 6:$4 7:$4" > /sys/module/msm_performance/parameters/cpu_max_freq
echo $1 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
echo $2 > /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq
echo $3 > /sys/devices/system/cpu/cpufreq/policy6/scaling_min_freq
echo $4 > /sys/devices/system/cpu/cpufreq/policy6/scaling_max_freq
echo "0:$c0 1:$c0 2:$c0 3:$c0 4:$c0 5:$c0 6:$c1 7:$c1" > /sys/module/cpu_boost/parameters/input_boost_freq
echo $ms > /sys/module/cpu_boost/parameters/input_boost_ms
function sched_config() {
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1708800 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 2208000 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 1 > /proc/sys/kernel/sched_boost
sched_config 75 96 320 420
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 5000~1612800 / policy6 5000~5000

```sh
echo 0 > /sys/devices/system/cpu/cpu6/online
echo 0 > /sys/devices/system/cpu/cpu7/online
echo 1209600 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 825600 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 100 120 300 400
echo 0-3 > /dev/cpuset/foreground/cpus
```

## conservative.sh → balance（均衡 balance）

簇：policy0 5000~1708800 / policy6 5000~1996800

```sh
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1209600 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1132800 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 89 99 300 400
echo 0-5 > /dev/cpuset/foreground/cpus
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1708800 / policy6 300000~2208000

```sh
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1478400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1267200 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
sched_config 89 98 300 400
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → fast（极速 fast）

簇：policy0 1516800~2500000 / policy6 1267200~2750000

```sh
echo "0:$2 1:$2 2:$2 3:$2 4:$2 5:$2 6:$4 7:$4" > /sys/module/msm_performance/parameters/cpu_max_freq
echo $1 > /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq
echo $2 > /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq
echo $3 > /sys/devices/system/cpu/cpufreq/policy6/scaling_min_freq
echo $4 > /sys/devices/system/cpu/cpufreq/policy6/scaling_max_freq
echo "0:$c0 1:$c0 2:$c0 3:$c0 4:$c0 5:$c0 6:$c1 7:$c1" > /sys/module/cpu_boost/parameters/input_boost_freq
echo $ms > /sys/module/cpu_boost/parameters/input_boost_ms
function sched_config() {
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo 1 > /sys/devices/system/cpu/cpu6/online
echo 1 > /sys/devices/system/cpu/cpu7/online
echo 1612800 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1843200 > /sys/devices/system/cpu/cpu6/cpufreq/schedutil/hispeed_freq
echo 1 > /proc/sys/kernel/sched_boost
sched_config 75 96 320 420
echo 0-7 > /dev/cpuset/foreground/cpus
```
