// sub_5c821c at 0x5c821c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c821c(int64_t x0, int64_t x1, int64_t x2, int64_t x3, int64_t x4)
{
    stack_e0[0] = x28; stack_e0[1] = x27;
    stack_f0[0] = x26; stack_f0[1] = x25;
    stack_100[0] = x24; stack_100[1] = x23;
    stack_110[0] = x22; stack_110[1] = x21;
    stack_120[0] = x20; stack_120[1] = x19;
    w8 = 0x74;
    x25 += 0x4ec;
    w24 = w0;
    __asm("movi v0.2d, #0x0");
    __asm("smaddl x22, w0, w8, x25");
    x27 = x4;
    x28 = x3;
    x19 = x1;
    x20 = x2;
    __asm("sxtw x26, w24");
    *(void*)(x1)[0] = 0; *(void*)(x1)[1] = 0;
    *(void*)(x1 + 0x20)[0] = 0; *(void*)(x1 + 0x20)[1] = 0;
    w0 = *(void*)(x22);
    stack_30[0] = 0; stack_30[1] = 0;
    stack_50[0] = 0; stack_50[1] = 0;
    if (w0 < 1) {
        w8 = *(void*)(x22 + 4);
        if (w8 < 1) {
            w8 = 0x74;
            __asm("smaddl x8, w26, w8, x25");
            w9 = *(void*)(x8 + 0x70);
            w10 = w9 + 1;
            *(void*)(x8 + 0x70) = w10;
            if (w9 < 0x14) {
label_5c85b4:
                x20 = stack_120[0]; x19 = stack_120[1];
                x22 = stack_110[0]; x21 = stack_110[1];
                x24 = stack_100[0]; x23 = stack_100[1];
                x26 = stack_f0[0]; x25 = stack_f0[1];
                x28 = stack_e0[0]; x27 = stack_e0[1];
                return x0;
            } else {
                sub_5c7ec4(w24);
                x20 = stack_120[0]; x19 = stack_120[1];
                x22 = stack_110[0]; x21 = stack_110[1];
                x24 = stack_100[0]; x23 = stack_100[1];
                x26 = stack_f0[0]; x25 = stack_f0[1];
                x28 = stack_e0[0]; x27 = stack_e0[1];
                return sub_5c7c6c(w24); /* tail call */
            }
        } else {
            w8 = 0x74;
            __asm("smaddl x8, w26, w8, x25");
            x23 = x8 + 0x70;
label_5c8444:
            w0 = *(void*)(x22 + 4);
            if (w0 < 1) {
label_5c85a4:
                0 = stack_30[0]; 0 = stack_30[1];
                0 = stack_50[0]; 0 = stack_50[1];
                *(void*)(x19)[0] = 0; *(void*)(x19)[1] = 0;
                *(void*)(x19 + 0x20)[0] = 0; *(void*)(x19 + 0x20)[1] = 0;
            } else {
                w8 = 0x74;
                __asm("smaddl x8, w26, w8, x25");
                w21 = *(void*)(x8 + 0x2c);
                if (w21 < 1) {
                    goto label_5c85a4;
                } else {
                    __asm("movi v0.2d, #0x0");
                    var_10 = xzr;
                    var_50[0] = 0; var_50[1] = 0;
                    var_30[0] = 0; var_30[1] = 0;
                    var_60 = 0;
                    x0 = sub_5cb2b0(x0, x29 - 0x60, 0x58);
                    if (x0 >= 0x18) {
                        x24 = var_50;
                        if (x24 != 0) {
                            w11 = var_60;
                            stack_28 = x23;
                            x8 = var_58;
                            x9 = *(void*)(x28 + 8);
                            x10 = *(void*)(x27 + 8);
                            __asm("csel w11, w21, w11, lt");
                            *(void*)(x28 + 8) = x8;
                            *(void*)(x27 + 8) = x24;
                            if (w11 >= 1) {
                                w12 = 8;
                                __asm("csel w22, w11, w12, lt");
                                __asm("csel x23, xzr, x10, lo");
                                w10 = 0x74;
                                x11 = x29 - 0x60;
                                __asm("smaddl x10, w26, w10, x25");
                                __asm("csel x9, xzr, x9, lo");
                                x21 = x24 - x23;
                                x25 = x8 - x9;
                                x26 = x11 + 0x18;
                                x27 = x10 + 0x50;
                                x11 = sp + 0x30;
                                while (true) {
label_5c853c:
                                    x28 = *(void*)(x27);
                                    x10 = *(void*)(x26);
                                    __asm("lsl x9, x28, #0x3");
                                    x8 = *(void*)(x20 + x9);
                                    *(void*)(x20 + x9) = x10;
                                    __asm("csel x8, xzr, x8, lo");
                                    __asm("ccmp x10, x8, #0x4, ne");
                                    x8 = x10 - x8;
                                    __asm("csel x0, xzr, x8, eq");
                                    if (x10 != 0) {
                                        if (x21 < x25 /* unsigned */) {
                                            __asm("umulh x1, x8, x25");
                                            sub_5caf74(x8 * x25, x1, x21, xzr);
                                            x11 = sp + 0x30;
                                        }
                                    }
                                }
                            }
label_5c8590:
                            x9 = stack_28;
                            w8 = *(void*)(x9);
                            w8 -= 1;
                            if (w8 >= 0) {
                                *(void*)(x9) = w8;
                            }
                        }
                        goto label_5c85a4;
                    } else {
label_5c848c:
                        w8 = *(void*)(x23);
                        w9 = w8 + 1;
                        *(void*)(x23) = w9;
                        if (w8 >= 0x14) {
                            sub_5c7ec4(w24);
                            sub_5c7c6c(w24);
                        }
                    }
                }
            }
            goto label_5c85b4;
        }
    } else {
        w8 = 0x74;
        __asm("smaddl x8, w26, w8, x25");
        x23 = x8 + 0x70;
        w21 = *(void*)(x8 + 0x28);
        if (w21 < 1) {
            goto label_5c8444;
        } else {
            var_10 = xzr;
            var_50[0] = 0; var_50[1] = 0;
            var_30[0] = 0; var_30[1] = 0;
            var_60 = 0;
            x0 = sub_5cb2b0(x0, x29 - 0x60, 0x58);
            if (x0 <= 0x17) {
                goto label_5c848c;
            } else {
                stack_20 = x22;
                x22 = var_50;
                if (x22 == 0) {
                    x22 = stack_20;
                } else {
                    w11 = var_60;
                    stack_10[0] = x24; stack_10[1] = x26;
                    x8 = var_58;
                    stack_28 = x23;
                    x9 = *(void*)(x28);
                    stack_0[0] = x28; stack_0[1] = x27;
                    x10 = *(void*)(x27);
                    __asm("csel w11, w21, w11, lt");
                    *(void*)(x28) = x8;
                    *(void*)(x27) = x22;
                    if (w11 >= 1) {
                        w12 = 8;
                        __asm("csel w23, w11, w12, lt");
                        x13 = stack_18;
                        __asm("csel x25, xzr, x10, lo");
                        w10 = 0x74;
                        x12 += 0x4ec;
                        __asm("smaddl x10, w13, w10, x12");
                        __asm("csel x9, xzr, x9, lo");
                        x11 = x29 - 0x60;
                        x24 = x22 - x25;
                        x26 = x8 - x9;
                        x27 = x11 + 0x18;
                        x21 = x10 + 0x30;
                        x11 = sp + 0x30;
                        while (true) {
label_5c8360:
                            x28 = *(void*)(x21);
                            x10 = *(void*)(x27);
                            __asm("lsl x9, x28, #0x3");
                            x8 = *(void*)(x20 + x9);
                            *(void*)(x20 + x9) = x10;
                            __asm("csel x8, xzr, x8, lo");
                            __asm("ccmp x10, x8, #0x4, ne");
                            x8 = x10 - x8;
                            __asm("csel x0, xzr, x8, eq");
                            if (x10 != 0) {
                                if (x24 < x26 /* unsigned */) {
                                    __asm("umulh x1, x8, x26");
                                    sub_5caf74(x8 * x26, x1, x24, xzr);
                                    x11 = sp + 0x30;
                                }
                            }
                        }
                    }
label_5c8418:
                    x22 = stack_20[0]; x23 = stack_20[1];
                    w8 = *(void*)(x23);
                    w8 -= 1;
                    if (w8 >= 0) {
                        *(void*)(x23) = w8;
                    }
                    x24 = stack_10[0]; x26 = stack_10[1];
                    x25 += 0x4ec;
                    x28 = stack_0[0]; x27 = stack_0[1];
                }
                goto label_5c8444;
            }
        }
        goto label_5c85b4;
    }
    x23 -= 1;
    x27 += 8;
    x21 += 4;
    *(void*)(x11 + (x28 << 3)) = x0;
    if (x23 != 0) {
        goto label_5c8360;
    }
    goto label_5c8418;
    x22 -= 1;
    x26 += 8;
    x27 += 4;
    *(void*)(x11 + (x28 << 3)) = x0;
    if (x22 != 0) {
        goto label_5c853c;
    }
    goto label_5c8590;
}

