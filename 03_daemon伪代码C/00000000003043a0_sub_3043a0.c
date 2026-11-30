// sub_3043a0 at 0x3043a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3043a0(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 0x119);
    if (((w3 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0);
        x4 = *(void*)(x3);
        if (x1 <= x4 /* unsigned */) {
label_3043e4:
            x4 = x1 + 0x400;
            x5 = x1 - 0x8000;
            *(void*)(x3)[0] = x5; *(void*)(x3)[1] = x4;
            *(void*)(x0 + 0x121) = wzr;
            if (((w2 >> 0) & 1) == 0) {
                x2 = *(uint64_t*)0x6a6a18;
                if (x2 != 0) {
                    stack_48 = x0;
                    stack_50 = x1;
                    stack_20[0] = xzr; stack_20[1] = xzr;
                    x0 = *(uint64_t*)0x6a6a18;
                    x1 = sp + 0x20;
                    stack_8[0] = x0; stack_8[1] = x1;
                    sub_36b920(x0, x1, x2, x3);
                    x0 = stack_20;
                    if (x0 == 0) {
label_304468:
                        x1 = stack_30;
                    } else {
                        x1 = stack_50;
                        if (x1 <= x0 /* unsigned */) {
                            goto label_304468;
                        } else {
                            x2 = stack_28;
                            if (x1 > x2 /* unsigned */) {
                                goto label_304468;
                            } else {
                                x1 = stack_30;
                                *(void*)(x1) = x0;
                                x0 = stack_28;
                                *(void*)(x1 + 8) = x0;
                                x0 = 1;
                                x2 = stack_48;
                                *(void*)(x2 + 0x121) = w0;
                            }
                        }
                    }
                    x3 = x1;
                }
            }
            x0 = *(void*)(x3);
            x0 += 0x3a0;
            *(void*)(x3 + 16)[0] = x0; *(void*)(x3 + 16)[1] = x0;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = *(void*)(x3 + 8);
            if (x1 > x4 /* unsigned */) {
                goto label_3043e4;
            } else {
                w4 = *(void*)(x0 + 0x121);
                if (((w4 >> 0) & 1) == 0) {
                    goto label_3043e4;
                } else {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

