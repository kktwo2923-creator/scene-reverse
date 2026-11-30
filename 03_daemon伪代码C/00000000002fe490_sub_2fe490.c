// sub_2fe490 at 0x2fe490, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fe490()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fe810:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 2);
    x4 = x3;
    __asm("lsl x5, x3, #0x3");
    x3 = x5 - x3;
    __asm("ubfx x3, x3, #0x3, #0xd");
    w5 = *(void*)(x0);
    w6 = *(void*)(x0 + 4);
    x5 += x6;
    x3 -= x5;
    x3 += x3;
    x3 += (x3 << 2);
    __asm("ubfx x3, x3, #0x0, #0x10");
    if (w3 < w4 /* unsigned */) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        stack_70 = x1;
        stack_78 = x2;
        stack_20[0] = xzr; stack_20[1] = xzr;
        x3 = xzr;
        while (true) {
            x4 = *(void*)(x0 + 0x18);
            if (x3 > x4 /* unsigned */) {
                break;
            } else {
                stack_38 = x3;
                x4 = *(void*)(x1 + 0x50);
                x5 = *(void*)(x0 + 16);
                x4 *= x3;
                stack_50 = x4;
                x4 = *(void*)(x4);
                __asm("mvn x4, x4");
                x4 &= -0x7f7f7f7f7f7f7f80;
                while (true) {
                    if (x4 == 0) {
                        break;
                    } else {
                        x5 = x4 - 1;
                        x6 = *(void*)(x1 + 0x58);
                        x7 = stack_50;
                        __asm("rbit x8, x4");
                        __asm("clz x8, x8");
                        __asm("lsr x8, x8, #0x3");
                        x6 = x8 * x6;
                        x6 += 8;
                        x4 = x5 & x4;
                        stack_30 = x4;
                        x5 = x7 + x6;
                        w8 = *(void*)(x1 + 0x68);
                        if (((w8 >> 2) & 1) != 0) {
                            x5 = *(void*)(x7 + x6);
                        }
                        stack_40 = x5;
                        x2 = *(void*)(x1 + 0x30);
                        x26 = *(void*)(x2 + 0x18);
                        x0 = x5;
                        x0 = (*x2)(x0, x0, *(void*)(x26));
                        if (((w0 >> 0) & 1) != 0) {
                            x2 = stack_70;
                            x26 = *(void*)(x2 + 0x48);
                            x3 = stack_78;
                            x0 = (*x2)(stack_40, *(void*)(x3 + 8), *(void*)(x26));
                            x2 = stack_68;
                            x3 = *(void*)(x2 + 0x18);
                            x4 = x3 & ((uint64_t)x0 >> 7);
                            x5 = stack_38;
                            x6 = stack_70;
                            x0 = xzr;
                            while (true) {
                                if (x5 == x4) {
                                    break;
                                } else {
                                    x7 = *(void*)(x6 + 0x50);
                                    x8 = *(void*)(x2 + 16);
                                    x7 *= x4;
                                    x7 = *(void*)(x7);
                                    if ((x7 & -0x7f7f7f7f7f7f7f80) == 0) {
                                        x8 = sp + 0x20;
                                        x11 = 1;
label_2fe604:
                                        x7 = x0 + x4;
                                        x7 += 1;
                                        x4 = x7 & x3;
                                        x0 += 1;
                                        continue;
                                    } else {
                                        __asm("lsr x7, x4, #0x5");
                                        if (x7 >= 4 /* unsigned */) {
                                            goto label_2fe808;
                                        } else {
                                            x8 = sp + 0x20;
                                            w9 = *(void*)(x8 + (x7 << 2));
                                            x10 = x4 & 0x1f;
                                            x11 = 1;
                                            __asm("lsl x10, x11, x10");
                                            x9 |= x10;
                                            *(void*)(x8 + (x7 << 2)) = w9;
                                            goto label_2fe604;
                                        }
                                    }
                                }
                            }
label_2fe53c:
                            x0 = x2;
                            x1 = x6;
                            x2 = stack_78;
                            x3 = x5;
                            x4 = stack_30;
                            continue;
                        } else {
                            x2 = stack_68;
                            x5 = stack_38;
                            x6 = stack_70;
                            goto label_2fe53c;
                        }
                    }
                }
                x4 = stack_50;
                x4 = *(void*)(x4);
                __asm("mvn x5, x4, lsl #6");
                x4 = x5 & x4;
                if ((x4 & -0x7f7f7f7f7f7f7f80) == 0) {
                    x5 = sp + 0x20;
                    x8 = 1;
label_2fe504:
                    x3 += 1;
                    continue;
                } else {
                    __asm("lsr x4, x3, #0x5");
                    if (x4 >= 4 /* unsigned */) {
                        goto label_2fe804;
                    } else {
                        x5 = sp + 0x20;
                        w6 = *(void*)(x5 + (x4 << 2));
                        x7 = x3 & 0x1f;
                        x8 = 1;
                        __asm("lsl x7, x8, x7");
                        x6 |= x7;
                        *(void*)(x5 + (x4 << 2)) = w6;
                        goto label_2fe504;
                    }
                }
            }
        }
        x2 = xzr;
        x3 = xzr;
        while (true) {
            if (x2 > x4 /* unsigned */) {
                break;
            } else {
                __asm("lsr x5, x2, #0x5");
                if (x5 >= 4 /* unsigned */) {
                    goto label_2fe800;
                } else {
                    x6 = sp + 0x20;
                    w5 = *(void*)(x6 + (x5 << 2));
                    x7 = x2 & 0x1f;
                    __asm("lsr x5, x5, x7");
                    if (((w5 >> 0) & 1) == 0) {
                        x5 = *(void*)(x1 + 0x50);
                        x7 = *(void*)(x0 + 16);
                        x5 *= x2;
                        x5 = *(void*)(x5);
                        x5 &= -0x7f7f7f7f7f7f7f80;
                        __asm("fmov d0, x5");
                        __asm("cnt v0.8b, v0.8b");
                        __asm("uaddlv h0, v0.8b");
                        __asm("fmov x5, d0");
                        x3 += x5;
                    }
                    x2 += 1;
                    continue;
                }
            }
        }
        x2 = x3 + x3;
        x2 += (x2 << 2);
        w3 = *(void*)(x0 + 2);
        if (x3 > x2) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = xzr;
            while (true) {
                x3 = *(void*)(x0 + 0x18);
                if (x2 > x3 /* unsigned */) {
                    break;
                } else {
                    __asm("lsr x3, x2, #0x5");
                    if (x3 >= 4 /* unsigned */) {
                        goto label_2fe7fc;
                    } else {
                        x4 = sp + 0x20;
                        w3 = *(void*)(x4 + (x3 << 2));
                        x5 = x2 & 0x1f;
                        __asm("lsr x3, x3, x5");
                        if (((w3 >> 0) & 1) == 0) {
                            x3 = *(void*)(x1 + 0x50);
                            x5 = *(void*)(x0 + 16);
                            x3 *= x2;
                            stack_48 = x3;
                            x3 = *(void*)(x3);
                            x3 &= -0x7f7f7f7f7f7f7f80;
                            while (true) {
                                if (x3 != 0) {
                                    x5 = x3 - 1;
                                    x6 = stack_48;
                                    __asm("rbit x7, x3");
                                    __asm("clz x7, x7");
                                    x6 += ((uint64_t)x7 >> 3);
                                    x7 = -0x80;
                                    *(void*)(x6) = w7;
                                    w6 = *(void*)(x0 + 4);
                                    x6 += 1;
                                    *(void*)(x0 + 4) = w6;
                                    x3 = x5 & x3;
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                        }
                        x2 += 1;
                        continue;
                    }
                }
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_2fe7fc:
    sub_36bea0();
label_2fe800:
    sub_36bea0();
label_2fe804:
    sub_36bea0();
label_2fe808:
    sub_36bea0();
    goto label_2fe810;
}

