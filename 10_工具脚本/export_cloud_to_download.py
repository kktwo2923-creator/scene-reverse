
import csv, json, os, shutil, zipfile

SRC = '/root/workspace/scene_re/extract/cloud_profiles'
OUT = '/storage/emulated/0/Download/Scene云端配置_全部SoC'
BT = chr(96)
LABEL = {
    'canoe': 'SM8850 骁龙8 Elite Gen5', 'sun': 'SM8750 骁龙8 Elite', 'pineapple': 'SM8650 骁龙8 Gen3',
    'kalama': 'SM8550 骁龙8 Gen2', 'cape': 'SM8475 骁龙8+ Gen1', 'ukee': 'SM8475 派生（8+）',
    'waipio': 'SM8450 骁龙8 Gen1', 'lahaina': 'SM8350 骁龙888',
    'mt6989': '天玑9300', 'mt6985': '天玑9200', 'mt6983': '天玑9000', 'mt6895': '天玑8100/8000',
    'mt6893': '天玑1200', 'mt6897': '天玑8300', 'mt6991': '天玑9400', 'mt6993': '天玑9500',
    'kona': 'SM8250 骁龙865', 'msmnile': 'SM8150 骁龙855',
}
PRIOS = ['p1', 'p2', 'p3', 'idle', 'inactive']
MODES = ['powersave', 'balance', 'performance', 'fast', 'pedestal']
CPU_KEYS = ['@cpu_freqs_max', '@cpu_freqs_min', '@hispeed_freq', '@cpu_freq', '@limiter']
BRANCHES = ['lp', 'hp', 'ep']

if os.path.isdir(OUT):
    shutil.rmtree(OUT)
os.makedirs(OUT)

def jload(p):
    try:
        return json.load(open(p, encoding='utf-8'))
    except Exception:
        return {}

def clean(v):
    return str(v).lstrip('#')

def resolve(actions, presets, depth=0, out=None):
    if out is None:
        out = []
    for a in actions or []:
        if not isinstance(a, list) or not a:
            continue
        k = str(a[0])
        if k == '@preset' and depth < 2 and len(a) > 1:
            resolve(presets.get(a[1]) or [], presets, depth + 1, out)
        elif k in CPU_KEYS:
            out.append((k, [clean(x) for x in a[1:]]))
    return out

rows, matrix = [], {}
for br in BRANCHES:
    dbr = os.path.join(SRC, br)
    if not os.path.isdir(dbr):
        continue
    for m0 in sorted(os.listdir(dbr)):
        src = os.path.join(dbr, m0)
        if not os.path.isdir(src):
            continue
        soc, _, variant = m0.partition('__')
        tag = br.upper() + (('_' + variant.upper()) if variant else '')
        shutil.copytree(src, os.path.join(OUT, soc, tag))
        prof = jload(os.path.join(src, 'profile.json'))
        man = jload(os.path.join(src, 'manifest.json'))
        lim = ((prof.get('features') or {}).get('limiter') or {}).get('limiters') or {}
        sch = prof.get('schemes') or {}
        pre = prof.get('presets') or {}
        entry = {'version': man.get('version'), 'versionCode': man.get('versionCode'),
                 'limiters': lim, 'files': sorted(os.listdir(src)), 'modes': {}}
        for mode in MODES:
            s = sch.get(mode)
            if not s:
                continue
            cell = {}
            for scene in ['app', 'game']:
                got = {}
                for k, args in resolve(s.get(scene), pre):
                    got.setdefault(k, []).append(args)
                cell[scene] = got
                for k, lst in got.items():
                    for args in lst:
                        for i, a in enumerate(args):
                            rows.append([soc, LABEL.get(soc, ''), tag, mode, scene, k, i, a])
            entry['modes'][mode] = cell
        for prio in PRIOS:
            e = lim.get(prio) or {}
            for i, c in enumerate([c for c in (e.get('cpus') or []) if isinstance(c, dict)]):
                rows.append([soc, LABEL.get(soc, ''), tag, 'limiter', prio, 'min~max', i, '%s~%s' % (c.get('min'), c.get('max'))])
        matrix.setdefault(soc, {})[tag] = entry

with open(os.path.join(OUT, '全SoC-CPU-云端配置.csv'), 'w', encoding='utf-8-sig', newline='') as fp:
    w = csv.writer(fp)
    w.writerow(['SoC代号', '芯片', '分支', '模式', '场景', '配置项', '簇/序号', '值'])
    w.writerows(rows)
json.dump(matrix, open(os.path.join(OUT, 'index.json'), 'w', encoding='utf-8'), ensure_ascii=False, indent=1)

def fmt(got, key):
    lst = got.get(key) or []
    if not lst:
        return '—'
    return ' / '.join(' '.join(a) for a in lst)

L = []
A = L.append
A('# Scene 云端 CPU 配置（服务器全量：LP / HP / EP）')
A('')
A('来源：Scene 云端配置接口 omarea.com/cloud-scheduler2，branch = sceneN1/1.0/{lp,hp,ep}。')
A('抓包时间 2026-11-18；响应是 AES-256-CBC 加密包（密钥与 IV 内置在 App 里），解密后原样落盘，数值未改动。')
A('')
A('服务器按 ' + BT + 'machine' + BT + '（= SoC/平台代号）下发；同一 SoC 有两套：')
A('')
A('- ' + BT + 'LP' + BT + ' / ' + BT + 'HP' + BT + ' / ' + BT + 'EP' + BT + '：machine 上报的就是平台代号（如 canoe、mt6989），真机绝大多数命中这一套；')
A('- ' + BT + 'LP_GENERIC' + BT + ' 等：machine 不是平台代号时服务器给的通用版（同一 SoC 的兜底配置）。')
A('')
A('每个目录里的文件：' + BT + 'profile.json' + BT + '（CPU 配置主体）、' + BT + 'powercfg.sh' + BT + '、' + BT + 'manifest.json' + BT + '、')
A(BT + 'threads.json' + BT + '、' + BT + '_apps.json' + BT + ' / ' + BT + '_games.json' + BT + ' / ' + BT + '_camera.json' + BT + ' / ' + BT + '_elp.json' + BT + '。')
A('')
A('读法：CPU 上限 = ' + BT + 'schemes.<模式>.<app|game>' + BT + ' → ' + BT + '@cpu_freqs_max' + BT + '（高通）或 ' + BT + '@limiter <档>' + BT + '（MTK/高通 LP）；')
A('限频矩阵 = ' + BT + 'features.limiter.limiters.<p1|p2|p3|idle|inactive>.cpus[]' + BT + '，每簇一组 min/max/margins/core_ctl。')
A('')
A('## 一、覆盖情况（' + str(len(matrix)) + ' 颗 SoC，' + str(sum(len(v) for v in matrix.values())) + ' 份配置）')
A('')
A('| SoC 代号 | 芯片 | LP | HP | EP | 版本 |')
A('|---|---|---|---|---|---|')
for m in sorted(matrix):
    cells, vers = [], set()
    for br in ['LP', 'HP', 'EP']:
        ok = any(k == br or k.startswith(br + '_') for k in matrix[m])
        cells.append('✔' if ok else '—')
    for k, v in matrix[m].items():
        vers.add('%s/%s' % (v['version'], v['versionCode']))
    A('| ' + BT + m + BT + ' | %s | %s | %s | %s | %s |' % (LABEL.get(m, ''), cells[0], cells[1], cells[2], ', '.join(sorted(vers)) or '—'))
A('')
A('LP 官方只支持 14 颗；HP 最广（额外 kona、msmnile、mt6991、mt6993）；EP 只给能效好的主流 SoC。')
A('')
A('## 二、每颗 SoC 的 CPU 配置')
A('')
for m in sorted(matrix):
    A('### ' + BT + m + BT + ' — ' + LABEL.get(m, ''))
    A('')
    for tag in sorted(matrix[m].keys(), key=lambda k: (k.endswith('_GENERIC'), k)):
        v = matrix[m][tag]
        A('#### %s（%s/%s）' % (tag, v['version'], v['versionCode']))
        A('')
        if v['modes']:
            A('| 模式 | 场景 | CPU 上限 | CPU 下限 | limiter 档 | hispeed |')
            A('|---|---|---|---|---|---|')
            for mode in MODES:
                for scene in ['app', 'game']:
                    got = (v['modes'].get(mode) or {}).get(scene)
                    if got is None:
                        continue
                    up = fmt(got, '@cpu_freqs_max') if '@cpu_freqs_max' in got else fmt(got, '@cpu_freq')
                    A('| %s | %s | %s | %s | %s | %s |' % (mode, scene, up, fmt(got, '@cpu_freqs_min'),
                                                          fmt(got, '@limiter'), fmt(got, '@hispeed_freq')))
            A('')
        lim = v['limiters']
        if any((lim.get(p) or {}).get('cpus') for p in PRIOS):
            ncl = max(len([c for c in ((lim.get(p) or {}).get('cpus') or []) if isinstance(c, dict)]) for p in PRIOS)
            A('限频矩阵（kHz）：')
            A('')
            A('| 档 | ' + ' | '.join('簇%d' % i for i in range(ncl)) + ' | core_ctl |')
            A('|---' * (ncl + 2) + '|')
            for prio in PRIOS:
                e = lim.get(prio) or {}
                cpus = [c for c in (e.get('cpus') or []) if isinstance(c, dict)]
                if not cpus:
                    continue
                cells = ['%s~%s' % (c.get('min'), c.get('max')) for c in cpus] + ['—'] * (ncl - len(cpus))
                A('| %s | %s | %s |' % (prio, ' | '.join(cells), json.dumps(e.get('core_ctl')) if e.get('core_ctl') else '—'))
            A('')
            A(BT * 3)
            for prio in PRIOS:
                e = lim.get(prio) or {}
                for i, c in enumerate([c for c in (e.get('cpus') or []) if isinstance(c, dict)]):
                    A('%s 簇%d  min=%s max=%s  margins=%s%s' % (prio, i, c.get('min'), c.get('max'), c.get('margins'),
                      ('  excludes=%s' % c.get('excludes')) if c.get('excludes') else ''))
            A(BT * 3)
            A('')
        else:
            A('（无 limiter 矩阵，CPU 上限只由 schemes 决定）')
            A('')

open(os.path.join(OUT, '总览.md'), 'w', encoding='utf-8').write('\n'.join(L))

z = '/storage/emulated/0/Download/Scene云端配置_全部SoC.zip'
if os.path.exists(z):
    os.remove(z)
with zipfile.ZipFile(z, 'w', zipfile.ZIP_DEFLATED) as zf:
    for root, dirs, files in os.walk(OUT):
        for f in files:
            full = os.path.join(root, f)
            zf.write(full, os.path.relpath(full, os.path.dirname(OUT)))
print('SoC:', len(matrix), '| 配置份数:', sum(len(v) for v in matrix.values()),
      '| 文件:', sum(len(f) for _, _, f in os.walk(OUT)), '| CSV:', len(rows), '| zip:', os.path.getsize(z))
