// sub_351170 at 0x351170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_351170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3513b8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35123c:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    if (x1 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x1 - 1;
        w5 = *(void*)(x0 + x4);
        x6 = x5 - 0x30;
        __asm("ubfx x6, x6, #0x0, #0x8");
        if (w6 <= 9 /* unsigned */) {
            sub_2f58b0(x0, x1, 10, 0x40);
            if (x1 != 0) {
label_3512dc:
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (((x0 >> 63) & 1) == 0) {
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    goto label_3512dc;
                }
            }
        } else {
            if (w5 != 0x42) {
label_3512b4:
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (x1 < 2) {
                    goto label_3512b4;
                } else {
                    x5 = x1 - 2;
                    w5 = *(void*)(x0 + x5);
                    x6 = x5 - 0x30;
                    __asm("ubfx x6, x6, #0x0, #0x8");
                    if (w6 <= 9 /* unsigned */) {
                        sub_2f58b0(x0, x4, 10, 0x40);
                        if (x1 != 0) {
label_351290:
                            x0 = xzr;
                            x1 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            if (((x0 >> 63) & 1) == 0) {
                                x1 = 1;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_351290;
                            }
                        }
                    } else {
                        x4 = x5;
                        if (w4 != 0x69) {
                            x0 = xzr;
                            x1 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            if (x1 < 4) {
                                x0 = xzr;
                                x1 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x1 -= 3;
                                w4 = *(void*)(x0 + x1);
                                if (w4 > 0x4b /* unsigned */) {
                                    if (w4 != 0x4d) {
                                        if (w4 != 0x54) {
                                            goto label_35123c;
                                        } else {
                                            x2 = 4;
label_351230:
                                            x3 = xzr;
                                            x4 = 1;
                                            while (true) {
                                                if (x3 < x2) {
                                                    x3 += 1;
                                                    __asm("lsl x4, x4, #0xa");
                                                    continue;
                                                } else {
                                                    break;
                                                }
                                                break;
                                            }
                                            sub_2f58b0(x0, x1, 10, 0x40, x4);
                                            if (x1 != 0) {
label_35133c:
                                                x0 = xzr;
                                                x1 = xzr;
                                                x29 = stack_8;
                                                x30 = stack_0;
                                                return x0;
                                            } else {
                                                if (((x0 >> 63) & 1) == 0) {
                                                    x1 = stack_30;
                                                    if (x1 == 0) {
                                                        sub_333200();
                                                        goto label_3513b8;
                                                    } else {
                                                        x2 = -1;
                                                        __asm("udiv x2, x2, x1");
                                                        if (x0 > x2 /* unsigned */) {
                                                            x0 = xzr;
                                                            x1 = xzr;
                                                            x29 = stack_8;
                                                            x30 = stack_0;
                                                            return x0;
                                                        } else {
                                                            x0 = x1 * x0;
                                                            x2 = 0x7fffffffffffffff;
                                                            if (x0 <= x2 /* unsigned */) {
                                                                x1 = 1;
                                                                x29 = stack_8;
                                                                x30 = stack_0;
                                                                return x0;
                                                            } else {
                                                                x0 = xzr;
                                                                x1 = xzr;
                                                                x29 = stack_8;
                                                                x30 = stack_0;
                                                                return x0;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    goto label_35133c;
                                                }
                                            }
                                        }
                                    } else {
                                        x2 = 2;
                                        goto label_351230;
                                    }
                                } else {
                                    if (w4 != 0x47) {
                                        if (w4 != 0x4b) {
                                            goto label_35123c;
                                        } else {
                                            x2 = 1;
                                            goto label_351230;
                                        }
                                    } else {
                                        x2 = 3;
                                        goto label_351230;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

