#!/usr/bin/env python3
"""解析 Go 1.20+ pclntab，导出函数名/入口/文件表。

用法: python3 go_pclntab.py <elf_or_bin> <out.md>
"""
import struct
import sys

path = sys.argv[1]
out = sys.argv[2]
data = open(path, "rb").read()

MAGICS = (b"\xf0\xff\xff\xff\x00\x00", b"\xf1\xff\xff\xff\x00\x00")
off = -1
for m in MAGICS:
    i = data.find(m)
    if i >= 0:
        off = i
        break
if off < 0:
    sys.exit("pclntab magic not found")

p = off
magic = struct.unpack_from("<I", data, p)[0]
p += 4
pad1, pad2, minLC, ptrSize = struct.unpack_from("<BBBB", data, p)
p += 4
if ptrSize not in (4, 8):
    sys.exit(f"unexpected ptrSize {ptrSize}")

def read_int():
    global p
    if ptrSize == 8:
        v = struct.unpack_from("<q", data, p)[0]
        p += 8
    else:
        v = struct.unpack_from("<i", data, p)[0]
        p += 4
    return v

def read_uint():
    global p
    if ptrSize == 8:
        v = struct.unpack_from("<Q", data, p)[0]
        p += 8
    else:
        v = struct.unpack_from("<I", data, p)[0]
        p += 4
    return v

nfunc = read_int()
nfiles = read_uint()
textStart = read_uint()
funcnameOffset = read_uint()
cuOffset = read_uint()
filetabOffset = read_uint()
pctabOffset = read_uint()
pclnOffset = read_uint()

print(f"magic={magic:#x} ptr={ptrSize} nfunc={nfunc} nfiles={nfiles} textStart={textStart:#x}")
base = off + pclnOffset  # _func 区域起点（相对 pclntab 起始的 pclnOffset）
funcname_base = off + funcnameOffset
filetab_base = off + filetabOffset

def cstr(addr):
    end = data.find(b"\x00", addr)
    return data[addr:end].decode("utf-8", "replace")

funcs = []
# functab: nfunc+1 entries (entryoff, funcoff)
for i in range(nfunc):
    ent_off, fun_off = struct.unpack_from("<II", data, base + i * 8)
    fptr = base + fun_off
    entry_off = struct.unpack_from("<I", data, fptr)[0]
    name_off = struct.unpack_from("<i", data, fptr + 4)[0]
    name = cstr(funcname_base + name_off)
    funcs.append((name, textStart + entry_off))

files = []
for i in range(nfiles):
    foff = struct.unpack_from("<i", data, filetab_base + i * 4)[0]
    files.append(cstr(filetab_base + foff))

with open(out, "w", encoding="utf-8") as f:
    f.write(f"# Go pclntab 导出\n\n- magic: {magic:#x}\n- functions: {nfunc}\n- files: {nfiles}\n"
            f"- textStart: {textStart:#x}\n- pclntab offset: {off:#x}\n\n## 函数\n\n")
    for name, addr in sorted(funcs, key=lambda x: x[1]):
        f.write(f"- `{addr:#x}` `{name}`\n")
    f.write("\n## 文件表\n\n")
    for name in files:
        f.write(f"- `{name}`\n")

print(f"wrote {out}: {len(funcs)} funcs, {len(files)} files")
