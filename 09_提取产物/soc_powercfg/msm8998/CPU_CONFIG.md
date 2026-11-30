# `msm8998` —— CPU 配置原文

对应 SoC：高通 MSM8998 骁龙 835

目录文件：active.sh, conservative.sh, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq |

## powercfg-base.sh（init 基线，CPU 相关行）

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
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/use_migration_notif
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/above_hispeed_delay
echo 86 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1248000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "83 1804800:95" > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 79000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/devices/system/cpu/cpu4/online
echo "interactive" > /sys/devices/system/cpu/cpu4/cpufreq/scaling_governor
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/use_sched_load
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/use_migration_notif
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/above_hispeed_delay
echo 90 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/go_hispeed_load
echo 20000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
echo 1574400 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo "83 1939200:90 2016000:95" > /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 79000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/max_freq_hysteresis
echo 300000 > /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/ignore_hispeed_on_notif
echo 1 > /sys/module/msm_thermal/core_control/enabled
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:0 1:0 2:0 3:0 4:2208000 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo 400 > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo "0:1324800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo "0:1324800 1:0 2:0 3:0 4:2208000 5:2208000 6:0 7:0" > /sys/module/cpu_boost/parameters/powerkey_input_boost_freq
echo "500" > /sys/module/cpu_boost/parameters/powerkey_input_boost_ms
echo 'Y' > /sys/module/cpu_boost/parameters/sched_boost_on_powerkey_input
stop perfd
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo N > /sys/module/msm_thermal/parameters/enabled
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
echo 0-1 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 4-7 > /dev/cpuset/foreground/boost/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
echo 0-7 > /dev/cpuset/top-app/cpus
echo 0 > /proc/sys/kernel/sched_boost
```

## active.sh → powersave（省电 powersave）

簇：cpu0 5000~1401600 / cpu4 5000~1497600

```sh
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 15 > /proc/sys/kernel/sched_init_task_load
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-3 > /dev/cpuset/foreground/cpus
set_value "85 300000:85 595200:67 825600:75 1248000:78" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 518400 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 10000 0
set_value "99" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 576000 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 0 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 10000 0
```

## active.sh → balance（均衡 balance）

簇：cpu0 5000~1670400 / cpu4 5000~1804800

```sh
echo "0:1248000 1:1248000 2:1248000 3:1248000 4:0 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 25 > /proc/sys/kernel/sched_init_task_load
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-5 > /dev/cpuset/foreground/cpus
set_value "84 300000:85 595200:67 825600:75 1248000:78" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 960000 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 5000 0
set_value "83 300000:89 1056000:89 1344000:92" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1056000 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 0 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 5000 0
```

## active.sh → performance（性能 performance）

簇：cpu0 5000~1900800 / cpu4 5000~2457600

```sh
echo "0:1248000 1:1248000 2:1248000 3:1248000 4:0 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 30 > /proc/sys/kernel/sched_init_task_load
echo 0-1 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
set_value "73 960000:72 1478400:78 1804800:87" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 1478400 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 1000 1
set_value "78 1497600:80 2016000:87" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1267200 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 1000 1
```

## active.sh → fast（极速 fast）

簇：cpu0 300000~2500000 / cpu4 1056000~2750000

```sh
lock_value 0 /sys/devices/system/cpu/cpu0/cpufreq/interactive/boost
lock_value 0 /sys/devices/system/cpu/cpu4/cpufreq/interactive/boost
echo "0:0 1:0 2:0 3:0 4:1804800 5:1804800 6:1804800 7:1804800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 50 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1 > /proc/sys/kernel/sched_boost
echo 30 > /proc/sys/kernel/sched_init_task_load
echo 0 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
set_value "72 960000:72 1478400:78 1804800:87" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 1036800 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 1000 1
set_value "73 1497600:78 2016000:87" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1497600 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 1000 1
```

## conservative.sh → powersave（省电 powersave）

簇：cpu0 5000~1401600 / cpu4 5000~1344000

```sh
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 15 > /proc/sys/kernel/sched_init_task_load
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-3 > /dev/cpuset/foreground/cpus
set_value "85 300000:85 595200:67 825600:75 1248000:78" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 518400 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 10000 0
set_value "99" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 576000 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 0 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 10000 0
```

## conservative.sh → balance（均衡 balance）

簇：cpu0 5000~1401600 / cpu4 5000~1497600

```sh
echo "0:1248000 1:1248000 2:1248000 3:1248000 4:0 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 20 > /proc/sys/kernel/sched_init_task_load
echo 0-2 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-5 > /dev/cpuset/foreground/cpus
set_value "84 300000:85 595200:67 825600:75 1248000:78" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 960000 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 5000 0
set_value "83 300000:89 1056000:89 1344000:92" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1056000 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 0 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 5000 0
```

## conservative.sh → performance（性能 performance）

簇：cpu0 300000~1900800 / cpu4 300000~2035200

```sh
echo "0:1248000 1:1248000 2:1248000 3:1248000 4:0 5:0 6:0 7:0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 40 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 25 > /proc/sys/kernel/sched_init_task_load
echo 0-1 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
set_value "73 960000:72 1478400:78 1804800:87" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 1478400 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 1000 1
set_value "78 1497600:80 2016000:87" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1267200 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 1000 1
```

## conservative.sh → fast（极速 fast）

簇：cpu0 300000~2500000 / cpu4 300000~2750000

```sh
lock_value 0 /sys/devices/system/cpu/cpu0/cpufreq/interactive/boost
lock_value 0 /sys/devices/system/cpu/cpu4/cpufreq/interactive/boost
echo "0:0 1:0 2:0 3:0 4:1804800 5:1804800 6:1804800 7:1804800" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 50 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1 > /proc/sys/kernel/sched_boost
echo 30 > /proc/sys/kernel/sched_init_task_load
echo 0 > /dev/cpuset/background/cpus
echo 0-3 > /dev/cpuset/system-background/cpus
echo 0-7 > /dev/cpuset/foreground/cpus
set_value "72 960000:72 1478400:78 1804800:87" /sys/devices/system/cpu/cpu0/cpufreq/$governor0/target_loads
set_value 1036800 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu0/cpufreq/$governor0/io_is_busy
schedutil_cfg 0 1000 1000 1
set_value "73 1497600:78 2016000:87" /sys/devices/system/cpu/cpu4/cpufreq/$governor4/target_loads
set_value 1497600 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/hispeed_freq
set_value 1 /sys/devices/system/cpu/cpu4/cpufreq/$governor4/io_is_busy
schedutil_cfg 4 1000 1000 1
```
