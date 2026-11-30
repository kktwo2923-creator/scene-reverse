# scheduler-n1 — Scene N1 配置框架原理文档

> 来源：https://github.com/helloklf/scheduler-n1（作者 **helloklf**，Scene 作者本人）
> 用途：Scene N1 配置格式的官方说明 + 各平台配置基线。本目录为上游工作树快照，未做修改。

## 为什么在这里

本仓库的 `00_报告与文档/daemon_protocol.md`、`09_提取产物/cloud_profiles/` 是从
APK 与云端接口逆推出的配置口径；scheduler-n1 则是作者公开的**权威定义**，
两者互为印证：逆向得到「是什么」，这里给出「为什么 / 怎么写」。

## 目录

| 路径 | 内容 |
|---|---|
| `docs/` | 19 篇配置原理文档，入口 `docs/0index.md` |
| `1.0/lp/` | 低功耗档基线：alor / canoe / cape / cliffs / kalama / kera / lahaina / pineapple / sun / waipio + 联发科 mt6893/6895/6897/6983/6985/6989 |
| `1.0/hp/` | 高性能档基线：在 LP 基础上增加 kona / msmnile / mt6899 / mt6991 / mt6993 / mt6995 / tuna / zuma / o1_asic / snapdragon-431 等 |
| `1.0/ep/` | 极致性能档基线：alor / canoe / cape / cliffs / kalama / kera / pineapple / sun + mt6895/6899/6983/6985/6989/6991 |
| `threads/` | 线程绑核配置（`threads.json`，11 份） |

每个平台目录包含 `manifest.json`（方案描述）、`profile.json`（方案主配置）、
`powercfg.sh`（初始化脚本）、`_apps.json` / `_games.json` / `_camera.json`（场景）、
部分平台另有 `ddr_mapping.conf`、`fas_offset.conf`、子型号目录（如 `ep/alor/8gen5`）。

## 文档索引

| 文件 | 主题 |
|---|---|
| `0index.md` | 总览：一套完整配置由 profile / manifest / powercfg.sh / threads 组成 |
| `cpuset.md` | 线程 CPU 核心配置（核心分配） |
| `features.md` | 特性（刷新率管理等） |
| `cpu_freq.md` | 频率控制 |
| `sensor.md` | 传感器 |
| `cmdline.md` | 命令行 |
| `conf.md` | `ddr_mapping.conf` |
| `fas.md` | Scene FAS |
| `limiter.md` | 辅助调速器 |
| `apps.md` | 场景（应用分类） |
| `categories.md` | 类目 |
| `alias.md` | 别名 |
| `functions.md` | 函数列表 |
| `manifest.md` | 方案描述 |
| `presets.md` | 预设 `@preset` |
| `state.md` | 状态 `state` |
| `basic.md` | 基础（调用） |
| `empty.md` | 空配置 |
| `outdated.md` | 旧版设置值 `@set_value` |

## 许可与出处

上游仓库未声明 LICENSE；本目录仅作学习研究引用，版权归 **helloklf（Scene 作者）**。
