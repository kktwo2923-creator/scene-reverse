// sub_345980 at 0x345980, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345980()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_1c = w3;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            w3 = stack_1c;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_30 = x1;
    stack_38 = w2;
    stack_3c = w3;
    while (true) {
        x27 = *(void*)(x0);
        x4 = x0 + 0x190;
        w5 = *(void*)(x4);
        x6 = x0 + 0x194;
        w6 = *(void*)(x6);
        x7 = x6 - x5;
        __asm("ubfx x7, x7, #0x1, #0x1f");
        x7 += x5;
        x6 -= x7;
        if (w6 != 0) {
            if (w6 > 0x80 /* unsigned */) {
                continue;
            } else {
                x7 = xzr;
                while (true) {
                    if (w7 < w6 /* unsigned */) {
                        x27 = *(void*)(x1);
                        x8 = x0 + 0x198;
                        x9 = x7 + x5;
                        x9 &= 0xff;
                        x8 = *(void*)(x8 + (x9 << 3));
                        x9 = x7 + x2;
                        x9 &= 0xff;
                        *(void*)(x1 + (x9 << 3)) = x8;
                        x7 += 1;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                x7 = x6 + x5;
                w8 = *(uint64_t*)0x6e55b0;
                if (((w8 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x4]");
                        if (w27 != w5) {
                            break;
                        } else {
                            __asm("stlxr w27, w7, [x4]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x8, eq");
                } else {
                    __asm("sxtw x27, w5");
                    __asm("casal w27, w7, [x4]");
                    __asm("cset x8, eq");
                }
                if (((w8 >> 0) & 1) == 0) {
                    continue;
                } else {
                    goto label_345af4;
                }
            }
        } else {
            if (((w3 >> 0) & 1) == 0) {
                goto label_345b14;
            } else {
                x4 = *(void*)(x0 + 0x998);
                if (x4 == 0) {
                    goto label_345b14;
                } else {
                    w5 = *(void*)(x0 + 4);
                    if (w5 == 1) {
                        x5 = *(void*)(x0 + 0x30);
                        if (x5 != 0) {
                            stack_10 = x4;
                            x5 = *(void*)(x5 + 0xb8);
                            if (x5 == 0) {
label_345a14:
                                x0 = 3;
                                sub_36c560(w0);
                                x0 = stack_28;
                                x1 = stack_30;
                                w2 = stack_38;
                                w3 = stack_3c;
                                x4 = stack_10;
                            } else {
                                x5 += 0x90;
                                w5 = *(void*)(x5);
                                x5 &= -0x1001;
                                if (w5 != 3) {
                                    goto label_345a14;
                                }
                            }
                        }
                    }
                    x5 = x0 + 0x998;
                    w6 = *(uint64_t*)0x6e55b0;
                    if (((w6 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x27, [x5]");
                            if (x27 != x4) {
                                break;
                            } else {
                                __asm("stlxr w27, xzr, [x5]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x6, eq");
                    } else {
                        x27 = x4;
                        __asm("casal x27, xzr, [x5]");
                        __asm("cset x6, eq");
                    }
                    if (((w6 >> 0) & 1) != 0) break;
                    continue;
                }
            }
        }
    }
    x27 = *(void*)(x1);
    x2 &= 0xff;
    *(void*)(x1 + (x2 << 3)) = x4;
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    x0 = x6;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_345b14:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

