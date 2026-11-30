// sub_31dd40 at 0x31dd40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31dd40(int64_t x0)
{
    x27 = *(void*)(x0);
    x1 = x0 + 0x3f;
    w2 = *(void*)(x1);
    __asm("ubfx x2, x2, #0x0, #0x8");
    if (w2 != 0) {
        if (w2 != 2) {
            x0 = xzr;
            return x0;
        } else {
            x2 = x1;
label_31ddb0:
            x1 = x2 & -4;
            __asm("ubfiz x2, x2, #0x3, #0x2");
            x3 = 4;
            __asm("lsl x3, x3, x2");
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w4, [x1]");
                    x5 = x4 | x3;
                    __asm("stlxr w27, w5, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldsetal w3, w4, [x1]");
            }
            w1 = w4;
            __asm("lsr x1, x1, x2");
            __asm("ubfx x1, x1, #0x0, #0x8");
            __asm("cset x0, eq");
            return x0;
        }
    } else {
        x2 = x1;
        x3 = x1 & -4;
        __asm("ubfiz x1, x1, #0x3, #0x2");
        x4 = 2;
        __asm("lsl x4, x4, x1");
        w5 = *(uint64_t*)0x6e55b0;
        if (((w5 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w5, [x3]");
                x6 = x5 | x4;
                __asm("stlxr w27, w6, [x3]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldsetal w4, w5, [x3]");
        }
        w3 = w5;
        __asm("lsr x1, x3, x1");
        __asm("ubfx x1, x1, #0x0, #0x8");
        if (w1 != 0) {
            goto label_31ddb0;
        } else {
            x0 = 1;
            return x0;
        }
    }
}

