
import json, os, shutil, csv, zipfile

DSTROOT = '/storage/emulated/0/Download/Scene全SoC-CPU配置'
SRC = '/root/workspace/scene_re/extract/soc_powercfg'
DATA = json.load(open(os.path.join(SRC, 'soc_cpu_configs.json'), encoding='utf-8'))
BT = chr(96)
MODES = [('powersave', '省电'), ('balance', '均衡'), ('performance', '性能'), ('fast', '极速')]
LABEL = {
    'exynos5': 'Exynos5-5420', 'kona': 'SM8250-骁龙865', 'lahaina': 'SM8350-骁龙888',
    'lito': 'SM7250-骁龙765G', 'msm8952': 'MSM8952-骁龙617', 'msm8953': 'MSM8953-骁龙625',
    'msm8974': 'MSM8974-骁龙801', 'msm8996': 'MSM8996-骁龙820', 'msm8998': 'MSM8998-骁龙835',
    'msmnile': 'SM8150-骁龙855', 'mt6873': 'MT6873-天玑800', 'mt6885': 'MT6885-天玑1000L',
    'sdm710': 'SDM710-骁龙710', 'sdm845': 'SDM845-骁龙845', 'sm6150': 'SM6150-骁龙675',
    'powercfg-template': '模板-任意平台',
}

if os.path.isdir(DSTROOT):
    shutil.rmtree(DSTROOT)
os.makedirs(DSTROOT)
cfgdir = os.path.join(DSTROOT, '配置脚本')
os.makedirs(cfgdir)

for plat, e in sorted(DATA['platforms'].items()):
    name = LABEL.get(plat, plat)
    out = os.path.join(cfgdir, name)
    os.makedirs(out)
    for f in e['files']:
        shutil.copy2(os.path.join(SRC, plat, f), os.path.join(out, f))
    cpu_md = os.path.join(SRC, plat, 'CPU_CONFIG.md')
    if os.path.isfile(cpu_md):
        shutil.copy2(cpu_md, os.path.join(out, 'CPU_CONFIG.md'))

rows = []
for plat, e in sorted(DATA['platforms'].items()):
    for prof in ['active', 'conservative']:
        for mode, ml in MODES:
            m = e['profiles'].get(prof, {}).get(mode, {})
            cl = m.get('clusters', {})
            if not cl:
                rows.append([LABEL.get(plat, plat), plat, e['chip'], prof, mode, ml, '', '', '', ''])
            for node, kv in sorted(cl.items()):
                rows.append([LABEL.get(plat, plat), plat, e['chip'], prof, mode, ml, node,
                             kv.get('min', ''), kv.get('max', ''), kv.get('hispeed', '')])
with open(os.path.join(DSTROOT, '全SoC-CPU配置.csv'), 'w', encoding='utf-8-sig', newline='') as fp:
    w = csv.writer(fp)
    w.writerow(['芯片', '平台代号', 'SoC说明', '脚本风格', '模式', '模式中文', '簇/节点', 'min_freq(kHz)', 'max_freq(kHz)', 'hispeed(kHz)'])
    w.writerows(rows)

shutil.copy2(os.path.join(SRC, 'soc_cpu_configs.json'), os.path.join(DSTROOT, 'soc_cpu_configs.json'))

L = []
A = L.append
A('# Scene 全部 SoC 的 CPU 性能配置（按芯片分目录）')
A('')
A('来源：Scene 开源基线 vtools 4.7.3 assets/powercfg/（9.2.11 与 N1 的 APK 内已无 per-SoC 脚本）。')
A('每颗芯片 = 2 套风格（active 激进 / conservative 保守）× 4 个模式（省电 / 均衡 / 性能 / 极速）。')
A('')
A('目录说明：配置脚本/<芯片>/ 内是原样脚本 + CPU_CONFIG.md（该芯片每个模式的全部 CPU 行）；')
A('表格数据：全SoC-CPU配置.csv（每行一个簇）、soc_cpu_configs.json（完整结构）。')
A('')
A('## 一、全部芯片的档位上限（active 脚本，单位 kHz）')
A('')
A('| 芯片 | SoC | 省电 max | 均衡 max | 性能 max | 极速 max |')
A('|---|---|---|---|---|---|')
for plat, e in sorted(DATA['platforms'].items()):
    if plat == 'powercfg-template':
        continue
    cells = []
    for mode, _ in MODES:
        cl = e['profiles'].get('active', {}).get(mode, {}).get('clusters', {})
        vals = [str(v.get('max')) for k, v in sorted(cl.items()) if v.get('max')]
        cells.append(' / '.join(vals) or '—')
    A('| %s | %s | %s | %s | %s | %s |' % (LABEL.get(plat, plat), e['chip'], cells[0], cells[1], cells[2], cells[3]))
A('')
A('## 二、每颗芯片怎么读')
A('')
A('1. 配置脚本/<芯片>/active.sh、conservative.sh：4 个模式的全部动作。CPU 部分是 set_cpu_freq（每簇 min/max）')
A('   + set_hispeed_freq（schedutil 起跳点）+ sched_config/sched_limit（迁移门限与升降频速度）+ cpuset（分组绑核）。')
A('2. 配置脚本/<芯片>/powercfg-base.sh：init 基线（governor、core_ctl、boost、cpuset 默认值），只跑一次。')
A('3. 配置脚本/<芯片>/CPU_CONFIG.md：把上面两件事按模式摊平成可读清单，含「函数参数 → sysfs 节点」的对应表。')
A('')
A('## 三、移植时必知')
A('')
A('- 频率档位不写死：脚本只写 min/max 的 kHz，实际档位来自内核 scaling_available_frequencies，写不存在的值无效。')
A('- 设备专属节点换平台会消失：/sys/module/msm_performance/...（高通）、cpu4/core_ctl/*（高通 core_ctl）、')
A('  /proc/ppm/policy/hard_userlimit_*（MTK），脚本里对应调用是「文件不存在就跳过」，不会报错也不会生效。')
A('')
open(os.path.join(DSTROOT, '总览.md'), 'w', encoding='utf-8').write('\n'.join(L))

zpath = '/storage/emulated/0/Download/Scene全SoC-CPU配置.zip'
if os.path.exists(zpath):
    os.remove(zpath)
with zipfile.ZipFile(zpath, 'w', zipfile.ZIP_DEFLATED) as z:
    for root, dirs, files in os.walk(DSTROOT):
        for f in files:
            full = os.path.join(root, f)
            z.write(full, os.path.relpath(full, os.path.dirname(DSTROOT)))

print('目录:', DSTROOT)
tot = sum(len(fs) for _, _, fs in os.walk(DSTROOT))
print('文件数:', tot, '| CSV 行数:', len(rows), '| zip 大小:', os.path.getsize(zpath))
