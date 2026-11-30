# `lito` —— CPU 配置原文

对应 SoC：高通 SM7250 骁龙 765 / 765G / 768G

目录文件：active.sh, conservative.sh, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy6/scaling_max_freq → /sys/devices/system/cpu/cpufreq/policy7/scaling_min_freq → /sys/devices/system/cpu/cpufreq/policy7/scaling_max_freq |
| `sched_config` | /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_downmigrate → /proc/sys/kernel/sched_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate → /proc/sys/kernel/sched_group_downmigrate → /proc/sys/kernel/sched_group_upmigrate |
| `sched_limit` | /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy6/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy6/schedutil/up_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us → /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us |

## powercfg-base.sh（init 基线，CPU 相关行）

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
echo 0 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/up_rate_limit_us
echo 1478400 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/pl
echo "schedutil" > /sys/devices/system/cpu/cpufreq/policy7/scaling_governor
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us
echo 0 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us
echo 1766400 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/pl
```

## active.sh → powersave（省电 powersave）

簇：policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1152000 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1401600 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "78 78" "96 96" "300" "400"
sched_limit 0 500 0 1000 0 1000
echo 0-3 > /dev/cpuset/foreground/cpus
```

## active.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1152000 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1401600 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "68 68" "78 78" "300" "400"
sched_limit 0 0 0 500 0 500
echo 0-5 > /dev/cpuset/foreground/cpus
```

## active.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy6 652800~2208000 / policy7 806400~2400000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1478400 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1996800 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "65 65" "75 75" "300" "400"
sched_limit 0 0 0 0 0 0
echo 0-7 > /dev/cpuset/foreground/cpus
```

## active.sh → fast（极速 fast）

簇：policy0 300000~1804800 / policy6 1152000~2208000 / policy7 1401600~2400000

```sh
sched_config() {
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
sched_limit() {
echo $1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us
echo $2 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us
echo $3 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/down_rate_limit_us
echo $4 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/up_rate_limit_us
echo $5 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us
echo $6 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1478400 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 2188800 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "55 55" "68 68" "300" "400"
sched_limit 5000 0 2000 0 2000 0
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → powersave（省电 powersave）

簇：policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1152000 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1401600 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "78 78" "96 96" "300" "400"
sched_limit 0 500 0 1000 0 1000
echo 0-3 > /dev/cpuset/foreground/cpus
```

## conservative.sh → balance（均衡 balance）

簇：policy0 300000~1804800 / policy6 652800~1900800 / policy7 806400~2188800

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1152000 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1401600 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "68 68" "78 78" "300" "400"
sched_limit 0 0 0 500 0 500
echo 0-5 > /dev/cpuset/foreground/cpus
```

## conservative.sh → performance（性能 performance）

簇：policy0 300000~1804800 / policy6 652800~2208000 / policy7 806400~2400000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1478400 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 1766400 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "68 68" "78 78" "300" "400"
sched_limit 0 0 0 0 0 0
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → fast（极速 fast）

簇：policy0 300000~1804800 / policy6 1152000~2208000 / policy7 1401600~2400000

```sh
sched_config() {
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$1" > /proc/sys/kernel/sched_downmigrate
echo "$2" > /proc/sys/kernel/sched_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
echo "$3" > /proc/sys/kernel/sched_group_downmigrate
echo "$4" > /proc/sys/kernel/sched_group_upmigrate
sched_limit() {
echo $1 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/down_rate_limit_us
echo $2 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/up_rate_limit_us
echo $3 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/down_rate_limit_us
echo $4 > /sys/devices/system/cpu/cpufreq/policy6/schedutil/up_rate_limit_us
echo $5 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/down_rate_limit_us
echo $6 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/up_rate_limit_us
echo 0 > /proc/sys/kernel/sched_boost
echo 1651200 > /sys/devices/system/cpu/cpufreq/policy0/schedutil/hispeed_freq
echo 1478400 > /sys/devices/system/cpu/cpufreq/policy4/schedutil/hispeed_freq
echo 2188800 > /sys/devices/system/cpu/cpufreq/policy7/schedutil/hispeed_freq
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
sched_config "55 55" "68 68" "300" "400"
sched_limit 5000 0 2000 0 2000 0
echo 0-7 > /dev/cpuset/foreground/cpus
```
