# 多机型适配：从 socpk.com 生成 SoC profile（2026-11-16）

## 为什么要改

原来 dore 的 profile 只有 SM8850 / MT6991 两份，而且是「按 policy 名 + 绝对频率」写的：
换一台机器 policy 名一变（policy0/4/6/7 的划分随 SoC 不同）、或簇频率不同，整份基线就不生效。
所以出现「dore 只能适配 SM8850」的印象。

## 改法：按簇角色 + 百分比

profile 新增两种段（两种都认，绝对值和百分比取更严的那个）：

```toml
[soc]
soc = "SM8650"
aliases = ["SM8650", "pineapple"]

[cluster.mid]        # 中间/性能簇
soft_limit_pct = 72  # 上限 = 该簇 hw max × 72%

[cluster.prime]      # 最大簇
floor_pct = 40       # 下限 = 该簇 hw max × 40%
```

- 簇排名按 hardware_max 升序，换机型不用改任何数字；
- 也支持 [cluster.0] / [cluster.1] 这种按排名的写法，以及老的 [policy.policyX] soft_limit = 绝对 kHz；
- 一个 SoC 都没匹配上时回退 profiles/default.toml（同一套百分比），不会再「整份不生效」。

### 72% / 40% 的出处（不是拍脑袋）
- 72%：8E5 限频模块作者实测，M 簇（3.6288GHz）甜点上沿 2611.2MHz → 2611.2/3628.8 = 71.97%；
- 40%：同一模块把 XL 簇（4.3968GHz）下限设成 1747.2MHz → 1747.2/4396.8 = 39.7%，低于这个频段大核能效很差；
- 与酷安帖 73776388 的结论一致（>2.6GHz 是烧钱区间、XL 低频不划算）。

## 数据来源与生成器

socpk.com 的公开接口 `/api/chips`（JSON：品牌 → 芯片 → meta.clusters[].label 里带标称频率、
meta.codenames 带 SM/MT 号）。

```sh
python3 tools/gen_profiles_socpk.py              # 联网取最新
python3 tools/gen_profiles_socpk.py chips.json   # 离线用缓存（可复现）
```

生成器不会覆盖手写 profile（首行不是「# 自动生成」就跳过），所以 SM8850/MT6991 的实测参数安全。

当前覆盖（11 颗 + 通用）：

| 文件 | 机型 | socpk 标称簇 |
|---|---|---|
| SM8850.toml（手写） | 骁龙 8 Elite Gen5 | Oryon L 4.6GHz / Oryon M 3.62GHz |
| SM8750.toml | 骁龙 8 Elite | 4.32 / 3.53 |
| SM8650.toml | 骁龙 8 Gen3 | X4 3.3 / A720 3.15 / A720 2.96 / A520 2.27 |
| SM8550.toml | 骁龙 8 Gen2 | X3 3.2 / A715 2.8 / A710 2.8 / A510 2.0 |
| SM8475.toml | 骁龙 8+ Gen1 | X2 3.2 / A710 2.75 / A510 1.8 |
| SM8845 / SM8635 | 骁龙 8s 系 | 按 socpk 标称 |
| MT6993.toml | 天玑 9500 | C1-Ultra 4.21 / C1-Premium 3.5 / C1-Pro 2.7 |
| MT6991.toml（手写） | 天玑 9400 | X925 3.62 / X4 3.3 / A720 2.4 |
| MT6989.toml | 天玑 9300 | X4 3.25 / X4 2.85 / A720 2.0 |
| MT6985.toml | 天玑 9200 | X3 3.05 / A715 2.85 / A510 1.8 |
| MT6983.toml | 天玑 9000 | 同上系 |
| default.toml | 其它任何 SoC | 通用 72% / 40% |

## 顺手修掉的一个老问题

SM8850.toml 里原本给 XL 簇写了 soft_limit = 2668800（上限），这与 8E5 限频模块的做法相反
（XL 上限不写：4396800 接近硬件上限，写它等于空写还会挤压游戏态满频空间）。已改成 soft_limit = 0，
只保留 [cluster.prime] floor_pct = 40 守下限。

## 真机实测（这台沙箱就是 SM8850）

```
/system/bin/getprop ro.board.platform  -> canoe
/system/bin/getprop ro.soc.model       -> SM8850
policy0: cpu0-5, cpuinfo_max=3628800, gov=walt
policy6: cpu6-7, cpuinfo_max=4608000, gov=walt
```

- 引擎启动时正确命中 profiles/SM8850.toml（日志：已加载 SoC 基线：SM8850，policy 数 2），
  日用封顶算成 policy0=3628MHz(100%)、policy6=4396MHz(95%，该簇可用档位最高 4396800)。
- 但这个沙箱是无特权上下文（u:r:untrusted_app_27）：
  - cat /proc/stat -> Permission denied；
  - scaling_max_freq 是 -r--r--r--，root 也写不进去；
  - 所以实测只验证到「选对 profile / 读对拓扑 / 危险写入被拦住」：
    日志出现「下限目标 2540160 高于当前上限 1555200（policy0），跳过写 scaling_min_freq」——
    正是 min > max 的保护生效。
- 真正的写入验证必须走 KSU 安装模块（模块跑在 powerd 自己的上下文里）。

## 验证

```sh
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
# OK powerd-core；PASS 17/17（新增 test_profiles）；0 warning
POWERD_BIN=out/powerd-core sh tests/test_fas_e2e.sh   # OK
POWERD_BIN=out/powerd-core sh tests/test_dyn_e2e.sh   # OK
```

## 甜点档也可以自适配（PROFILE_SELF_CALIBRATE）

profile 的 72%/40% 是实测锚点，但不是每个 SoC、每种散热条件都合适。打开开关后引擎会自己学：

| 观察 | 动作 |
|---|---|
| 窗口内 >=60% 时间贴着上限跑 + 有热事件 | 上限降一档（默认 2%），最低 50% |
| 窗口内 >=60% 时间贴着上限跑 + 无热事件 | 上限升一档，最高 90% |
| 大部分时间在上限以下（没被我们约束住） | 不动 |

{{F}}ini
PROFILE_SELF_CALIBRATE=0      # 默认关
PROFILE_CAL_INTERVAL_SEC=300  # 窗口长度
PROFILE_CAL_STEP=2            # 每档 %
PROFILE_CAL_MIN_PCT=50 / PROFILE_CAL_MAX_PCT=90
PROFILE_CAL_HOT_C=75          # 超过这个 CPU 温度算"热事件"
PROFILE_CAL_PINNED_RATIO=60   # 贴上限多久算"被约束住"
{{F}}

学到的值写在 run/band_learned.conf，重启沿用；每变一档打一行
"自适应甜点：72% -> 74%（窗口内贴上限 100%，无热事件）"。
判定只看两个信号：贴着上限的时间占比 + 有没有热事件（不参与掉帧/负载判断）。

注意：这不是功耗基准测试，只依据可观测信号（负载 / 频率 / 温度）做慢速反馈，
每窗口最多动 2%，所以不会来回跳。
