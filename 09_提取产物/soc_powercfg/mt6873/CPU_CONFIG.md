# `mt6873` —— CPU 配置原文

对应 SoC：联发科 MT6873 天玑 800（同族 MT6875=820、MT6885=1000L、MT6889=1000+）

平台备注：mt6889：天玑1000（+） mt6885：天玑1000l mt6875：天玑820 mt6873：天玑800

目录文件：active.sh, conservative.sh, info.txt, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `cpuset` | /dev/cpuset/background/cpus → /dev/cpuset/system-background/cpus → /dev/cpuset/foreground/cpus → /dev/cpuset/top-app/cpus → /dev/cpuset/restricted/cpus |

## powercfg-base.sh（init 基线，CPU 相关行）

```sh
ged enable_cpu_boost 0
ged gx_force_cpu_boost 0
echo 0 > /sys/kernel/debug/eara_thermal/enable
```

## active.sh → powersave（省电 powersave）

簇：ppm-cluster0 500000~1812000 / ppm-cluster1 774000~1933000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 0"
ppm policy_status "3 0"
ppm policy_status "4 1"
ppm policy_status "7 0"
ppm policy_status "9 0"
cpuset 0-1 0-3 0-7 0-7 0-3
cpufreq 1 0
```

## active.sh → balance（均衡 balance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2433000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 0"
ppm policy_status "3 0"
ppm policy_status "4 1"
ppm policy_status "7 0"
ppm policy_status "9 0"
cpuset 0-1 0-3 0-7 0-7 0-3
cpufreq 0 0
```

## active.sh → performance（性能 performance）

簇：ppm-cluster0 1181000~2000000 / ppm-cluster1 1300000~2600000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 1"
ppm policy_status "3 0"
ppm policy_status "4 1"
ppm policy_status "7 0"
ppm policy_status "9 1"
cpuset 0-1 0-3 0-7 0-7 0-3
cpufreq 3 1
```

## active.sh → fast（极速 fast）

簇：ppm-cluster0 1812000~2000000 / ppm-cluster1 1933000~2600000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 1"
ppm policy_status "3 0"
ppm policy_status "4 0"
ppm policy_status "7 0"
ppm policy_status "9 1"
cpuset 0 0-3 0-7 0-7 0-3
cpufreq 3 1
```

## conservative.sh → powersave（省电 powersave）

簇：ppm-cluster0 500000~1812000 / ppm-cluster1 774000~1933000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 0"
ppm policy_status "3 0"
ppm policy_status "4 1"
ppm policy_status "7 0"
ppm policy_status "9 0"
cpuset 0 0-3 0-7 0-7 0-3
cpufreq 1 0
```

## conservative.sh → balance（均衡 balance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2266000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 0"
ppm policy_status "3 0"
ppm policy_status "4 1"
ppm policy_status "7 0"
ppm policy_status "9 0"
cpuset 0-2 0-3 0-7 0-7 0-3
cpufreq 0 0
```

## conservative.sh → performance（性能 performance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 774000~2600000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 1"
ppm policy_status "3 0"
ppm policy_status "4 1" #
ppm policy_status "7 0"
ppm policy_status "9 1"
cpuset 0-1 0-3 0-7 0-7 0-3
cpufreq 3 1
```

## conservative.sh → fast（极速 fast）

簇：ppm-cluster0 1812000~2000000 / ppm-cluster1 1633000~2600000

```sh
ppm enabled 1
ppm policy_status "1 0"
ppm policy_status "2 1"
ppm policy_status "3 0"
ppm policy_status "4 0"
ppm policy_status "7 0"
ppm policy_status "9 1"
cpuset 0 0-3 0-7 0-7 0-3
cpufreq 3 1
```
