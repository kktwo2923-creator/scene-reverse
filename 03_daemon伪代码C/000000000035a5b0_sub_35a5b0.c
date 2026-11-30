// sub_35a5b0 at 0x35a5b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a5b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35a6d4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_35a6bc:
    *(void*)(x0 + (x2 << 3)) = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x27 = *(void*)(x2);
    x9 = x2 + 0x198;
    x10 = -0x5555555555555555;
    __asm("umulh x11, x3, x10");
    x12 = x11 & -2;
    x11 = x12 + ((uint64_t)x11 >> 1);
    x11 = x3 - x11;
    x11 = x9 + (x11 << 2);
    w12 = *(void*)(x11);
    if (w12 == 0) {
        w12 = *(uint64_t*)0x6e65b0;
        if (((w12 >> 0) & 1) == 0) {
            x12 = 1;
            while (true) {
                __asm("ldaxr w27, [x11]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w12, [x11]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x13, eq");
        } else {
            x12 = 1;
            w27 = wzr;
            __asm("casal w27, w12, [x11]");
            __asm("cset x13, eq");
        }
        if (((w13 >> 0) & 1) != 0) {
            x11 = x2 + 0x1a8;
            xzr = x3 + 1;
            x12 = 4;
            __asm("csinc x12, x12, x3, eq");
            x14 = x12 & 1;
            *(void*)(x11 + (x14 << 3)) = xzr;
            __asm("umulh x10, x12, x10");
            x11 = x10 & -2;
            x10 = x11 + ((uint64_t)x10 >> 1);
            x10 = x12 - x10;
            x9 += (x10 << 2);
            *(void*)(x9) = wzr;
        }
        if (((w13 >> 0) & 1) != 0) {
            x27 = *(void*)(x0);
            x9 = x0 + 0x328;
            x10 = x1 & 1;
            x9 += (x10 << 4);
            x8 = xzr;
            x0 = sub_35bf40(x0, x1, xzr, *(void*)(x9), *(void*)(x2 + 0x98), -1, 4, *(void*)(x2 + 0xba));
            if (x0 != 0) {
                x0 += 0x328;
                x1 &= 1;
                x0 += (x1 << 4);
                if (x2 >= 2 /* unsigned */) {
                    sub_36bea0();
                    goto label_35a6d4;
                } else {
                    goto label_35a6bc;
                }
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

