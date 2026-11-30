#!/usr/bin/env python3
"""用 capstone 扫描 .text 中的 adrp/add 引用，把关键字符串映射到引用地址，
再回溯到最近的函数序言，输出功能索引。

用法: python3 xref.py daemon_fixed.bin node.txt out.md
"""
import sys
from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

binpath, keypath, outpath = sys.argv[1], sys.argv[2], sys.argv[3]
data = open(binpath, "rb").read()

TEXT_OFF, TEXT_ADDR, TEXT_SIZE = 0x2f0680, 0x2f1680, 0x2d9ac0
RO_OFF, RO_ADDR, RO_SIZE = 0x0, 0x0, 0x2f0680

text = data[TEXT_OFF:TEXT_OFF + TEXT_SIZE]
ro = data[RO_OFF:RO_OFF + RO_SIZE]

# 收集 .rodata 中的字符串（长度 >= 6 的可打印串）
strings = []
i = 0
while i < len(ro):
    j = i
    while j < len(ro) and 32 <= ro[j] < 127:
        j += 1
    if j - i >= 6:
        strings.append((i, ro[i:j].decode()))
    i = max(j + 1, i + 1)

keys = [l.strip() for l in open(keypath, encoding="utf-8") if l.strip()]
key_hits = []
for addr, s in strings:
    for k in keys:
        if k in s:
            key_hits.append((addr, s, k))
            break

# 反汇编并解析 adrp + add
md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
md.detail = True
reg_page = {}
refs = {}  # target rodata addr -> [text addrs]
prev = {}
for insn in md.disasm(text, TEXT_ADDR):
    m = insn.mnemonic
    if m == "adrp":
        try:
            page = insn.operands[1].imm
            reg_page[insn.operands[0].reg] = page
        except Exception:
            pass
    elif m in ("add", "ldr") and len(insn.operands) >= 3:
        try:
            base = insn.operands[1].reg
            if base in reg_page:
                off = insn.operands[2].imm
                tgt = reg_page[base] + off
                if 0 <= tgt < RO_SIZE:
                    refs.setdefault(tgt, []).append(insn.address)
        except Exception:
            pass
    elif m == "add" and len(insn.operands) == 3:
        pass
    if m in ("stp", "sub", "paciasp", "bti") and insn.address not in prev:
        prev[insn.address] = insn.address

# 目标地址直接检查关键词（Go 字符串常以内容开头，长度前缀在别处）
hits = []
for tgt, locs in refs.items():
    if not (0 <= tgt < RO_SIZE - 8):
        continue
    chunk = ro[tgt:tgt+80]
    try:
        text80 = chunk.decode("utf-8", "replace")
    except Exception:
        continue
    for k in keys:
        if k in text80:
            hits.append((k, tgt, text80.split("\x00")[0][:110], locs))
            break

prologues = []

import bisect

def func_of(addr):
    pos = bisect.bisect_right(prologues, addr) - 1
    return prologues[pos] if pos >= 0 else 0

lines = ["# daemon xref：关键字符串 → 引用点", "",
         f"- 字符串总数: {len(strings)}", f"- 引用目标: {len(refs)}", f"- 命中: {len(hits)}", ""]
seen = set()
for k, tgt, s, locs in hits:
    for loc in locs[:4]:
        key = (k, loc)
        if key in seen:
            continue
        seen.add(key)
        lines.append(f"- `{k}` → ro {tgt:#x} `{s}` ← text {loc:#x}")
lines.append("")
open(outpath, "w", encoding="utf-8").write("\n".join(lines))
print(f"strings={len(strings)} refs={len(refs)} hits={len(hits)} wrote={outpath}")
