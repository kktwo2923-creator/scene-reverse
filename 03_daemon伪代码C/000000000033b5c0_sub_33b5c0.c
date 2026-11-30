// sub_33b5c0 at 0x33b5c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b5c0(int64_t x0)
{
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = w0;
    x1 = xzr;
    while (true) {
        stack_17 = w1;
        x2 += 0x848;
        x3 = *(uint64_t*)0x6e6848;
        if (x3 == 1) {
            sub_36ccf0();
            w0 = stack_17;
label_33b5d8:
            x1 = x0;
            w0 = stack_28;
            continue;
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    if (x3 == 0) {
        if (((w0 >> 0) & 1) == 0) {
            if (((w1 >> 0) & 1) == 0) {
                w1 = *(uint64_t*)0x6e65b0;
                if (((w1 >> 0) & 1) == 0) {
                    x1 = 1;
                    x2 += 0x624;
                    while (true) {
                        __asm("ldaxr w3, [x2]");
                        x3 += x1;
                        __asm("stlxr w27, w3, [x2]");
                        if (x27 == 0) break;
                    }
                } else {
                    x1 = 1;
                    x2 += 0x624;
                    __asm("ldaddal w1, w3, [x2]");
                    x3 += x1;
                }
            }
            x0 = 1;
            sub_36c560(w0);
            x0 = 1;
            goto label_33b5d8;
        }
    }
    w4 = *(uint64_t*)0x6e65b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = 1;
        while (true) {
            __asm("ldaxr x27, [x2]");
            if (x27 != x3) {
                break;
            } else {
                __asm("stlxr w27, x4, [x2]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        x4 = 1;
        x27 = x3;
        __asm("casal x27, x4, [x2]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
        sub_36ccf0();
        w0 = stack_17;
        goto label_33b5d8;
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

