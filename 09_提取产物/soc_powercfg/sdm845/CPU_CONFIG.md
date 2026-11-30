# `sdm845` —— CPU 配置原文

对应 SoC：高通 SDM845 骁龙 845

目录文件：active.sh, conservative.sh, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_cpu_freq` | /sys/module/msm_performance/parameters/cpu_max_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu4/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu4/cpufreq/scaling_max_freq |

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
echo 0 > /proc/sys/kernel/sched_boost
echo 1 > /proc/sys/kernel/sched_prefer_sync_wakee_to_waker
```

## active.sh → powersave（省电 powersave）

簇：cpu0 5000~1516800 / cpu4 5000~1612800

```sh
echo 518400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 652800 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-3 > /dev/cpuset/foreground/cpus
```

## active.sh → balance（均衡 balance）

簇：cpu0 5000~1766400 / cpu4 5000~1996800

```sh
echo 960000 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1056000 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-5 > /dev/cpuset/foreground/cpus
```

## active.sh → performance（性能 performance）

簇：cpu0 5000~1766400 / cpu4 5000~2649600

```sh
echo 1478400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1267200 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-7 > /dev/cpuset/foreground/cpus
```

## active.sh → fast（极速 fast）

簇：cpu0 5000~2500000 / cpu4 1267200~3500000

```sh
echo "0:$c0 1:$c0 2:$c0 3:$c0 4:$c1 5:$c1 6:$c1 7:$c1" > /sys/module/cpu_boost/parameters/input_boost_freq
echo $ms > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1036800 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1420800 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 1 > /proc/sys/kernel/sched_boost
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → powersave（省电 powersave）

簇：cpu0 5000~1420800 / cpu4 5000~1459200

```sh
echo 518400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 652800 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-3 > /dev/cpuset/foreground/cpus
```

## conservative.sh → balance（均衡 balance）

簇：cpu0 5000~1516800 / cpu4 5000~1612800

```sh
echo 960000 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1056000 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-5 > /dev/cpuset/foreground/cpus
```

## conservative.sh → performance（性能 performance）

簇：cpu0 5000~1766400 / cpu4 5000~2323200

```sh
echo 1478400 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1267200 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 0 > /proc/sys/kernel/sched_boost
echo 0-7 > /dev/cpuset/foreground/cpus
```

## conservative.sh → fast（极速 fast）

簇：cpu0 5000~2500000 / cpu4 1267200~3500000

```sh
echo "0:$c0 1:$c0 2:$c0 3:$c0 4:$c1 5:$c1 6:$c1 7:$c1" > /sys/module/cpu_boost/parameters/input_boost_freq
echo $ms > /sys/module/cpu_boost/parameters/input_boost_ms
echo 1036800 > /sys/devices/system/cpu/cpu0/cpufreq/schedutil/hispeed_freq
echo 1420800 > /sys/devices/system/cpu/cpu4/cpufreq/schedutil/hispeed_freq
echo 1 > /proc/sys/kernel/sched_boost
echo 0-7 > /dev/cpuset/foreground/cpus
```
