// sub_35d100 at 0x35d100, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35d100(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x3 = *(void*)(x0 + 0x20);
    stack_28 = x3;
    while (true) {
label_35d118:
        x4 = *(void*)(x3);
        x5 += 0x5c1;
        if (x4 == x5) {
            sub_36ccf0();
            x0 = stack_58;
            x3 = stack_28;
            x5 += 0x5c1;
            continue;
        }
    }
    x3 = *(void*)(x0 + 8);
    __asm("lsr x3, x3, #0x3");
    x3 += 0x3f;
    __asm("lsr x3, x3, #0x6");
    __asm("lsl x0, x3, #0x3");
    x2 += 0xba8;
    x0 = sub_30e2d0(x0, 8);
    stack_20 = x0;
    x3 = &sub_35d200;
    stack_30 = x3;
    x3 = stack_58;
    stack_38[0] = x3; stack_38[1] = x0;
    x3 = sp + 0x30;
    sub_3699f0(x0, x1, x2, x3);
    x0 = stack_20;
    x3 = stack_28;
    *(void*)(x3) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    if (x4 != 0) {
        x0 = x4;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(uint64_t*)0x6e65b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x27, [x3]");
                if (x27 != xzr) {
                    break;
                } else {
                    __asm("stlxr w27, x5, [x3]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            x27 = xzr;
            __asm("casal x27, x5, [x3]");
            __asm("cset x4, eq");
        }
        if (((w4 >> 0) & 1) == 0) {
            goto label_35d118;
        } else {
            goto label_35d16c;
        }
    }
}

