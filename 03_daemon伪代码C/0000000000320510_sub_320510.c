// sub_320510 at 0x320510, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320510()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_320740:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_320534:
    stack_38 = x0;
    stack_40 = x1;
    if (x2 == 0) {
        sub_36c7b0();
        x2 = stack_8;
        x1 = stack_40;
    }
    x0 = sub_318ec0(x1, x1, x2);
    if (((w0 >> 0) & 1) == 0) {
        x0 = xzr;
        x1 = stack_18;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = stack_38;
        x27 = *(void*)(x2);
        x3 = x2 + 0xe8;
        stack_20 = x3;
        x4 = *(void*)(x3);
        if (x4 > 0) {
label_32059c:
            x0 += 0x880;
            x0 = sub_30afd0();
            if (x0 == 0) {
                x0 = xzr;
                x1 = stack_18;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x2 = stack_20;
                while (true) {
                    x3 = *(void*)(x2);
                    if (x3 <= 0) {
                        break;
                    } else {
                        x4 = x3 - 1;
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
                    break;
                }
                if (/* Gt */ flags) {
                    x2 = stack_40;
                    x27 = *(void*)(x2);
                    x3 = 1;
                    *(void*)(x2 + 0x1240) = x3;
                    x1 = stack_18;
                    x4 = x2;
label_3206fc:
                    x27 = *(void*)(x4);
                    w2 = *(uint64_t*)0x6e5aa0;
                    if (w2 != 0) {
                        x0 = sub_36bbd0(x0, x1, *(void*)(x4 + 0x1250));
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                    }
                    *(void*)(x4 + 0x1250) = x0;
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x2 = stack_38;
                    0 = *(void*)(x2 + 0x108);
                    __asm("fcmp d0, #0.0");
                    if (0 == 0) {
                        x0 += 0x880;
                        sub_30af20(x0, x0);
                        x0 = xzr;
                        x1 = stack_18;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x3 = *(void*)(x2 + 0xe0);
                        x1 = stack_18;
                        x3 = x1 - x3;
                        if (x3 <= 0) {
                            x4 = stack_40;
label_3206b0:
                            x27 = *(void*)(x4);
                            x2 = 2;
                            *(void*)(x4 + 0x1240) = x2;
                            goto label_3206fc;
                        } else {
                            x4 = stack_40;
                            x27 = *(void*)(x4);
                            __asm("scvtf d0, x3");
                            x3 = 0x1230;
                            x3 = x4 + x3;
                            x3 = *(void*)(x3);
                            __asm("scvtf d1, x3");
                            __asm("fdiv d0, d1, d0");
                            0 = *(void*)(x2 + 0x108);
                            __asm("fcmp d1, d0");
                            if (0 >= 0) {
                                goto label_3206b0;
                            } else {
                                x0 += 0x880;
                                sub_30af20(x0, x0);
                                x0 = xzr;
                                x1 = stack_18;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    }
                }
            }
        } else {
            0 = *(void*)(x2 + 0x108);
            __asm("fcmp d0, #0.0");
            if (0 != 0) {
                goto label_32059c;
            } else {
                x0 = xzr;
                x1 = stack_18;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
    stack_30 = x30;
    stack_8 = x29;
    w3 = *(uint64_t*)0x6e6604;
    if (w3 == 0) {
        sub_365130("", 0x36);
        goto label_320740;
    }
    goto label_320534;
}

