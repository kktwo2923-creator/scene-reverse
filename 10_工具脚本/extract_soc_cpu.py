
import json, os, re, shutil

SRC = '/root/workspace/scene_re/vtools/app/src/main/assets/powercfg'
DST = '/root/workspace/scene_re/extract/soc_powercfg'
OUT_MD = '/root/workspace/scene_re/SOC_CPU_CONFIGS.md'
RAW = '/root/workspace/scene_re/extract/scene911_raw'
os.makedirs(DST, exist_ok=True)
BT = chr(96)

CPU_RE = re.compile(r'cpufreq|cpuctl|cpuset|/dev/stune|sched_|schedutil|ctl_|core_ctl|cpu_boost|msm_performance|hispeed|uclamp|rtg|cpu[0-9]|scaling_|thermal|migt|cpu-llcc|cpu-cpu|task_thres|min_cpus|max_cpus|perfd|perfmgr|ppm|cpufreq_power_mode', re.I)
MARK = re.compile(r'(?:elif|if)\s*\[+[^\]]*"\$action"\s*==?\s*"([a-z]+)"[^\]]*\]+')
SETTERS = ['set_cpu_freq', 'set_hispeed_freq', 'set_hispeed_load', 'sched_config', 'sched_limit', 'cpuset',
           'sched_boost', 'stune_top_app', 'set_cpu_pl', 'ctl_on', 'ctl_off', 'set_ctl', 'set_core_online',
           'set_freq', 'max_freq', 'min_freq', 'lock_freq', 'eas', 'cpufreq', 'cpuctl', 'set_input_boost_freq']
KEYMAP = {'scaling_min_freq': 'min', 'scaling_max_freq': 'max', 'hispeed_freq': 'hispeed',
          'hispeed_load': 'hispeed_load', 'go_hispeed_load': 'hispeed_load',
          'down_rate_limit_us': 'down_rate_limit', 'up_rate_limit_us': 'up_rate_limit'}
VAR_RE = re.compile(r'^(hispeed_freq|target_loads|scaling_min_freq|scaling_max_freq)(_\d+)?=(.+)$')
MODES = [('powersave', '省电 powersave'), ('balance', '均衡 balance'),
         ('performance', '性能 performance'), ('fast', '极速 fast')]
CHIPS = {
    'exynos5': '三星 Exynos 5 Octa（5420/5422 等）',
    'kona': '高通 SM8250 骁龙 865 / 865+',
    'lahaina': '高通 SM8350 骁龙 888 / 888+',
    'lito': '高通 SM7250 骁龙 765 / 765G / 768G',
    'msm8952': '高通 MSM8952 骁龙 617（含 msm8976：骁龙 650/652/653/660）',
    'msm8953': '高通 MSM8953 骁龙 625 / 626 / 630',
    'msm8974': '高通 MSM8974 骁龙 800 / 801',
    'msm8996': '高通 MSM8996 骁龙 820 / 821',
    'msm8998': '高通 MSM8998 骁龙 835',
    'msmnile': '高通 SM8150 骁龙 855 / 855+',
    'mt6873': '联发科 MT6873 天玑 800（同族 MT6875=820、MT6885=1000L、MT6889=1000+）',
    'mt6885': '联发科 MT6885 天玑 1000L（同族见 mt6873/info.txt）',
    'sdm710': '高通 SDM710 骁龙 710',
    'sdm845': '高通 SDM845 骁龙 845',
    'sm6150': '高通 SM6150 骁龙 675 / 678',
    'powercfg-template': '模板（任意平台自建）',
}


def split_modes(text):
    lines = text.splitlines()
    marks = []
    for i, ln in enumerate(lines):
        m = MARK.search(ln)
        if m:
            marks.append((i, m.group(1)))
    out = []
    for k, (i, name) in enumerate(marks):
        end = marks[k + 1][0] if k + 1 < len(marks) else len(lines)
        body = lines[i + 1:end]
        if k + 1 == len(marks):
            trimmed = []
            for ln in body:
                if ln.strip() == 'fi' and (len(ln) - len(ln.lstrip())) == 0:
                    break
                trimmed.append(ln)
            body = trimmed
        out.append((name, body))
    return out


def node_of(path):
    p = re.sub(r'^/sys/devices/system/cpu/', '', path)
    m = re.search(r'(policy\d+)', p)
    if m:
        return m.group(1)
    m = re.search(r'(cpu\d+)', p)
    if m:
        return m.group(1)
    return None


def kind_of(path):
    for k in ['scaling_min_freq', 'scaling_max_freq', 'hispeed_freq', 'hispeed_load',
              'go_hispeed_load', 'down_rate_limit_us', 'up_rate_limit_us']:
        if path.endswith(k):
            return KEYMAP[k]
    return None


def fn_def_paths(text, fn):
    m = re.search(r'(?:^|\n)[ \t]*(?:function[ \t]+)?' + fn + r'[ \t]*(?:\(\s*\))?[ \t]*\n?[ \t]*\{', text)
    if not m:
        return None
    start, depth, i = m.end(), 1, m.end()
    end = None
    while i < len(text):
        if text[i] == '{':
            depth += 1
        elif text[i] == '}':
            depth -= 1
            if depth == 0:
                end = i
                break
        i += 1
    body = text[start:end or len(text)]
    paths = []
    for ln in body.splitlines():
        mm = re.search(r'>\s*["\']?([^"\'\s]+)["\']?', ln)
        if mm:
            paths.append(mm.group(1))
    return paths


def strip_defs(lines):
    out, i = [], 0
    while i < len(lines):
        if re.match(r'^\s*(?:function\s+)?[A-Za-z_][A-Za-z0-9_]*\s*\(\s*\)\s*$', lines[i]) and i + 1 < len(lines) and lines[i + 1].strip() == '{':
            depth, j = 0, i + 1
            while j < len(lines):
                depth += lines[j].count('{') - lines[j].count('}')
                if depth <= 0 and j > i + 1:
                    break
                j += 1
            i = j + 1
            continue
        out.append(lines[i])
        i += 1
    return out


def collect(body):
    d = {}
    raw = []
    for ln in strip_defs(list(body)):
        s = ln.strip()
        if not s or s.startswith('#'):
            continue
        mv = VAR_RE.match(s)
        if mv:
            d.setdefault('vars', {})[mv.group(1) + (mv.group(2) or '')] = mv.group(3).strip().strip('"')
        ms = re.match(r'(?:set_value|lock_value)\s+(\S+)\s+(\S*(?:cpufreq|schedutil|interactive)\S*)$', s)
        if ms:
            d.setdefault('_writes', []).append({'value': ms.group(1), 'path': ms.group(2)})
        m = re.match(r'(' + '|'.join(SETTERS) + r')\s+(.*)$', s)
        if m:
            d.setdefault(m.group(1), []).append(re.sub(r'\s+#.*$', '', m.group(2)).strip())
        m2 = re.match(r'echo\s+(.+?)\s*>\s*(\S+)$', s)
        if m2:
            d.setdefault('_writes', []).append({'value': m2.group(1).strip(), 'path': m2.group(2)})
        if CPU_RE.search(s):
            raw.append(s)
    d['_raw'] = raw
    return d


def clusters_from_mode(c, defs):
    res = {}

    def add(node, key, val):
        res.setdefault(node, {})[key] = val

    for fn in ['set_cpu_freq', 'set_hispeed_freq', 'set_hispeed_load', 'set_freq']:
        d = defs.get(fn)
        if not d or not c.get(fn):
            continue
        pairs = [(node_of(x), kind_of(x)) for x in d]
        pairs = [p for p in pairs if p[0] and p[1]]
        raw = c[fn][0]
        args = raw.split() if isinstance(raw, str) else ' '.join(raw).split()
        for i, a in enumerate(args):
            if i >= len(pairs):
                break
            add(pairs[i][0], pairs[i][1], a)
    for fn, key in [('max_freq', 'max'), ('min_freq', 'min'), ('lock_freq', 'lock_idx')]:
        for arg in c.get(fn, []):
            for i, a in enumerate(arg.split()):
                add('ppm-cluster%d' % i, key, a)
    for k, v in c.get('vars', {}).items():
        m = re.match(r'^(scaling_min_freq|scaling_max_freq|hispeed_freq|target_loads)(_\d+)?$', k)
        if not m:
            continue
        key = {'scaling_min_freq': 'min', 'scaling_max_freq': 'max', 'hispeed_freq': 'hispeed',
               'target_loads': 'target_loads'}[m.group(1)]
        node = 'cpu0' if not m.group(2) else 'cpu' + m.group(2).lstrip('_')
        add(node, key, v)
    for w in c.get('_writes', []):
        node, key = node_of(w['path']), kind_of(w['path'])
        if node and key:
            add(node, key, w['value'])
    return res


result = {'source': 'vtools 4.7.3 (Scene 开源基线) app/src/main/assets/powercfg', 'platforms': {}}
for plat in sorted(os.listdir(SRC)):
    pdir = os.path.join(SRC, plat)
    if not os.path.isdir(pdir):
        continue
    shutil.copytree(pdir, os.path.join(DST, plat), dirs_exist_ok=True)
    files = sorted(os.listdir(pdir))
    entry = {'files': files, 'profiles': {}, 'defs': {}, 'chip': CHIPS.get(plat, '')}
    info = os.path.join(pdir, 'info.txt')
    if os.path.isfile(info):
        entry['info_txt'] = open(info, encoding='utf-8', errors='replace').read().strip()
    all_text = ''
    for f in files:
        if f.endswith('.sh'):
            all_text += open(os.path.join(pdir, f), encoding='utf-8', errors='replace').read() + '\n'
    for fn in ['set_cpu_freq', 'set_hispeed_freq', 'set_hispeed_load', 'set_freq', 'sched_config', 'sched_limit',
               'cpuset', 'sched_boost', 'set_cpu_pl', 'ctl_on', 'ctl_off', 'set_ctl']:
        p = fn_def_paths(all_text, fn)
        if p:
            entry['defs'][fn] = [re.sub(r'^/sys/devices/system/cpu/', '', x) for x in p]
    for prof in ['active', 'conservative']:
        f = os.path.join(pdir, prof + '.sh')
        if not os.path.isfile(f):
            continue
        text = open(f, encoding='utf-8', errors='replace').read()
        modes = {}
        for name, body in split_modes(text):
            if name == 'init':
                continue
            c = collect(body)
            cl = clusters_from_mode(c, entry['defs'])
            if cl:
                c['clusters'] = cl
            if name in modes:
                for k, v in c.items():
                    if k == '_raw':
                        modes[name]['_raw'] += v
                    elif k == 'clusters':
                        for node, kv in v.items():
                            modes[name].setdefault('clusters', {}).setdefault(node, {}).update(kv)
                    elif isinstance(v, dict):
                        modes[name].setdefault(k, {}).update(v)
                    elif isinstance(v, list):
                        modes[name].setdefault(k, []).extend(v)
            else:
                modes[name] = c
        entry['profiles'][prof] = modes
    for bf in files:
        if bf.endswith('-base.sh') or bf == 'powercfg-base.sh':
            txt = open(os.path.join(pdir, bf), encoding='utf-8', errors='replace').read()
            entry.setdefault('base', {})[bf] = [l.strip() for l in txt.splitlines()
                                                if l.strip() and not l.strip().startswith('#') and CPU_RE.search(l)]
    result['platforms'][plat] = entry

json.dump(result, open(os.path.join(DST, 'soc_cpu_configs.json'), 'w', encoding='utf-8'), indent=1, ensure_ascii=False)


def fmt_nodes(cl):
    if not cl:
        return '—'
    out = []
    for node in sorted(cl, key=lambda x: (len(x), x)):
        kv = cl[node]
        if 'min' in kv or 'max' in kv:
            out.append('%s %s~%s' % (node, kv.get('min', '?'), kv.get('max', '?')))
        elif 'lock_idx' in kv:
            out.append('%s idx=%s' % (node, kv.get('lock_idx')))
    return ' / '.join(out) if out else '—'


lines_out = []
A = lines_out.append
A('# Scene 全部 SoC 的 CPU 性能配置')
A('')
A('数据来源：' + BT + 'vtools' + BT + ' 4.7.3（helloklf/vtools，GPLv3，Scene 的开源基线）' + BT + 'app/src/main/assets/powercfg/' + BT + '。')
A('逐平台、逐模式、逐簇解析；原文脚本已原样复制到 ' + BT + 'extract/soc_powercfg/<平台>/' + BT + '，')
A('结构化数据在 ' + BT + 'extract/soc_powercfg/soc_cpu_configs.json' + BT + '，生成器 ' + BT + 'tools/extract_soc_cpu.py' + BT + '。')
A('')
A('## 0. 机制')
A('')
A('Scene 的「按 SoC 走不同性能配置」全部落在这 15 个平台目录 + 1 个模板里：每个平台 =')
A('2 套风格（' + BT + 'active' + BT + ' 激进 / ' + BT + 'conservative' + BT + ' 保守）× 4 个模式（' + BT + 'powersave' + BT + ' / ' + BT + 'balance' + BT + ' / ' + BT + 'performance' + BT + ' / ' + BT + 'fast' + BT + '）。')
A('切换模式时 Scene 以 ' + BT + 'sh powercfg.sh <模式>' + BT + ' 调起脚本；CPU 部分做的事固定是这三件：')
A('')
A('1. 写每簇 ' + BT + 'scaling_min_freq' + BT + ' / ' + BT + 'scaling_max_freq' + BT + '（高通走 ' + BT + 'cpufreq/policyN' + BT + '，MTK 走 ' + BT + '/proc/ppm/policy/hard_userlimit_*' + BT + '）；')
A('2. 补 governor 参数：' + BT + 'schedutil' + BT + ' 的 ' + BT + 'hispeed_freq' + BT + '、上下行 ' + BT + 'rate_limit_us' + BT + '，老平台是 ' + BT + 'interactive' + BT + ' 的 ' + BT + 'hispeed_freq/target_loads/go_hispeed_load' + BT + '；')
A('3. 补调度与分组：' + BT + 'sched_upmigrate/downmigrate' + BT + '、' + BT + 'cpuset' + BT + ' 四组、' + BT + 'schedtune/cpuctl' + BT + ' boost、' + BT + 'core_ctl' + BT + '、' + BT + 'msm_performance/cpu_max_freq' + BT + ' 兜底。')
A('')
A('注意：9.2.11 与 N1 的 APK 里已经没有这些 per-SoC 脚本，只剩 ' + BT + 'perf_*.json' + BT + ' 配置项 schema，它们的 CPU 配置面见 §4。')
A('')
A('## 1. 平台 / SoC 清单')
A('')
A('| # | 平台代号 | 对应 SoC | 目录内容 | 簇节点 |')
A('|---|---|---|---|---|')
for i, (plat, e) in enumerate(sorted(result['platforms'].items()), 1):
    nodes = set()
    for prof in e['profiles'].values():
        for m in prof.values():
            nodes |= set(m.get('clusters', {}).keys())
    files = ', '.join(f.replace('.sh', '').replace('_', '\\_') for f in e['files'])
    A('| %d | ' % i + BT + plat + BT + ' | %s | %s | %s |' % (e['chip'], files, ', '.join(sorted(nodes)) or '—'))
A('')
A('## 2. 每个 SoC 的 CPU 配置矩阵')
A('')
A('格式：' + BT + '簇 min~max' + BT + '，单位 kHz；' + BT + '—' + BT + ' 表示该平台这个模式没有直接写频率（靠 governor 或省略）。')
A('')
for plat, e in sorted(result['platforms'].items()):
    if plat == 'powercfg-template':
        continue
    A('### ' + BT + plat + BT + ' — %s' % (e['chip'] or ''))
    A('')
    if e.get('info_txt'):
        A('平台备注（原 ' + BT + 'info.txt' + BT + '）：' + ' '.join(e['info_txt'].split()))
        A('')
    for bf, blines in e.get('base', {}).items():
        if not blines:
            continue
        A('基线 ' + BT + bf + BT + '（init 时执行一次，CPU 相关行）：')
        A('')
        A(BT * 3 + 'sh')
        for l in blines[:30]:
            A(l)
        if len(blines) > 30:
            A('# …共 %d 行，全文见 extract/soc_powercfg/%s/%s' % (len(blines), plat, bf))
        A(BT * 3)
        A('')
    A('| 模式 | active 频率 | conservative 频率 | hispeed(active) | sched_config(active) | sched_limit(active) | cpuset(active) |')
    A('|---|---|---|---|---|---|---|')
    for mode, label in MODES:
        row = ['**%s**' % label]
        for prof in ['active', 'conservative']:
            m = e['profiles'].get(prof, {}).get(mode, {})
            row.append(fmt_nodes(m.get('clusters')))
        ma = e['profiles'].get('active', {}).get(mode, {})
        hs = list(ma.get('set_hispeed_freq', [])) + [w['value'] for w in ma.get('_writes', []) if w['path'].endswith('hispeed_freq')]
        row.append(', '.join(hs) or '—')
        row.append(' ; '.join(ma.get('sched_config', [])) or '—')
        row.append(' ; '.join(ma.get('sched_limit', [])) or '—')
        row.append(' ; '.join(ma.get('cpuset', [])) or '—')
        A('| ' + ' | '.join(row) + ' |')
    A('')
    extra = []
    for prof in ['active', 'conservative']:
        for mode, _ in MODES:
            m = e['profiles'].get(prof, {}).get(mode, {})
            for k in ['ctl_on', 'ctl_off', 'set_ctl', 'set_cpu_pl', 'sched_boost', 'stune_top_app',
                      'set_hispeed_load', 'max_freq', 'min_freq', 'lock_freq', 'eas', 'cpufreq', 'cpuctl',
                      'set_input_boost_freq']:
                if m.get(k):
                    extra.append('%s/%s %s=%s' % (prof, mode, k, ' '.join(m[k])))
    if extra:
        A('其余 CPU 动作（全量，' + BT + 'profile/模式 函数=参数' + BT + '）：')
        A('')
        A(BT * 3)
        for l in extra:
            A(l)
        A(BT * 3)
        A('')

open('/tmp/md_part1.md', 'w', encoding='utf-8').write('\n'.join(lines_out))
print('platforms:', len(result['platforms']), '| md lines:', len(lines_out))
print('\n'.join(lines_out[:12]))

# ---------------- 每平台 CPU 原文 ----------------
FENCE = BT * 3
for plat, e in sorted(result['platforms'].items()):
    L = []
    B = L.append
    B('# ' + BT + plat + BT + ' —— CPU 配置原文')
    B('')
    B('对应 SoC：' + (e['chip'] or '—'))
    B('')
    if e.get('info_txt'):
        B('平台备注：' + ' '.join(e['info_txt'].split()))
        B('')
    B('目录文件：' + ', '.join(e['files']))
    B('')
    if e.get('defs'):
        B('## 函数 → 写入节点映射（决定参数含义）')
        B('')
        B('| 函数 | 参数按序写入 |')
        B('|---|---|')
        for fn, paths in e['defs'].items():
            shown = [x if x.startswith('/') else '/sys/devices/system/cpu/' + x for x in paths]
            B('| ' + BT + fn + BT + ' | ' + ' → '.join(shown) + ' |')
        B('')
    for bf, blines in e.get('base', {}).items():
        B('## ' + bf + '（init 基线，CPU 相关行）')
        B('')
        B(FENCE + 'sh')
        L.extend(blines)
        B(FENCE)
        B('')
    for prof in ['active', 'conservative']:
        for mode, label in MODES:
            m = e['profiles'].get(prof, {}).get(mode)
            if not m:
                continue
            B('## ' + prof + '.sh → ' + mode + '（' + label + '）')
            B('')
            B('簇：' + fmt_nodes(m.get('clusters')))
            B('')
            raw = m.get('_raw', [])
            if raw:
                B(FENCE + 'sh')
                L.extend(raw)
                B(FENCE)
            else:
                B('（该模式无 CPU 相关行）')
            B('')
    open(os.path.join(DST, plat, 'CPU_CONFIG.md'), 'w', encoding='utf-8').write('\n'.join(L))

# ---------------- 追加章节 ----------------
lines_out.append('')
lines_out.append('## 3. 跨 SoC 对照：性能/极速档的硬件上限用法')
lines_out.append('')
lines_out.append('| 平台 | SoC | performance 各簇上限 | fast（极速）各簇上限 |')
lines_out.append('|---|---|---|---|')
for plat, e in sorted(result['platforms'].items()):
    if plat == 'powercfg-template':
        continue
    cells = []
    for mode in ['performance', 'fast']:
        cl = e['profiles'].get('active', {}).get(mode, {}).get('clusters', {})
        vals = ['%s=%s' % (k, v.get('max', '?')) for k, v in sorted(cl.items()) if v.get('max')]
        cells.append(' / '.join(vals) or '—')
    lines_out.append('| ' + BT + plat + BT + ' | %s | %s | %s |' % (e['chip'], cells[0], cells[1]))
lines_out.append('')
lines_out.append('## 4. Scene 9.2.11 / N1 的 CPU 配置面（已无 per-SoC 脚本）')
lines_out.append('')
lines_out.append('9.x 起 Scene 不再按 SoC 下发脚本，改为「运行时读拓扑 + 统一的参数项」，CPU 相关项共 36 个，全部是 sysfs/proc 直写：')
lines_out.append('')
lines_out.append('| 分组文件 | 项 | 节点 | 类型 |')
lines_out.append('|---|---|---|---|')
CPU_SCAN = re.compile(r'cpufreq|sched_|schedtune|/dev/stune|cpuctl|uclamp|cpuset|core_ctl|cpu_boost|msm_performance|hispeed|target_loads|rtg', re.I)
for f in sorted(os.listdir(RAW)):
    try:
        data = json.load(open(os.path.join(RAW, f), encoding='utf-8'))
    except Exception:
        continue
    for g in data:
        for it in g.get('items', []):
            fld = it.get('field') or {}
            p = fld.get('path', '')
            if p and CPU_SCAN.search(p):
                lines_out.append('| ' + BT + f.replace('perf_', 'perf_') + BT + ' | %s / %s | %s | %s |' %
                                 (g.get('title', '').replace('|', '/'), str(it.get('title', '')).replace('|', '/'), p, fld.get('type', '')))
lines_out.append('')
lines_out.append('另外两项 CPU 侧配置不在 schema 里，而在 ' + BT + 'features/*.conf' + BT + '（N1）与 ' + BT + '/data/powercfg.json' + BT + '（9.x 兼容）：')
lines_out.append('')
lines_out.append('- ' + BT + 'limiter.conf' + BT + '：限频器（每簇上限、负载计算方法、温控门限）；')
lines_out.append('- ' + BT + 'fas.conf' + BT + '：帧率闭环调度（目标帧率、margin、kp、温控阈值），CPU 频率由它算出来；')
lines_out.append('- ' + BT + 'bypass_power.conf' + BT + '：旁路供电（充电时绕过限频）。')
lines_out.append('')
lines_out.append('## 5. 怎么用')
lines_out.append('')
lines_out.append('1. 只想要某台机器的配置：直接打开 ' + BT + 'extract/soc_powercfg/<平台>/' + BT + '，四个脚本就是 Scene 干活的全部内容；')
lines_out.append('2. 想在别的机器上生效：把该平台的 ' + BT + 'active.sh' + BT + '（或 ' + BT + 'conservative.sh' + BT + '）、' + BT + 'powercfg-base.sh' + BT + '、' + BT + 'powercfg-utils.sh' + BT + ' 一起丢到 ' + BT + '/data/powercfg/' + BT + '，')
lines_out.append('   软链/复制成 ' + BT + '/data/powercfg.sh' + BT + '，' + BT + 'chmod 0644' + BT + '，Scene 会优先用它；')
lines_out.append('3. 想移植到自研模块（如 dore）：照 §3 把四个模式的上限换算成百分比（' + BT + '上限 / hardware_max' + BT + '），')
lines_out.append('   就得到 Scene 各档的等效比例，可直接写进 profile 的 ' + BT + 'soft_limit_pct' + BT + ' / ' + BT + 'floor_pct' + BT + '；')
lines_out.append('4. 频率档位本身不在这套脚本里（Scene 读 ' + BT + 'scaling_available_frequencies' + BT + '），所以换档不会失效；失效的只有设备专属节点（' + BT + 'msm_performance' + BT + '、' + BT + 'core_ctl' + BT + '、' + BT + 'ppm' + BT + '）。')
lines_out.append('')
lines_out.append('## 6. 文件清单')
lines_out.append('')
lines_out.append('| 路径 | 说明 |')
lines_out.append('|---|---|')
lines_out.append('| ' + BT + 'extract/soc_powercfg/<平台>/' + BT + ' | 原文脚本（15 平台 + 模板，逐字节复制） |')
lines_out.append('| ' + BT + 'extract/soc_powercfg/<平台>/CPU_CONFIG.md' + BT + ' | 该平台全部 CPU 配置原文 + 函数→节点映射 |')
lines_out.append('| ' + BT + 'extract/soc_powercfg/soc_cpu_configs.json' + BT + ' | 结构化数据（平台/模式/簇/参数） |')
lines_out.append('| ' + BT + 'tools/extract_soc_cpu.py' + BT + ' | 生成器（可重跑） |')
lines_out.append('| ' + BT + 'SOC_CPU_CONFIGS.md' + BT + ' | 本文档 |')
lines_out.append('')

open(OUT_MD, 'w', encoding='utf-8').write('\n'.join(lines_out))
print('written', OUT_MD, len(lines_out), 'lines')
