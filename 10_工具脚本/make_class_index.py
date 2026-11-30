#!/usr/bin/env python3
"""为 jadx 反编译产物生成类索引：按关键词给混淆类打标签，输出 CLASS_INDEX.md。"""
import os, re, sys, json, collections

ROOT = sys.argv[1] if len(sys.argv) > 1 else "src_n1/sources"
OUT = sys.argv[2] if len(sys.argv) > 2 else "CLASS_INDEX.md"

RULES = [
    ("FAS / 帧率闭环", ["fas_", "FAS_", "fas.conf", "fas_idle", "fas_fps", "fas_middle",
                         "FAS-TARGET", "target_fps", "frame", "jank", "fps"]),
    ("daemon / 进程", ["scene-daemon", "daemon_", "/fas-params", "binder", "daemonVersion"]),
    ("调度配置 / 模式", ["powercfg", "/data/powercfg", "scaling_max_freq", "scaling_min_freq",
                          "sched_upmigrate", "sched_downmigrate", "schedutil"]),
    ("CPU / 核心分配", ["cpu", "cpuset", "uclamp", "stune", "core_ctl", "governor", "affinity",
                         "taskset", "cpuctl", "sched_boost"]),
    ("GPU / DDR", ["kgsl", "gpu", "devfreq", "max_pwrlevel", "ddr", "llcc"]),
    ("温控", ["thermal", "temperature", "temp", "board_sensor"]),
    ("限频 / 旁路供电", ["limiter", "bypass", "threshold", "charge_control"]),
    ("监视 / 帧率记录", ["monitor", "FloatMonitor", "fps_record", "perf_event", "frame_time"]),
    ("前台识别", ["accessibility", "AccessibilityEvent", "WindowInfo", "top_app", "foreground"]),
    ("内存 / swap", ["zram", "swap", "memcg", "lmk", "drop_caches"]),
    ("脚本引擎", ["krscript", "executor.sh", "busybox", "sh -c", "/system/bin/sh"]),
    ("网络 / 云配置", ["http", "cloud", "omarea.com", "aliyuncs", "download"]),
]

FILE_RE = re.compile(r'^sources/(.*)$')
STR_RE = re.compile(r'"([^"\\\n]{4,120})"')
METHOD_RE = re.compile(r'^\s{4}(?:public|private|protected|static|final|synchronized|native|\s)+[\w.<>\[\], ?]+\s+(\w+)\s*\(')


def scan(path):
    try:
        text = open(path, encoding="utf-8", errors="replace").read()
    except Exception:
        return None
    lines = text.count("\n") + 1
    strs = [s for s in STR_RE.findall(text)
            if not s.startswith(("Landroid", "Ljava", "Lkotlin", "Ldalvik", "Lcom/google"))
            and not any(c in s for c in "{};\n\t") and s.count(" ") < 6]
    tags = []
    low = text.lower()
    for tag, keys in RULES:
        if any(k.lower() in low for k in keys):
            tags.append(tag)
    return {"lines": lines, "strs": strs, "tags": tags, "text": text}


def main():
    rows = []
    for dirpath, _, files in os.walk(ROOT):
        for fn in files:
            if not fn.endswith(".java"):
                continue
            p = os.path.join(dirpath, fn)
            info = scan(p)
            if not info:
                continue
            rel = os.path.relpath(p, ROOT)
            rows.append((rel, info))
    rows.sort()

    tag_count = collections.Counter(t for _, i in rows for t in i["tags"])
    out = ["# Scene N1 反编译源码索引", "",
           f"源文件 {len(rows)} 个；按关键词自动打标签（一个类可命中多个标签）。", "",
           "## 标签统计", "", "| 标签 | 类数 |", "|---|---|"]
    for t, c in tag_count.most_common():
        out.append(f"| {t} | {c} |")
    out += ["", "## 分类清单", ""]

    for tag, _ in RULES:
        picked = [(r, i) for r, i in rows if tag in i["tags"]]
        if not picked:
            continue
        out += [f"### {tag}（{len(picked)}）", ""]
        for rel, info in picked[:80]:
            cls = rel[:-5].replace("/", ".")
            sample = "; ".join(sorted(set(info["strs"]), key=len, reverse=True)[:3])
            if len(sample) > 150:
                sample = sample[:150] + "…"
            out.append(f"- `{cls}` — {info['lines']} 行" + (f" — {sample}" if sample else ""))
        if len(picked) > 80:
            out.append(f"- …另有 {len(picked)-80} 个同类文件")
        out.append("")

    open(OUT, "w", encoding="utf-8").write("\n".join(out))
    print(f"wrote {OUT}: {len(rows)} classes, tags {dict(tag_count)}")


if __name__ == "__main__":
    main()
