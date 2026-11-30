# dore FAS 改造草案（对齐 Scene N1 控制律）

目标：把 `SceneLikeController` 从"fps 差线性步进"改成 Scene/FAS 的"帧时间闭环 + util 门限 + 渐进温控"。
只改 `include/scene_like_controller.hpp`、`src/scene_like_controller.cpp`，不动 planner 接口。

---

## 1. 头文件增量

```cpp
struct SceneLikeParams {
  // ... 现有字段保留 ...
  double kp = 0.0003;             // FAS_KP，控制量斜率（kHz / ms）
  double util_low = 0.10;         // FAS_UTIL_LOW
  double util_mid = 0.55;         // FAS_UTIL_MID
  double util_high = 0.65;        // FAS_UTIL_HIGH
  double temp_step = 0.1;         // FAS_TEMP_STEP（每秒目标帧率偏移）
  double offset_min = -3.0;       // 目标帧率偏移下限
  int frame_buf_ms = 1000;        // FAS_JANK_MS：超时无帧视为 jank
  double idle_fps = 0.0;          // FAS_IDLE_FPS（0=关闭）
};

struct SceneLikeState {
  // ... 现有字段 ...
  double target_offset = 0.0;     // 温控/util 累积偏移 ∈ [-3, 0]
  long last_frame_ms = 0;         // 最近一帧时间戳
  bool jank = false;              // 本轮是否掉帧超时
  double util = -1.0;             // 进程最重线程利用率（-1=未知）
};
```

## 2. 参数解析（`build_fas_params` 内追加）

```cpp
p.kp          = cfg.get_double("FAS_KP", 0.0003);
p.util_low    = cfg.get_double("FAS_UTIL_LOW", 0.10);
p.util_mid    = cfg.get_double("FAS_UTIL_MID", 0.55);
p.util_high   = cfg.get_double("FAS_UTIL_HIGH", 0.65);
p.temp_step   = cfg.get_double("FAS_TEMP_STEP", 0.1);
p.idle_fps    = cfg.get_double("FAS_IDLE_FPS", 0.0);
p.frame_buf_ms= static_cast<int>(cfg.get_long("FAS_JANK_MS", 1000));
```

## 3. 控制律

```cpp
namespace {

// 目标帧率偏移：温控优先，util 反馈每秒最多 ±0.1，clamp [-3, 0]
double update_offset(double cur, double util, double temp_c, int temp_thresh,
                     double step, double lo, int dt_ms) {
  const double s = step * (dt_ms / 1000.0);
  if (temp_thresh > 0 && temp_c >= temp_thresh) cur -= s;
  else                                          cur += s;
  if (util >= 0.0) {
    if (util <= 0.10)      cur = 0.0;
    else if (util <= 0.55) cur -= s;
    else if (util >= 0.65) cur += s;
  }
  return std::clamp(cur, lo, 0.0);
}

// 帧时间误差 → kHz 控制量（Scene: (归一化帧时间 - 1s) * kp）
long frame_error_khz(double frame_ms, double target_fps, double margin,
                     double offset, double kp) {
  const double adj = std::clamp(target_fps + offset, 0.0, target_fps) - margin;
  if (adj <= 0.0) return 0;
  const double budget_ms = 1000.0 / adj;
  return static_cast<long>((frame_ms - budget_ms) * kp * 1000.0);
}

}  // namespace
```

## 4. `tick()` 的 FAS 分支替换

把现有"err > margin 就 step"整段换为：

```cpp
const int dt = static_cast<int>(now_ms - p.last_change_ms);
p.target_offset = update_offset(p.target_offset, p.util, temperature,
                                params_.temp_c, params_.temp_step,
                                params_.offset_min, dt);

// 帧超时 → jank：本次忽略 util 门限
p.jank = (p.last_frame_ms > 0) && (now_ms - p.last_frame_ms > params_.frame_buf_ms);

double frame_ms = p.smooth_fps > 0.0 ? 1000.0 / p.smooth_fps : 0.0;
const long control = frame_error_khz(frame_ms, params_.target_fps,
                                     params_.margin_fps, p.target_offset,
                                     params_.kp);

// 基点选当前档频率，控制量换算成"目标频率"后再吸附到频点表
long base = p.freqs[p.current_index];
long want = std::clamp(base + control, p.freqs.back(), p.freqs.front());
if (!p.jank && p.util >= 0.0) {
  const long util_cap = static_cast<long>(base * p.util / 0.5);  // 50% 利用率基准
  if (util_cap > 0) want = std::min(want, util_cap);
}
// 吸附：取不超过 want 的最高频点（与 SceneLimiter::snap 一致，避免越档）
int idx = 0;
for (int i = 0; i < n; ++i) if (p.freqs[i] <= want) { idx = i; break; }
idx = std::clamp(idx, p.cap_index, p.floor_index);

if (idx != p.current_index && now_ms - p.last_change_ms >= params_.min_dwell_ms) {
  Logger::instance().info("FAS " + p.policy + " " + std::to_string(p.current_index) +
                          " -> " + std::to_string(idx) + " frame=" +
                          std::to_string(static_cast<int>(frame_ms)) + "ms off=" +
                          std::to_string(p.target_offset) + " control=" +
                          std::to_string(control) + "kHz");
  p.current_index = idx;
  p.last_change_ms = now_ms;
}
```

## 5. 簇间约束（可选，对齐 fas-rs）

FAS 在无 extra_policy 时把所有簇目标限制在全局最大簇 ±100 MHz。dore 侧在 `targets()` 里做后处理：

```cpp
long top = 0;
for (auto& t : out) top = std::max(top, t.target_max);
for (auto& t : out)
  t.target_max = std::clamp(t.target_max, top - 100000, top + 100000);
```

## 6. 配置样例（powerd.conf）

```ini
FAS_CONTROL_ENABLED=1
FAS_TARGET_FPS=60
FAS_MARGIN_FPS=1
FAS_KP=0.0003
FAS_TEMP_C=90
FAS_TEMP_STEP=0.1
FAS_UTIL_LOW=0.10
FAS_UTIL_MID=0.55
FAS_UTIL_HIGH=0.65
FAS_MIN_DWELL_SEC=1
FAS_IDLE_FPS=0
```

## 7. 验证

```sh
# 本地编译 + 单测（走编译机）
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
out/test_scene
# 端到端：锁 60 fps 游戏，观察日志 "FAS ... control=..." 与
# /sys/devices/system/cpu/cpufreq/policy7/scaling_max_freq 的连续变化
```

判定标准：
1. 帧时间稳定在 `1000/(target-margin)` ms 附近，控制量在 ±200 MHz 内小幅震荡，不出现大幅阶梯；
2. 温度越过 `FAS_TEMP_C` 后，目标频率单调下降（每秒约 0.1 fps 等效），且不瞬间打到底档；
3. 低负载（游戏菜单）时 util 门限生效，频率明显低于满帧战斗场景。

---

## 8. 落地记录（2026-11-16，P0 完成）

状态：**已改完并验证**（编译 0 warning，13 个单测 + 1 个 e2e 全过）。

### 8.1 先修一个量纲 bug（本草案 §3 原文是错的）

草案里：

```cpp
const double budget_ms = 1000.0 / adj;
return static_cast<long>((frame_ms - budget_ms) * kp * 1000.0);   // 小 1e6，档位永远不动
```

fas-rs 的 kp 作用在**纳秒**上（controll.rs: (current_frametime.as_nanos() - 1e9) * kp），
所以 kHz 输出应当是：

```
control_khz = (frame_ms × adjusted − 1000) × kp × 1e6
```

kp = 0.0003 时等价于 **300 kHz / (ms·fps) 误差**。实测（目标 60fps、margin 1、实测 120fps、
每帧 8.33ms）：control = (8.33×59 − 1000)×300 = −152,500 kHz，即降 ~152MHz ——
与设备上 scaling_max_freq 的实际变化量级一致。草案写法只会得到 −0.15kHz。

### 8.2 实现位置

| 文件 | 内容 |
|---|---|
| include/scene_like_controller.hpp | SceneLikeParams 新增闭环参数；SceneLikeState 新增偏移/积分目标/util/jank 状态；ConfigLike::get_str（多档列表用） |
| src/scene_like_controller.cpp | decide_index() 真正实现并被 tick() 调用；update_offsets()/pick_target_fps()/snap_index_near()；build_fas_params() 解析新键 |
| include/thread_util.hpp、src/thread_util.cpp | 进程最重线程利用率采样（fas-rs process_monitor 等价）+ find_app_pid + hottest_cpu（processor 字段） |
| include/planner.hpp、src/planner.cpp | write_min_freq / restore_min_freq / lock_min_max（关键簇 min=max） |
| src/main.cpp | 游戏态喂 **温度 + util + 帧戳 + 实测频率**；FAS 态主循环周期按 FAS_SAMPLE_MS；关键簇 min=max 锁定 + run/fas_min.saved 崩溃恢复账本 |
| src/config.cpp、powerd.conf | 新键默认值与出厂配置 |
| tests/test_fas_law.cpp | 控制律单测（16 组断言块，含闭环仿真） |
| tests/test_fas_e2e.sh | 端到端：假 cpufreq + 假 fas-rs + 假游戏进程，验证降档 / min=max / 退出还原 |

### 8.3 与 fas-rs 的差异（都是有意的）

| 项 | fas-rs | dore | 原因 |
|---|---|---|---|
| 温控偏移节奏 | Thermal 在每帧 do_policy() 里 −0.1，实际会瞬间打满 | 每秒 ±0.1（FAS_OFFSET_UPDATE_MS），clamp 到 FAS_TEMP_OFFSET_MIN（默认 −3） | 按 REPORT §4.2 与交接文档口径；否则一超温就把目标帧率钉到 0 |
| util 来源 | /proc/pid/task/*/stat 最重 8 线程 | 同（ThreadUtilSampler），pid 由包名反查 | dore 没有窗口栈 pid |
| util 门限基准 | 全局 cur_freq_max × util / 0.5 | 同（全局最高簇实测频率） | 按簇反推会形成"频率降→门限降"棘轮 |
| 频率吸附 | 写原始值交内核落到可用频点 | 闭环路径**最近邻**吸附；SceneLimiter 封顶路径仍向下吸附 | 向下吸附会让任意小负误差跨一整档（vsync 锁 60 时每秒掉一档到底） |
| 积分基点 | cur_fas_freq（自己上次的目标，未吸附） | 同（SceneLikeState::fas_freq） | 用吸附值做基点，小误差永远跨不过档 |
| 关键簇 min/max | 关键簇 min=max；非关键簇 min 压到最低 | 只锁关键簇 min=max，非关键簇 min 不动 | 避免把音频/网络线程钉在最低频；退出/切簇还原 + 崩溃账本 |
| 簇间约束 | 无 extra policy 时 max ±100MHz | 同（FAS_CLUSTER_SPREAD_MHZ=100） | — |
| 状态机 | 3s Waiting→Working；freeform 立即停 | 沿用 dore 自己的 GameStateMachine（kGameFas） | 不在 P0 范围 |

### 8.4 新增配置键

```ini
FAS_TARGET_FPS_LEVELS=30,60,90,120   # 多档目标帧率（升序；fps ≤ 档位+3 取第一个命中）
FAS_KP=0.0003
FAS_MARGIN_BASE=1                    # 按 target/60 缩放（Scene 四档 3/1/0/0）
FAS_UTIL_LOW=0.10 / FAS_UTIL_MID=0.55 / FAS_UTIL_HIGH=0.65
FAS_UTIL_GATE=1 / FAS_UTIL_REF=0.5
FAS_TEMP_STEP=0.1 / FAS_TEMP_OFFSET_MIN=-3 / FAS_UTIL_OFFSET_MIN=-3
FAS_OFFSET_UPDATE_MS=1000
FAS_JANK_MS=1000 / FAS_JANK_FPS_TOL=2
FAS_CTRL_INTERVAL_MS=0               # 0 = 每轮都算
FAS_CLUSTER_SPREAD_MHZ=100
FAS_LOCK_MIN_MAX=1                   # 关键簇 min=max（Scene 的动态 min/max）
```

### 8.5 验证（本机实测）

```sh
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
# OK powerd-core；PASS test_aux ... PASS test_switches（13/13）；build.log 0 warning

POWERD_BIN=/root/workspace/out/powerd-core sh tests/test_fas_e2e.sh
# fas_e2e: OK
```

e2e 抓到的关键日志（假 fas-rs 报 120fps，目标 60fps，margin 1）：

```
FAS policy0 0 -> 1 frame=8.3ms off=0.00 control=-152500kHz tgt=60.0 util=?
FAS policy3 0 -> 1 frame=8.3ms off=0.00 control=-152500kHz tgt=60.0 util=?
FAS 关键簇 min=max 锁定 policy0 = 1600000
```

退出后 scaling_max_freq 回启动快照 2000000、scaling_min_freq 回 600000（硬件最低）。

---

## 9. 默认开关（2026-11-16 更新）

FAS 由 APP/WebUI 的开关控制，**引擎默认关闭**：

- `FAS_CONTROL_ENABLED=0`（代码默认值也是 0）：没配这一项时不接管游戏态频率，游戏态一律给硬件上限；
- `FAS_LOCK_MIN_MAX=0`：关键簇 min=max 默认不开；
- 部署配置里 `FAS_TARGET_FPS_LEVELS` 注释掉了，沿用设备原本的 `FAS_TARGET_FPS` 单值。

APP 打开 FAS 后闭环自动生效（配了多档就走档位匹配，否则走单值目标）。
