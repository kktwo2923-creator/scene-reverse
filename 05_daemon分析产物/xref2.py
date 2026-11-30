#!/usr/bin/env python3
"""扩展 xref：解析 adrp/add/ldr 与 movz/movk 常量，把 rodata 字符串映射到代码。"""
import sys, bisect
from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

binpath, outpath = sys.argv[1], sys.argv[2]
data = open(binpath, "rb").read()
TEXT_OFF, TEXT_ADDR, TEXT_SIZE = 0x2f0680, 0x2f1680, 0x2d9ac0
RO_SIZE = 0x2f0680
text = data[TEXT_OFF:TEXT_OFF+TEXT_SIZE]
ro = data[:RO_SIZE]

KEYS = ["exec-shell","daemon-version","activate","features/fas.conf","features/fas_whitelist.conf",
        "features/fas_blacklist.conf","features/fas_fps_offset.conf","features/fas_idle_fps.conf",
        "features/limiter.conf","features/bypass_power.conf","features/refresh_rate.conf",
        "features/cpuset.conf","sched_ext","scx_bpf","gold_first","HeaviestThread","CPU Limiters",
        "Scene FAS","@Api:","ListenTCP","exec-shell","get-kernel-prop","set-kernel-prop"]

md = Cs(CS_ARCH_ARM64, CS_MODE_ARM); md.detail = True
reg_page = {}; reg_const = {}
refs = {}
for insn in md.disasm(text, TEXT_ADDR):
    m = insn.mnemonic
    try:
        ops = insn.operands
        if m == "adrp":
            reg_page[ops[0].reg] = ops[1].imm
        elif m == "movz" and len(ops) == 2:
            reg_const[ops[0].reg] = ops[1].imm
        elif m == "movk" and len(ops) == 3:
            r = ops[0].reg
            shift = 0
            try: shift = ops[2].imm
            except Exception: pass
            reg_const[r] = (reg_const.get(r, 0) & ~(0xffff << shift)) | (ops[1].imm << shift)
        elif m in ("add","ldr") and len(ops) >= 3:
            base = ops[1].reg
            if base in reg_page:
                tgt = reg_page[base] + ops[2].imm
                if 0 <= tgt < RO_SIZE: refs.setdefault(tgt, []).append(insn.address)
        elif m in ("mov","add") and len(ops) == 2:
            if ops[1].reg in reg_const:
                refs.setdefault(reg_const[ops[1].reg], []).append(insn.address)
    except Exception:
        pass

hits = []
for tgt, locs in refs.items():
    if not (0 <= tgt < RO_SIZE - 8): continue
    try: s = ro[tgt:tgt+96].decode("utf-8","replace")
    except Exception: continue
    for k in KEYS:
        if k in s:
            hits.append((k,tgt,s.split("\x00")[0][:100],locs)); break

lines=[f"# daemon xref v2（含 movz/movk）","",f"- refs={len(refs)} hits={len(hits)}",""]
seen=set()
for k,tgt,s,locs in hits:
    for loc in locs[:4]:
        if (k,loc) in seen: continue
        seen.add((k,loc))
        lines.append(f"- `{k}` → ro {tgt:#x} ← text {loc:#x}  `{s}`")
open(outpath,"w",encoding="utf-8").write("\n".join(lines))
print("refs",len(refs),"hits",len(hits))
