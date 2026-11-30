# `msm8996` —— CPU 配置原文

对应 SoC：高通 MSM8996 骁龙 820 / 821

目录文件：active-base.sh, active.sh, conservative-base.sh, conservative.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu2/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu2/cpufreq/scaling_max_freq |

## active-base.sh（init 基线，CPU 相关行）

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
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_migration_fixup
echo 45 > /proc/sys/kernel/sched_downmigrate
echo 65 > /proc/sys/kernel/sched_upmigrate
echo 400000 > /proc/sys/kernel/sched_freq_inc_notify
echo 400000 > /proc/sys/kernel/sched_freq_dec_notify
echo 3 > /proc/sys/kernel/sched_spill_nr_run
echo 100 > /proc/sys/kernel/sched_init_task_load
echo "cpufreq" > /sys/class/devfreq/soc:qcom,mincpubw/governor
echo N > /sys/module/lpm_levels/system/pwr/cpu0/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/pwr/cpu1/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/perf/cpu2/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/perf/cpu3/fpc-def/idle_enabled
rm /data/system/perfd/default_values
start perfd
insmod /system/lib/modules/core_ctl.ko
echo 2 > /sys/devices/system/cpu/cpu2/core_ctl/max_cpus
echo 0 > /sys/devices/system/cpu/cpu2/core_ctl/min_cpus
echo 25 30 > /sys/devices/system/cpu/cpu2/core_ctl/busy_up_thres
echo 12 15 > /sys/devices/system/cpu/cpu2/core_ctl/busy_down_thres
echo 2000 > /sys/devices/system/cpu/cpu2/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu2/core_ctl/is_big_cluster
echo 2 > /sys/devices/system/cpu/cpu2/core_ctl/task_thres
echo "0-3" > /dev/cpuset/foreground/cpus
echo "2-3" > /dev/cpuset/foreground/boost/cpus
echo "0-1" > /dev/cpuset/background/cpus
echo "0-2" > /dev/cpuset/system-background/cpus
echo 0-3 > /dev/cpuset/top-app/cpus
echo 0 > /sys/module/msm_thermal/core_control/cpus_offlined
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo 0 > /proc/sys/kernel/sched_boost
stop thermal-engine
```

## conservative-base.sh（init 基线，CPU 相关行）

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
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_migration_fixup
echo 45 > /proc/sys/kernel/sched_downmigrate
echo 65 > /proc/sys/kernel/sched_upmigrate
echo 400000 > /proc/sys/kernel/sched_freq_inc_notify
echo 400000 > /proc/sys/kernel/sched_freq_dec_notify
echo 3 > /proc/sys/kernel/sched_spill_nr_run
echo 100 > /proc/sys/kernel/sched_init_task_load
echo "cpufreq" > /sys/class/devfreq/soc:qcom,mincpubw/governor
echo N > /sys/module/lpm_levels/system/pwr/cpu0/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/pwr/cpu1/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/perf/cpu2/fpc-def/idle_enabled
echo N > /sys/module/lpm_levels/system/perf/cpu3/fpc-def/idle_enabled
rm /data/system/perfd/default_values
start perfd
insmod /system/lib/modules/core_ctl.ko
echo 2 > /sys/devices/system/cpu/cpu2/core_ctl/max_cpus
echo 0 > /sys/devices/system/cpu/cpu2/core_ctl/min_cpus
echo 25 35 > /sys/devices/system/cpu/cpu2/core_ctl/busy_up_thres
echo 15 20 > /sys/devices/system/cpu/cpu2/core_ctl/busy_down_thres
echo 1000 > /sys/devices/system/cpu/cpu2/core_ctl/offline_delay_ms
echo 1 > /sys/devices/system/cpu/cpu2/core_ctl/is_big_cluster
echo 2 > /sys/devices/system/cpu/cpu2/core_ctl/task_thres
echo "0-3" > /dev/cpuset/foreground/cpus
echo "2-3" > /dev/cpuset/foreground/boost/cpus
echo "0" > /dev/cpuset/background/cpus
echo "0-1" > /dev/cpuset/system-background/cpus
echo 0-3 > /dev/cpuset/top-app/cpus
echo 0 > /sys/module/msm_thermal/core_control/cpus_offlined
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
echo "0" > /sys/module/cpu_boost/parameters/input_boost_freq
echo 0 > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

## active.sh → powersave（省电 powersave）

簇：cpu0 300000~850000 / cpu2 300000~960000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 480000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 99 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 480000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```

## active.sh → balance（均衡 balance）

簇：cpu0 300000~1824000 / cpu2 300000~1824000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 88 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 94000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "87 1500000:90 1800000:87" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 96000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```

## active.sh → performance（性能 performance）

簇：cpu0 300000~2500000 / cpu2 300000~2500000

```sh
echo 1 > /proc/sys/kernel/sched_boost
echo 86 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 1150000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "80 1500000:87 1800000:95" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 1248000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 12000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
```

## active.sh → fast（极速 fast）

簇：cpu0 300000~2500000 / cpu2 300000~2500000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 86 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 1150000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 8000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "80 1500000:87 1800000:95" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 1248000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 8000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```

## conservative.sh → powersave（省电 powersave）

簇：cpu0 300000~850000 / cpu2 300000~960000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 90 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 480000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 99 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 480000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```

## conservative.sh → balance（均衡 balance）

簇：cpu0 300000~1248000 / cpu2 300000~1555000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 88 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 600000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "87 1500000:90 1800000:87" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 700000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```

## conservative.sh → performance（性能 performance）

簇：cpu0 300000~1824000 / cpu2 300000~1824000

```sh
echo 1 > /proc/sys/kernel/sched_boost
echo 86 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 1150000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 19000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "80 1500000:87 1800000:95" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 1248000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 12000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo 0 > /proc/sys/kernel/sched_boost
stop thermal-engine
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
```

## conservative.sh → fast（极速 fast）

簇：cpu0 300000~2500000 / cpu2 300000~2500000

```sh
echo 0 > /proc/sys/kernel/sched_boost
echo 86 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value 1150000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 8000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo "80 1500000:87 1800000:95" > /sys/devices/system/cpu/cpu2/cpufreq/interactive/target_loads
set_value 1248000 /sys/devices/system/cpu/cpu2/cpufreq/interactive/hispeed_freq
echo 79000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/max_freq_hysteresis
echo 23000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/min_sample_time
echo 8000 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu2/cpufreq/interactive/io_is_busy
```
