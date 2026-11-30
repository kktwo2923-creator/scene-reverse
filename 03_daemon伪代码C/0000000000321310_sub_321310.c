// sub_321310 at 0x321310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321310()
{
    stack_20 = x30;
    stack_8 = x29;
    while (true) {
        x27 = *(void*)(x0);
        x2 = x0 + 0xf0;
        x3 = *(void*)(x2);
        __asm("lsr x4, x3, #0x20");
        if (w3 >= w4) {
            goto label_321394;
        } else {
            if (((w3 >> 31) & 1) != 0) {
                goto label_3213a4;
            } else {
                x5 = x3 + 1;
                __asm("sxtw x4, w4");
                x4 = x5 | (x4 << 32);
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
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
                    x27 = x3;
                    __asm("casal x27, x4, [x2]");
                    __asm("cset x5, eq");
                }
                if (((w5 >> 0) & 1) != 0) break;
                continue;
            }
        }
    }
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_321394:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3213a4:
    sub_365130("", 0x1a);
    __halt(); /* stops here */
}

