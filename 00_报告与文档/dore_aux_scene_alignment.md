# AUX 对齐 Scene + 8E5 模块/酷安帖参考（2026-11-16）

## 0. 参考来源

| 来源 | 内容 |
|---|---|
| 酷安帖子 73776388《［全网首发］8E5的主人 8E5优化正式步入黄金时代！》(wgroupingdoge, 2026-09-16) | 8 Elite Gen5 的 2+6 能效理论与两个模块的设计意图 |
| 8E5能效接力_KSU_v3.1.7.zip（旧版 v3.0.5） | 接力控制器：XL 簇（cpu6-7）热插拔，五个接力分支、离线驻留保护、上线先压 60% 再爬升 |
| 强²联合8E5能效接力限频_KSU_v1.2.5.zip（旧版 v1.0.5） | 甜点频段限频器：M 上限 2611200、M 下限只抬不压/只写一次、XL 下限 1747200、XL 上限不写、GPU 只压不抬 |

## 1. 帖子讲清的原理（决定参数怎么取）

- 8 Elite Gen5 = 2 prime（cpu6-7，hw 4396800）+ 6 性能核（cpu0-5，hw 3628800）。
- M 簇 > 2611.2MHz 是烧钱区间：动态功耗 ~ C·V²·f，跨电压档时 V 一涨是平方级。
- XL 簇低频段能效很差（漏电 + L2/一致性开销）：只有两种划算状态 —— 1.7GHz 以上干活，或者关停。
- 分工：接力模块管"XL 什么时候上班"，限频模块管"每簇跑在哪个频段"。

## 2. 逐条对照：参考做法 -> dore 落地

| # | 参考做法 | dore 落地 | 说明 |
|---|---|---|---|
| 1 | 每簇一个甜点频段（M 上限 2611200 / XL 下限 1747200） | profile 新增 floor（下限 kHz）+ 已有 soft_limit（上限） | SM8850.toml 已把两个值写成注释参考 |
| 2 | 上限向下取整到可用频点 | 已有（SceneLimiter::snap / compute_daily_caps） | — |
| 3 | 下限向上取整、只抬不压 | 新增 SysfsExecutor::write_min_if_higher + AUX_MIN_FLOOR_ONLY=1 | 当前 min 已 >= 目标就零写入 |
| 4 | 厂商抬 min 是瞬时 boost，压回是空写且掐断 boost | 同上（只抬不压），每轮幂等 | — |
| 5 | powersave/userspace 下绝不写 min（min 就是实际频率） | 新增 AUX_GOV_GUARD=1：写 min / 还原 min 都跳过 | v1.2.0 卡顿事故成因，dore 直接不踩 |
| 6 | GPU 上限只压不抬，尊重厂商热降频 | 新增 GPU_CEIL_ONLY=1：常态只在当前值高于目标时下压；游戏态不再每轮写硬件上限 | 参考实测"厂商压低 7 次、抬回 5 次"，抬回等于抵消热保护 |
| 7 | 不碰解锁型旋钮（force_clk_level / power_scale） | dore 本来就没有这些写入 | — |
| 8 | 不给频率节点设只读（会挡住厂商服务） | dore 写节点只做"临时 chmod 0644 -> 写完还原" | 与参考教训一致 |
| 9 | 写入取自真实 scaling_available_frequencies | dore 全部以 policy 的 freqs 表为准，吸附后写 | — |
| 10 | 负载 -> 上限连续映射（Scene limiter 语义） | AUX 新增 scene 模式：AUX_LOAD_LOW/MID/HIGH + AUX_PCT_LOW/MID/HIGH 分段线性，不再离散跳档 | 这是"对齐 Scene 的 AUX"的主体 |
| 11 | 上限不得越过用户配置 | AUX 目标 = min(封顶, hw)；FAS 的 cap_index 也由 CPU_PCT_* 算 | 见 test_fas_law 第 17 组 |
| 12 | XL 上线先压 60% 再爬升 | 未采用（那是接力模块的护栏，dore 不做热插拔） | — |
| 13 | XL 热插拔 / 离线驻留 / 五分支接力 | 不采用 | dore 是限频器不是接力器；帖子也明确"不要同时刷两个写 scaling_max_freq 的模块" |
| 14 | 事件墙钟 + 遥测虚拟时间 T+、512KiB 轮转 | 部分采用：dore 有日志体积裁剪（1MB->256KB），没有虚拟时间戳 | 后续可选 |

## 3. AUX 新模型（对齐 Scene）

```
load <= AUX_LOAD_LOW            -> 目标 = 封顶 × AUX_PCT_LOW%
LOAD_LOW < load < LOAD_MID      -> 线性插值 PCT_LOW..PCT_MID
LOAD_MID <= load <= LOAD_HIGH   -> 线性插值 PCT_MID..PCT_HIGH
load >= AUX_LOAD_HIGH           -> 目标 = 封顶 × AUX_PCT_HIGH%（默认 100 = 贴封顶）
封顶 = min(CPU_PCT_* 换算, 硬件上限)；目标吸附到可用频点后 clamp 到 [cap_index, floor_index]
目标再经 AUX_RAMP_UP/DOWN_MHZ 速率限制才写 scaling_max_freq
min = max(目标 × AUX_MIN_RATIO_*%, profile.floor)，且只抬不压、governor 不安全时不写
```

`AUX_MODE=step` 可以退回旧的阈值步进（老行为，测试仍覆盖）。

## 4. 新增/变更的键

```ini
AUX_MODE=scene            # scene（默认）| step
AUX_LOAD_LOW=35 / AUX_LOAD_MID=60 / AUX_LOAD_HIGH=85
AUX_PCT_LOW=45 / AUX_PCT_MID=70 / AUX_PCT_HIGH=100
AUX_MIN_FLOOR_ONLY=1      # min 只抬不压
AUX_GOV_GUARD=1           # powersave/userspace 下不写 min
GPU_CEIL_ONLY=1           # GPU 上限只压不抬
# profile（profiles/<SoC>.toml）
[policy.policy6]
floor = 1747200           # 下限（只抬不压、向上取整）；0/缺省 = 不限制
```

## 5. 验证

```sh
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
# OK powerd-core；PASS 16/16；0 warning
POWERD_BIN=out/powerd-core sh tests/test_fas_e2e.sh   # fas_e2e: OK
POWERD_BIN=out/powerd-core sh tests/test_dyn_e2e.sh   # aux_min_e2e: OK
```

test_dyn_freq 覆盖：负载->封顶映射（高负载贴顶、低负载落 45%）、目标不越 CPU_PCT_*、
write_min_if_higher 只抬不压、profile floor 解析（1747200 / 0）。
