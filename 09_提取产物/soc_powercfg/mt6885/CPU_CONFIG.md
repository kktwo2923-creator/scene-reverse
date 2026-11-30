# `mt6885` —— CPU 配置原文

对应 SoC：联发科 MT6885 天玑 1000L（同族见 mt6873/info.txt）

平台备注：mt6889：天玑1000（+） mt6885：天玑1000l mt6875：天玑820 mt6873：天玑800

目录文件：active.sh, conservative.sh, info.txt, powercfg-base.sh

## 函数 → 写入节点映射（决定参数含义）

| 函数 | 参数按序写入 |
|---|---|
| `cpuset` | /dev/cpuset/background/cpus → /dev/cpuset/system-background/cpus → /dev/cpuset/foreground/cpus → /dev/cpuset/top-app/cpus → /dev/cpuset/restricted/cpus |

## powercfg-base.sh（init 基线，CPU 相关行）

```sh
```

## active.sh → powersave（省电 powersave）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1927000

```sh
cpuset 0-1 0-3 0-7 0-7 0-3
```

## active.sh → balance（均衡 balance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 730000~2433000

```sh
cpuset 0-1 0-3 0-7 0-7 0-3
```

## active.sh → performance（性能 performance）

簇：ppm-cluster0 1181000~2000000 / ppm-cluster1 1367000~2600000

```sh
cpuset 0-1 0-3 0-7 0-7 0-3
```

## active.sh → fast（极速 fast）

簇：ppm-cluster0 1791000~2000000 / ppm-cluster1 1927000~2600000

```sh
cpuset 0 0-3 0-7 0-7 0-3
```

## conservative.sh → powersave（省电 powersave）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1622000

```sh
cpuset 0-2 0-3 0-7 0-7 0-3
```

## conservative.sh → balance（均衡 balance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 730000~1927000

```sh
cpuset 0-2 0-3 0-7 0-7 0-3
```

## conservative.sh → performance（性能 performance）

簇：ppm-cluster0 500000~2000000 / ppm-cluster1 730000~2600000

```sh
cpuset 0-1 0-3 0-7 0-7 0-3
```

## conservative.sh → fast（极速 fast）

簇：ppm-cluster0 1791000~2000000 / ppm-cluster1 1622000~2600000

```sh
cpuset 0 0-3 0-7 0-7 0-3
```
