// sub_32e8e0 at 0x32e8e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32e8e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32eaa4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_88 = x2;
    stack_90 = x3;
    x4 = xzr;
    x5 = xzr;
    while (true) {
        if (x3 <= x4) {
            goto label_32ea70;
        } else {
            if (x1 == 0) {
                goto label_32ea70;
            } else {
                x6 = *(void*)(x1 + 8);
                if (x0 > 0) {
                    stack_40 = x0;
                    x0 = x6 - 1;
                    sub_367bd0(x0, x1, x2, x3, x4, w5);
                    x0 = sub_367e50(x0, x1, stack_30);
                    stack_48 = x0;
                    stack_50[0] = x1; stack_50[1] = x2;
                    x0 = stack_40;
                    x1 = stack_28;
                    w2 = stack_27;
                    while (true) {
                        if (x3 == 0) {
                            goto label_32ea58;
                        } else {
                            if (((w4 >> 31) & 1) == 0) {
                                x5 = stack_58;
                                x27 = *(void*)(x5);
                                __asm("sxtw x6, w4");
                                if (x6 >= 0x100000 /* unsigned */) {
                                    goto label_32ea94;
                                } else {
                                    x6 = x5 + (x6 << 4);
                                    w5 = *(void*)(x6);
label_32e9e0:
                                    stack_26 = w5;
                                    __asm("ubfx x6, x5, #0x0, #0x8");
                                    if (w6 != 0x17) {
label_32ea0c:
                                        if (x0 <= 0) {
                                            x6 = stack_90;
                                            if (x6 <= x1) {
                                                x8 = stack_88;
label_32ea4c:
                                                if (x6 > x1) {
label_32e978:
                                                    stack_28 = x1;
                                                    stack_38 = x0;
                                                    x0 = sub_352d70(sp + 0x48, x3, x4);
                                                    w2 = stack_26;
                                                    x4 = x1;
                                                    x3 = x0;
                                                    x0 = stack_38;
                                                    x1 = stack_28;
                                                    continue;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                if (/* BelowEq */ flags) {
                                                    goto label_32ea90;
                                                } else {
                                                    x7 = x3 + 1;
                                                    x8 = stack_88;
                                                    *(void*)(x8 + (x1 << 3)) = x7;
                                                    x1 += 1;
                                                    goto label_32ea4c;
                                                }
                                            }
                                        } else {
                                            x0 -= 1;
                                            x6 = stack_90;
                                            x8 = stack_88;
                                            goto label_32ea4c;
                                        }
                                    } else {
                                        __asm("ubfx x6, x2, #0x0, #0x8");
                                        if (w6 == 10) {
                                            goto label_32ea0c;
                                        } else {
                                            if (w6 == 0x14) {
                                                goto label_32ea0c;
                                            } else {
                                                if (w6 != 15) {
                                                    goto label_32e978;
                                                } else {
                                                    goto label_32ea0c;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                x5 = stack_48;
                                if (x5 == 0) {
                                    x5 = xzr;
                                } else {
                                    w5 = *(void*)(x5 + 0x28);
                                }
                                goto label_32e9e0;
                            }
                        }
                    }
                    goto label_32ea54;
                } else {
                    if (x3 <= x4 /* unsigned */) {
                        goto label_32ea9c;
                    } else {
                        *(void*)(x2 + (x4 << 3)) = x6;
                        x4 += 1;
label_32e90c:
                        x1 = *(void*)(x1);
                        continue;
                    }
                }
            }
        }
    }
    goto label_32ea54;
label_32ea58:
    x3 = stack_90;
    x5 = x2;
    x4 = x1;
    x1 = stack_60;
    x2 = stack_88;
    goto label_32e90c;
label_32ea70:
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32ea90:
    sub_36bea0();
label_32ea94:
    sub_36bea0(0x100000);
label_32ea9c:
    sub_36bea0();
    goto label_32eaa4;
}

