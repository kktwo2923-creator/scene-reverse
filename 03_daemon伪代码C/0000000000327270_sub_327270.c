// sub_327270 at 0x327270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_327384:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x3 = xzr;
    while (true) {
label_32729c:
        if (x2 == 0) {
            break;
        } else {
            x27 = *(void*)(x0);
            x27 = x0 + 0x10000;
            x4 = *(void*)(x27 + 0x218);
            x27 = *(void*)(x4);
            __asm("lsr x5, x1, #0x1a");
            if (x5 >= 0x400000 /* unsigned */) {
                goto label_327378;
            } else {
                x4 = *(void*)(x4 + (x5 << 3));
                x27 = *(void*)(x4);
                x5 = 0x11008;
                x4 += x5;
                x5 = *(void*)(x4);
                x6 = x1 & 0x3ffffff;
                x7 = x6 + (x2 << 13);
                __asm("cset x8, hi");
                x3 = x8 | x3;
                x8 = 0x4000000;
                if (x7 > x8 /* unsigned */) {
                    x7 = 0x4000000;
                }
                while (true) {
                    if (x7 <= x5 /* unsigned */) {
                        goto label_327290;
                    } else {
                        w8 = *(uint64_t*)0x6e65b0;
                        if (((w8 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr x27, [x4]");
                                if (x27 != x5) {
                                    break;
                                } else {
                                    __asm("stlxr w27, x7, [x4]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x8, eq");
                        } else {
                            x27 = x5;
                            __asm("casal x27, x7, [x4]");
                            __asm("cset x8, eq");
                        }
                        if (((w8 >> 0) & 1) != 0) {
                            goto label_327290;
                        } else {
                            x5 = *(void*)(x4);
                            if (x5 > x7 /* unsigned */) {
                                continue;
                            } else {
                                if (x5 <= x6 /* unsigned */) {
                                    continue;
                                } else {
                                    goto label_327354;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
            }
        }
        break;
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_327290:
    x4 = x7 - x6;
    x1 = x4 + x1;
    x2 -= ((uint64_t)x4 >> 13);
    goto label_32729c;
    sub_365130("", 0x33);
label_327378:
    sub_36bea0(0x400000);
    goto label_327384;
}

