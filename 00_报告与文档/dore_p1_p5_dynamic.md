# dore P1 + P5 落地记录（限频矩阵 / 动态调频）

日期：2026-11-16　状态：**已实现并验证**（14 个单测 + 2 个 e2e 全过，0 warning）。

- **P1**：限频从"场景 -> 一个百分比"升级为"作用域 + 按簇分档 + 负载动态收紧 + 统计方式可选"
  （对齐 Scene 9.x 的 `features/limiter.conf`）。
- **P5**（本轮新增）：日用/自适配限频不再只写 `scaling_max_freq`，而是像 Scene 一样 **min/max 联动 +
  速率限制**：换档不整档跳变，下限跟着目标频率走，退出时还原。

---

## 1. P1：限频矩阵（`src/scene_limiter.cpp`）

### 1.1 作用域

Scene 的 `features/limiter.conf` 有 `limiters_in_apps` / `limiters_in_games` 两个开关，决定限频器在哪些态生效。
dore 里游戏态由 FAS 接管，所以默认只在应用态生效：

```ini
SCENE_LIMIT_IN_APPS=1
SCENE_LIMIT_IN_GAMES=0
```

不在作用域内时 `scene.caps()` 一律返回 100%（= 不限制），而不是"跳过"——
这样 planner 那边不会被上一轮的旧 cap 残留压住。

### 1.2 按簇分档

```ini
SCENE_PRIME_PCT=0     # 大核天花板（0 = 不额外限制）
SCENE_MID_PCT=0
SCENE_LITTLE_PCT=0
```

生效值是 **min(场景百分比, 簇档位)**：场景决定"现在要多狠"，簇档位决定"这个簇最多给到多少"，
两个方向都能单独调，先后顺序无关。prime / little 由硬件最高/最低频自动识别。

### 1.3 负载动态收紧

Scene 的 limiter 是负载驱动的，不是一个写死的百分比。dore 现在也是：

```ini
SCENE_DYN=1
SCENE_DYN_HIGH=85       # 负载 >= 85% -> 收 STEP%
SCENE_DYN_LOW=45        # 负载 <= 45% -> 放 STEP%
SCENE_DYN_STEP=5
SCENE_DYN_FLOOR_PCT=25  # 收紧下限
SCENE_DYN_INTERVAL_MS=1000
```

每轮 `scene.update_load(sampler, now)` 拉一次每簇负载，高负载继续压、负载回落再放回去，
永不越过场景/簇上限；`dyn_floor_pct` 只在"真的收紧过"时兜底（否则会污染
`big_offset` / `top_shave` 的结果）。

### 1.4 统计方式

```ini
SCENE_STAT_METHOD=1        # 1=/proc/stat（默认） 2=/proc/schedstat 3=perf
POWERD_SCHEDSTAT=/proc/schedstat
```

新增 `SchedStatCpuSampler`（`include/sampler.hpp`）：读 `/proc/schedstat` 每行第 7 个字段
`rq_cpu_time`（ns），按 `Δrq_cpu_time / (Δ墙上时间 × 核数)` 算负载。与 `/proc/stat` 的区别是
它统计"任务真的在跑"的时间，不含 idle/steal。3 走已有的 `PerfCpuSampler`（失败自动回落 stat）。

---

## 2. P5：AUX 动态调频（`src/aux_controller.cpp`）

### 2.1 为什么

旧 AUX 只写 `scaling_max_freq`：上限被限死了，下限还是厂商值 —— 频率区间不收敛，
而且换档是"整个频点档位"跳变（200~400MHz），负载一抖就来回抽。Scene/FAS 的做法是
**关键簇 min=max、其它簇 min 跟着目标走**，且变化受速率限制。

### 2.2 实现

```cpp
// aux_controller.cpp: AuxController::apply_slew()
const long goal = freqs[current_index];          // 档位决策给的目标
dt = clamp(now - last_slew_ms, 1, 5000);         // 挂起回来不一步跳满
applied += clamp(goal - applied, -ramp_down_mhz*dt, +ramp_up_mhz*dt);   // MHz/s == kHz/ms
applied = snap_near(freqs, applied);             // 最近邻吸附（目标是"跑到这个频率"）
target_max = applied;
target_min = dyn_min ? clamp(applied * ratio / 100, hw_min, applied) : 0;
```

`ratio` 按簇取：`AUX_MIN_RATIO_PRIME`（默认 50）/ MID（60）/ LITTLE（70）——
大核下限松一点省电，小核下限贴住上限保响应。

写入顺序（`main.cpp`）：**先写下限再写上限**。反过来的话，上一轮抬起来的 min 会让本轮的
max 写入被内核拒绝（min > max），白丢一轮。

### 2.3 配置

```ini
AUX_DYN_MIN=1            # 写 scaling_min_freq（0 = 老行为，只写 max）
AUX_MIN_RATIO=60
AUX_MIN_RATIO_PRIME=50
AUX_MIN_RATIO_MID=60
AUX_MIN_RATIO_LITTLE=70
AUX_RAMP_UP_MHZ=600      # 每秒最多升多少 MHz
AUX_RAMP_DOWN_MHZ=300    # 每秒最多降多少 MHz
```

### 2.4 还原

- 进游戏：AUX 的 min 全部还原成硬件最低（游戏态由 FAS 的关键簇 min=max 接管），
  `main.cpp` 里 `restore_aux_min()`。
- 退出：同一套还原，然后才恢复 `scaling_max_freq` 快照。
- FAS 的 min 锁定另有 `run/fas_min.saved` 兜崩溃（见 `dore_fas_patch.md` 8.3）。

---

## 3. 验证

```sh
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
# OK powerd-core；PASS 14/14 单测（新增 test_dyn_freq）；build.log 0 warning

POWERD_BIN=out/powerd-core sh tests/test_fas_e2e.sh   # fas_e2e: OK
POWERD_BIN=out/powerd-core sh tests/test_dyn_e2e.sh   # aux_min_e2e: OK
```

`tests/test_dyn_e2e.sh` 实测（2.0GHz 上限、AUX_MIN_RATIO_PRIME=50）：

```
AUX 动态下限 policy0 = 1000000kHz（min/max 联动，上限 2000000kHz）
运行中：policy0 max=2000000 min=1000000
退出后：policy0 max=2000000 min=600000
```

单测覆盖：
- `test_dyn_freq`：簇档位 min(场景,簇)、作用域切换、负载收紧/放松/下限、
  schedstat 解析与口径、AUX 速率限制（升降两个方向）、按簇 min 比例、reset 清状态。
- 原有 `test_scene` / `test_switches` / `test_aux` 全部保持通过（老配置行为不变）。

---

## 4. 与 Scene 的剩余差距

| 项 | Scene | dore 现状 |
|---|---|---|
| 限频作用域 | apps / games 两个开关 | ✅ 已对齐 |
| 按簇分档 | 每簇独立上限 | ✅ 已对齐（min(场景, 簇)） |
| 负载统计 | stat / schedstat / perf | ✅ 已对齐 |
| 动态调 min | 关键簇 min=max | ✅ 应用态 min 跟目标（比例可调）；游戏态关键簇 min=max |
| 按应用单独配置 | @@limiters_in_apps@@ + 每应用名单 | ❌ 只有场景名单（P2/P4 之后再考虑） |
| 温控联动降频 | @@thermal_limit_refresh_rate@@ | ❌ P3 |
