// sub_3457f0 at 0x3457f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3457f0(int64_t x0)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_10[0] = xzr; stack_10[1] = xzr;
    stack_20 = wzr;
    x3 = *(void*)(x0 + 0x998);
    if (x3 != 0) {
        x4 = x0 + 0x998;
        w5 = *(uint64_t*)0x6e55b0;
        if (((w5 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x27, [x4]");
                if (x27 != x3) {
                    break;
                } else {
                    __asm("stlxr w27, xzr, [x4]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x5, eq");
        } else {
            x27 = x3;
            __asm("casal x27, xzr, [x4]");
            __asm("cset x5, eq");
        }
        if (((w5 >> 0) & 1) != 0) {
            *(void*)(x3 + 0xa0) = xzr;
            x4 = stack_18;
            if (x4 == 0) {
                x4 = x3;
                stack_10 = x3;
                x5 = x4;
            } else {
                x5 = x3;
                *(void*)(x4 + 0xa0) = x3;
            }
            stack_18 = x5;
            x3 = stack_20;
            x3 += 1;
            stack_20 = w3;
        }
    }
    while (true) {
        x3 = x0 + 0x190;
        w4 = *(void*)(x3);
        w5 = *(void*)(x0 + 0x194);
        x6 = x5 - x4;
        if (w6 == 0) {
            goto label_3458f0;
        } else {
            if (w6 > 0x100 /* unsigned */) {
                continue;
            } else {
                w7 = *(uint64_t*)0x6e55b0;
                if (((w7 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x3]");
                        if (w27 != w4) {
                            break;
                        } else {
                            __asm("stlxr w27, w5, [x3]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x7, eq");
                } else {
                    __asm("sxtw x27, w4");
                    __asm("casal w27, w5, [x3]");
                    __asm("cset x7, eq");
                }
                if (((w7 >> 0) & 1) != 0) break;
                continue;
            }
        }
    }
    x1 = xzr;
    while (true) {
        if (w1 >= w6 /* unsigned */) {
            break;
        } else {
            x3 = x0 + 0x198;
            x5 = x1 + x4;
            x5 &= 0xff;
            x3 = *(void*)(x3 + (x5 << 3));
            *(void*)(x3 + 0xa0) = xzr;
            x5 = stack_18;
            if (x5 == 0) {
                x5 = x3;
                stack_10 = x3;
                x7 = x5;
            } else {
                x7 = x3;
                *(void*)(x5 + 0xa0) = x3;
            }
            stack_18 = x7;
            x3 = stack_20;
            x3 += 1;
            stack_20 = w3;
            x1 += 1;
            continue;
        }
        break;
    }
    x0 = stack_10[0]; x1 = stack_10[1];
    x2 = stack_20;
    return x0;
label_3458f0:
    x0 = stack_10[0]; x1 = stack_10[1];
    x2 = stack_20;
    return x0;
}

