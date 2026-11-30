// sub_31a2a0 at 0x31a2a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a2a0()
{
    x2 = xzr;
    while (true) {
        x3 = *(void*)(x0);
        __asm("lsr x4, x3, #0x3d");
        __asm("ubfx x5, x4, #0x0, #0x8");
        if (w5 == 0) {
            goto label_31a338;
        } else {
            x2 = x1 & -0x2000000000000000;
            x5 = x3 & 0x1fffffffffffffff;
            x2 = x5 | x2;
            x5 = x1 - x2;
            __asm("csel x2, x5, xzr, ge");
            if (x2 == 0) {
                goto label_31a32c;
            } else {
                x5 = x1 & 0x1fffffffffffffff;
                x5 |= (x4 << 61);
                w6 = *(uint64_t*)0x6e65b0;
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x27, [x0]");
                        if (x27 != x3) {
                            break;
                        } else {
                            __asm("stlxr w27, x5, [x0]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    x27 = x3;
                    __asm("casal x27, x5, [x0]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) != 0) break;
                continue;
            }
        }
    }
    x0 = x4;
    x1 = x2;
    return x0;
label_31a32c:
    x0 = xzr;
    x1 = xzr;
    return x0;
label_31a338:
    x0 = xzr;
    x1 = x2;
    return x0;
}

