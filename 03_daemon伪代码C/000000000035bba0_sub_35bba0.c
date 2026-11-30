// sub_35bba0 at 0x35bba0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35bba0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_35be50:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
label_35bc0c:
    x5 -= 1;
    x5 = xzr - x5;
    __asm("asr x5, x5, #0x3f");
    x5 &= 8;
    x3 += x5;
    x4 -= 1;
    __asm("csel x4, x4, x1, gt");
    if (x0 != x3) {
        stack_60 = x4;
        __asm("lsl x2, x4, #0x3");
        sub_36c0b0(x0, x3);
        x4 = stack_60;
    }
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    stack_98 = x0;
    stack_b0 = x3;
    if (x4 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x6 = *(void*)(x3);
        xzr = x6 + 1;
        if (xzr == 0) {
            goto label_35bc0c;
        } else {
            stack_a0 = x1;
            stack_98 = x0;
            x2 = x5 - 1;
            x2 = xzr - x2;
            __asm("asr x2, x2, #0x3f");
            x2 &= 8;
            x2 = x3 + x2;
            stack_80 = x2;
            x3 = x4 - 1;
            stack_60 = x3;
            x4 = xzr;
            x5 = xzr;
            x7 = xzr;
            while (true) {
                if (x4 >= x3) {
                    goto label_35be24;
                } else {
                    stack_58 = x4;
                    x1 = *(void*)(x2 + (x4 << 3));
                    stack_38 = x1;
                    x0 = x1 - 1;
                    x0 = sub_367bd0(x0, x1, x2, x3, x4, x5, x6, w7);
                    if (x0 != 0) {
                        x0 = sub_367e50(x0, x1, stack_48);
                        stack_68 = x0;
                        stack_70[0] = x1; stack_70[1] = x2;
                        x0 = stack_30;
                        x1 = stack_40;
                        w2 = stack_2f;
                        while (true) {
                            if (x3 == 0) {
                                goto label_35be14;
                            } else {
                                if (((w4 >> 31) & 1) == 0) {
                                    x5 = stack_78;
                                    x27 = *(void*)(x5);
                                    __asm("sxtw x6, w4");
                                    if (x6 >= 0x100000 /* unsigned */) {
                                        goto label_35be40;
                                    } else {
                                        x6 = x5 + (x6 << 4);
                                        w5 = *(void*)(x6);
label_35bda0:
                                        stack_2e = w5;
                                        __asm("ubfx x6, x5, #0x0, #0x8");
                                        if (w6 != 0x17) {
label_35bdcc:
                                            if (x0 == 0) {
                                                x6 = stack_a0;
                                                if (x6 <= x1) {
                                                    x8 = stack_98;
label_35be08:
                                                    if (x6 > x1) {
label_35bd38:
                                                        stack_50 = x1;
                                                        stack_30 = x0;
                                                        x0 = sub_352d70(sp + 0x68, x3, x4);
                                                        w2 = stack_2e;
                                                        x4 = x1;
                                                        x3 = x0;
                                                        x0 = stack_30;
                                                        x1 = stack_50;
                                                        continue;
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    if (/* BelowEq */ flags) {
                                                        goto label_35be3c;
                                                    } else {
                                                        x7 = x3 + 1;
                                                        x8 = stack_98;
                                                        *(void*)(x8 + (x1 << 3)) = x7;
                                                        x1 += 1;
                                                        goto label_35be08;
                                                    }
                                                }
                                            } else {
                                                x0 -= 1;
                                                x6 = stack_a0;
                                                x8 = stack_98;
                                                goto label_35be08;
                                            }
                                        } else {
                                            __asm("ubfx x6, x2, #0x0, #0x8");
                                            if (w6 == 10) {
                                                goto label_35bdcc;
                                            } else {
                                                if (w6 == 0x14) {
                                                    goto label_35bdcc;
                                                } else {
                                                    if (w6 != 15) {
                                                        goto label_35bd38;
                                                    } else {
                                                        goto label_35bdcc;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    x5 = stack_68;
                                    if (x5 == 0) {
                                        x5 = xzr;
                                    } else {
                                        w5 = *(void*)(x5 + 0x28);
                                    }
                                    goto label_35bda0;
                                }
                            }
                        }
                        goto label_35be10;
                    } else {
                        x0 = stack_30;
                        if (x0 == 0) {
                            x1 = stack_a0;
                            x2 = stack_40;
                            if (x1 <= x2) {
                                x4 = stack_98;
                                x5 = x2;
label_35bd08:
                                if (x1 <= x5) {
                                    goto label_35be24;
                                } else {
                                    w2 = stack_2f;
label_35bc68:
                                    x8 = stack_58;
                                    x8 += 1;
                                    x3 = stack_60;
                                    x4 = x8;
                                    x6 = x0;
                                    x7 = x2;
                                    x0 = stack_98;
                                    x2 = stack_80;
                                    continue;
                                }
                            } else {
                                if (/* BelowEq */ flags) {
                                    goto label_35be48;
                                } else {
                                    x3 = stack_38;
                                    x4 = stack_98;
                                    *(void*)(x4 + (x2 << 3)) = x3;
                                    x5 = x2 + 1;
                                    goto label_35bd08;
                                }
                            }
                        } else {
                            x6 = x0 - 1;
                            x1 = stack_a0;
                            x4 = stack_98;
                            x5 = stack_40;
                            x0 = x6;
                            goto label_35bd08;
                        }
                    }
                }
            }
            x5 = x1;
label_35be24:
            x0 = x5;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_35be14:
    x4 = stack_98;
    x5 = x1;
    x1 = stack_a0;
    goto label_35bc68;
label_35be3c:
    sub_36bea0();
label_35be40:
    sub_36bea0(0x100000);
label_35be48:
    sub_36bea0();
    goto label_35be50;
}

