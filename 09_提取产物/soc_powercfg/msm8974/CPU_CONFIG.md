# `msm8974` —— CPU 配置原文

对应 SoC：高通 MSM8974 骁龙 800 / 801

目录文件：active-base.sh, active.sh, conservative-base.sh, conservative.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `set_freq` | /sys/devices/system/cpu/cpu0/cpufreq/scaling_governor → /sys/devices/system/cpu/cpu0/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu0/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu1/cpufreq/scaling_governor → /sys/devices/system/cpu/cpu1/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu1/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu2/cpufreq/scaling_governor → /sys/devices/system/cpu/cpu2/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu2/cpufreq/scaling_max_freq → /sys/devices/system/cpu/cpu3/cpufreq/scaling_governor → /sys/devices/system/cpu/cpu3/cpufreq/scaling_min_freq → /sys/devices/system/cpu/cpu3/cpufreq/scaling_max_freq |

## active-base.sh（init 基线，CPU 相关行）

```sh
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
stop thermal-engine
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo N > /sys/module/msm_thermal/parameters/enabled
```

## conservative-base.sh（init 基线，CPU 相关行）

```sh
echo 1 > /sys/devices/system/cpu/cpu0/online
echo 1 > /sys/devices/system/cpu/cpu1/online
echo 1 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu3/online
stop thermal-engine
echo 0 > /sys/module/msm_thermal/core_control/enabled
echo 0 > /sys/module/msm_thermal/vdd_restriction/enabled
echo N > /sys/module/msm_thermal/parameters/enabled
```

## active.sh → powersave（省电 powersave）

簇：cpu0 300000~1958400

（该模式无 CPU 相关行）

## active.sh → balance（均衡 balance）

簇：cpu0 300000~2457600

（该模式无 CPU 相关行）

## active.sh → performance（性能 performance）

簇：cpu0 960000~2457600

（该模式无 CPU 相关行）

## active.sh → fast（极速 fast）

簇：cpu0 1574400~2457600

（该模式无 CPU 相关行）

## conservative.sh → powersave（省电 powersave）

簇：cpu0 300000~1958400

（该模式无 CPU 相关行）

## conservative.sh → balance（均衡 balance）

簇：cpu0 300000~2265600

（该模式无 CPU 相关行）

## conservative.sh → performance（性能 performance）

簇：cpu0 300000~2457600

（该模式无 CPU 相关行）

## conservative.sh → fast（极速 fast）

簇：cpu0 960000~2457600

（该模式无 CPU 相关行）
