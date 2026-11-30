// sub_34e6b0 at 0x34e6b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34e6b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34e7dc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x5 = *(void*)(x2)[0]; x6 = *(void*)(x2)[1];
    x2 = *(void*)(x2 + 16)[0]; x7 = *(void*)(x2 + 16)[1];
    x8 = *(void*)(x1);
    x9 = x0;
    x10 = xzr;
    while (true) {
label_34e6e4:
        if (x10 >= x8 /* unsigned */) {
            break;
        } else {
            x11 = *(void*)(x1 + 8);
            x11 += ((uint64_t)x10 >> 3);
            w11 = *(void*)(x11);
            while (true) {
label_34e6f8:
                __asm("ubfx x12, x11, #0x0, #0x8");
                if (w12 == 0) {
                    goto label_34e6e0;
                } else {
                    __asm("rbit w12, w11");
                    __asm("clz w12, w12");
                    x13 = x11 - 1;
                    x12 += x10;
                    x11 &= x13;
                    x13 = x9 + (x12 << 3);
                    while (true) {
                        x14 = *(void*)(x9 + (x12 << 3));
                        if (x3 == 0) {
label_34e738:
                            if (x14 < x5 /* unsigned */) {
                                goto label_34e6f8;
                            } else {
                                if (x14 >= x6 /* unsigned */) {
                                    goto label_34e6f8;
                                } else {
                                    if (x0 >= x7 /* unsigned */) {
                                        goto label_34e794;
                                    } else {
                                        x15 = x14 + x2;
                                        w16 = *(uint64_t*)0x6e55b0;
                                        if (((w16 >> 0) & 1) == 0) {
                                            while (true) {
                                                __asm("ldaxr x27, [x13]");
                                                if (x27 != x14) {
                                                    break;
                                                } else {
                                                    __asm("stlxr w27, x15, [x13]");
                                                    if (x27 == 0) break;
                                                    continue;
                                                }
                                                break;
                                            }
                                            __asm("cset x16, eq");
                                        } else {
                                            x27 = x14;
                                            __asm("casal x27, x15, [x13]");
                                            __asm("cset x16, eq");
                                        }
                                        if (((w16 >> 0) & 1) == 0) {
                                            continue;
                                        } else {
                                            goto label_34e790;
                                        }
                                        break;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        } else {
                            x15 = x14 - 1;
                            if (x15 >= 0xfff /* unsigned */) {
                                goto label_34e738;
                            } else {
                                x15 = *(uint64_t*)0x6e60d0;
                                if (w15 != 0) {
                                    goto label_34e7ac;
                                } else {
                                    goto label_34e738;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                }
                break;
            }
            goto label_34e6e4;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_34e6e0:
    x10 += 8;
    goto label_34e6e4;
label_34e790:
    goto label_34e6f8;
label_34e794:
    x13 = x14 + x2;
    *(void*)(x9 + (x12 << 3)) = x13;
    goto label_34e6f8;
label_34e7ac:
    x2 = *(void*)(x28 + 0x30);
    x5 = 2;
    sub_352000(x4, *(void*)(x3 + 4), x2, x3, x4, w5);
    sub_365130("", 0x1e);
    goto label_34e7dc;
}

