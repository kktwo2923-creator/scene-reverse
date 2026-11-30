# dore P2 落地记录（前台/窗口栈侦测，不依赖无障碍）

日期：2026-11-16　状态：**已实现并验证**（15 个单测 + 2 个 e2e 全过，0 warning；真机未验）。

## 1. 为什么要改

Scene N1 把前台识别从无障碍服务挪到了 daemon 层：自己 dump 窗口栈，过滤 overlay / 输入法 /
分屏 / 小窗（REPORT 6 节）。dore 原来在 `src/main.cpp` 里内联了一段 dumpsys 解析，但：

- 边解析边打分，没法离线单测，改一行就得真机验证；
- 只排除 `android` / `com.android.systemui`，**输入法窗口会抢前台**；
- 没有小窗（freeform / PiP）概念 —— 小窗挂机被当成"在玩游戏"，FAS 对着 1/4 屏调频；
- 横屏没有"只看面积过半窗口"的规则，小窗聊天容易被误判。

## 2. 结构

```
include/foreground_watcher.hpp   接口 + WindowInfo / ForegroundResult
src/foreground_watcher.cpp
  parse_pkg_token()      一行里抠包名（mCurrentFocus / mFocusedApp / package=）
  parse_windows_dump()   纯解析：文本 -> vector<WindowInfo>（不执行任何命令）
  select_foreground()    纯决策：窗口列表 -> 前台包 + freeform/ime 标记
  ForegroundWatcher      真探针：跑 dumpsys window / wm size，失败返回 false
```

`src/main.cpp` 只保留三件事：每轮 refresh 一次、把结果写 `run/app_fg`、freeform 可见时让游戏态让路。
`select_foreground()` / `parse_windows_dump()` 是纯函数，单测直接喂文本。

## 3. 判定规则（对齐 Scene）

| 规则 | 实现 |
|---|---|
| 系统窗口 | `android` / `com.android.systemui` 永不当选 |
| 输入法 | `ty=INPUT_METHOD`（主判据）+ 包名含 `inputmethod` + `FG_IME_PKGS` 名单 |
| 小窗 / PiP | `mWindowMode=freeform/pinned`、`WINDOWING_MODE_FREEFORM/PINNED`、`isInPipMode=true`，或几何面积 < `FG_MIN_AREA_PCT`（默认 35%，兼容 40/60 分屏） |
| 遮挡 / 不可见 | `mObscured=true`、`isVisible=false`、`isOnScreen=false`、`mViewVisibility=0x8` 全部淘汰 |
| 竖屏 | 焦点窗口优先（`mCurrentFocus` > `mFocusedApp`），否则取面积最大 |
| 横屏 | 面积 < `FG_LANDSCAPE_MIN_PCT`（默认 50%）的直接淘汰 |
| 忽略名单 | `FG_IGNORE_PKGS`（空格/逗号分隔，叠加在内置两条上） |
| 小窗护栏 | `FG_FREEFORM_GUARD=1` 时，屏幕上只要有 freeform 可见，游戏态判定直接让路（Scene：立即停 FAS） |

## 4. 新增配置键

```ini
FG_IGNORE_PKGS=            # 额外忽略的包名
FG_IME_PKGS=               # 额外输入法包名（默认已内置常见 14 个）
FG_FREEFORM_GUARD=1        # 小窗可见时不让游戏态生效
FG_MIN_AREA_PCT=35         # 小于该面积占比按小窗处理
FG_LANDSCAPE_MIN_PCT=50    # 横屏只有 >= 该占比的窗口参与竞争
```

`run/app_fg`（`epoch pkg sleeping`）格式与写入方没变，App / 脚本引擎读同一份。

## 5. 验证

```sh
./build-dore.sh /storage/emulated/0/3/限频/dore /root/workspace/out
# OK powerd-core；PASS 15/15 单测（新增 test_foreground）；build.log 0 warning
```

`tests/test_foreground.cpp` 覆盖 9 组场景：全屏游戏 / 输入法抢焦点 / 小窗叠加 /
只有小窗 / systemui 抢焦点 / 横屏焦点在小窗 / 被遮挡 / 不可见 / 忽略名单。

**真机未验**：本机是容器，`dumpsys window` 只吐 1 行（无 WindowManager 服务），
`ForegroundWatcher::refresh()` 返回 false 并沿用上一次结果 —— 这条 fallback 路径本身是对的，
但真实窗口栈的字段差异（各家 ROM 的 `mWindowMode` / Frames 格式）需要上机确认一次。

## 6. 与 Scene 的剩余差距

| 项 | Scene | dore |
|---|---|---|
| 窗口栈来源 | daemon 自己 dump | 同（`dumpsys window`） |
| 输入法 / 小窗 / 遮挡过滤 | 有 | 有 |
| 竖屏焦点 / 横屏半屏 | 有 | 有 |
| 事件时间戳去重 + 窗口 ID LRU(10) | 有 | 没有（1 s 轮询 + 6 s 防闪断已够用） |
| MIUI 多任务界面（txtSmallWindowContainer）特例 | 有 | 没有（先用 `FG_IGNORE_PKGS` 兜） |
| freeform 立即停 FAS | 有 | 有（`FG_FREEFORM_GUARD`） |
