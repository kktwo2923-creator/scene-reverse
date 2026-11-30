# `exynos5` —— CPU 配置原文

对应 SoC：三星 Exynos 5 Octa（5420/5422 等）

目录文件：active-base.sh, active.sh, conservative-base.sh, conservative.sh

## active-base.sh（init 基线，CPU 相关行）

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

## conservative-base.sh（init 基线，CPU 相关行）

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

## active.sh → powersave（省电 powersave）

簇：cpu0 50000~1900000 / cpu4 50000~1040000

```sh
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 0 /sys/devices/system/cpu/cpu6/online
set_value 0 /sys/devices/system/cpu/cpu7/online
set_value 50000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1900000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 50000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 1040000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 546000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 520000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value "80 338000:90 650000:75 1066000:83 1274000:85 1482000:83" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "90 312000:92 520000:95 832000:93 1040000:87 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 1 /sys/devices/system/cpu/cpu6/online
set_value 1 /sys/devices/system/cpu/cpu7/online
```

## active.sh → balance（均衡 balance）

簇：cpu0 100000~1690000 / cpu4 100000~1872000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1690000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 100000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 1872000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 962000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 936000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value "80 338000:90 650000:75 1066000:83 1274000:85 1482000:83" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "84 312000:92 520000:95 832000:93 1040000:75 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```

## active.sh → performance（性能 performance）

簇：cpu0 100000~1900000 / cpu4 100000~2392000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1900000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 100000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 2392000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 1378000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1456000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
echo 90 > /sys/power/little_thermal_temp
set_value "76 338000:90 650000:70 1066000:80 1274000:83 1482000:85" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "80 312000:92 520000:87 832000:88 1040000:75 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```

## active.sh → fast（极速 fast）

簇：cpu0 100000~3000000 / cpu4 1248000~2900000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 3000000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 1248000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 2900000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 1482000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1872000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
echo 90 > /sys/power/little_thermal_temp
set_value "76 338000:90 650000:70 1066000:80 1274000:83 1482000:85" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "79 312000:92 520000:77 832000:78 1040000:75 1456000:85 1872000:88 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```

## conservative.sh → powersave（省电 powersave）

簇：cpu0 50000~1900000 / cpu4 50000~1040000

```sh
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 0 /sys/devices/system/cpu/cpu6/online
set_value 0 /sys/devices/system/cpu/cpu7/online
set_value 50000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1900000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 50000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 1040000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 546000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 520000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value "80 338000:90 650000:75 1066000:83 1274000:85 1482000:83" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "90 312000:92 520000:95 832000:93 1040000:87 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 0 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
set_value 1 /sys/devices/system/cpu/cpu4/online
set_value 1 /sys/devices/system/cpu/cpu5/online
set_value 1 /sys/devices/system/cpu/cpu6/online
set_value 1 /sys/devices/system/cpu/cpu7/online
```

## conservative.sh → balance（均衡 balance）

簇：cpu0 100000~1900000 / cpu4 100000~1456000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1900000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 100000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 1456000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 962000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 936000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
set_value "80 338000:90 650000:75 1066000:83 1274000:85 1482000:83" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "85 312000:92 520000:95 832000:93 1040000:75 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 9000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 10000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 19000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 20000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```

## conservative.sh → performance（性能 performance）

簇：cpu0 100000~1900000 / cpu4 100000~2392000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 1900000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 100000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 2392000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 1378000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1456000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
echo 90 > /sys/power/little_thermal_temp
set_value "76 338000:90 650000:70 1066000:80 1274000:83 1482000:85" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "80 312000:92 520000:87 832000:88 1040000:75 1456000:87 1872000:89 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```

## conservative.sh → fast（极速 fast）

簇：cpu0 100000~3000000 / cpu4 936000~2900000

```sh
set_value 100000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq
set_value 3000000 /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq
set_value 936000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq
set_value 2900000 /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq
set_value 1482000 /sys/devices/system/cpu/cpu0/cpufreq/interactive/hispeed_freq
set_value 1456000 /sys/devices/system/cpu/cpu4/cpufreq/interactive/hispeed_freq
echo 90 > /sys/power/little_thermal_temp
set_value "76 338000:90 650000:70 1066000:80 1274000:83 1482000:85" /sys/devices/system/cpu/cpu0/cpufreq/interactive/target_loads
set_value "79 312000:92 520000:77 832000:78 1040000:75 1456000:85 1872000:88 2080000:90 2392000：92" /sys/devices/system/cpu/cpu4/cpufreq/interactive/target_loads
echo 1 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu0/cpufreq/interactive/timer_rate
echo 1 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/io_is_busy
echo 39000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/min_sample_time
echo 5000 > /sys/devices/system/cpu/cpu4/cpufreq/interactive/timer_rate
```
