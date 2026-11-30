// sub_3362c0 at 0x3362c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3362c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33662c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_33637c:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0 + 0x30);
    x4 = *(void*)(x3 + 0xb8);
    if (x0 != x4) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x3 + 0xd0);
        if (x5 == 0) {
label_3365e8:
            x0 = xzr;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x6 = *(void*)(x3 + 0x108);
            if (w6 != 0) {
                x3 = xzr;
            } else {
                x6 = *(void*)(x3 + 0xf0);
                if (w6 != 0) {
                    x3 = xzr;
                } else {
                    x3 = *(void*)(x3 + 0x100);
                    if (x3 != 0) {
                        x3 = xzr;
                    } else {
                        w3 = *(void*)(x5 + 4);
                        if (w3 != 1) {
                            x3 = xzr;
                        } else {
                            if (x4 == 0) {
                                x3 = xzr;
                            } else {
                                x3 = x4 + 0x90;
                                w3 = *(void*)(x3);
                                x3 &= -0x1001;
                                __asm("cset x3, ne");
                            }
                        }
                    }
                }
            }
            if (((w3 >> 0) & 1) == 0) {
                goto label_3365e8;
            } else {
                x3 = *(void*)(x0);
                if (x2 < x3 /* unsigned */) {
                    goto label_33637c;
                } else {
                    x2 -= x3;
                    x3 = *(uint64_t*)0x698480;
                    if (x3 <= x2 /* unsigned */) {
                        stack_70 = x1;
                        x0 = sub_367bd0(x1);
                        if (x0 == 0) {
                            x0 = xzr;
                            x1 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x0 = sub_352b30(x0, x1, xzr, stack_70);
                            wzr = w0 + 2;
                            if (wzr == 0) {
                                x0 = xzr;
                                x1 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x3 = stack_40;
                                w4 = *(void*)(x3 + 0x2b);
                                if (w4 > 1 /* unsigned */) {
                                    x4 = x3 + 0x2b;
                                    x5 = stack_48;
                                    x6 = *(void*)(x5 + 0x140);
                                    w7 = *(void*)(x3 + 0x1c);
                                    __asm("ubfiz x7, x7, #0x2, #0x20");
                                    x7 += 5;
                                    w4 = *(void*)(x4 + x7);
                                    x7 = x4;
                                    x6 += x7;
                                    wzr = w4 + 1;
                                    __asm("cset x4, eq");
                                    x4 -= 1;
                                    x4 = x6 & x4;
                                } else {
                                    x5 = stack_48;
                                    x4 = xzr;
                                }
                                if (x4 == 0) {
label_3365ac:
                                    x0 = xzr;
                                    x1 = xzr;
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    w4 = *(void*)(x3 + 0x29);
                                    if (((w4 >> 2) & 1) != 0) {
                                        goto label_3365ac;
                                    } else {
                                        stack_2c = w0;
                                        stack_38 = x1;
                                        sub_367e50(x3, x5, stack_70);
                                        if (((w4 >> 31) & 1) == 0) {
                                            x27 = *(void*)(x2);
                                            __asm("sxtw x3, w4");
                                            if (x3 >= 0x100000 /* unsigned */) {
label_336620:
                                                sub_36bea0(0x100000);
                                                goto label_33662c;
                                            } else {
                                                x4 = x2 + (x3 << 4);
                                                x3 = *(void*)(x4 + 4);
label_336464:
                                                if (x1 != 0) {
                                                    sub_352000(x1, x3);
                                                } else {
                                                    x1 = xzr;
                                                    x0 = xzr;
                                                }
                                                if (x1 < 8) {
label_3364a4:
                                                    if (x1 >= 0x11) {
                                                        stack_30 = x1;
                                                        x0 = sub_2f3790(x0, "es -3cpu7_maxfreq_offset/sys/class", 0x11);
                                                        x3 = stack_30;
                                                        if (((w0 >> 0) & 1) != 0) {
label_336500:
                                                            x0 = xzr;
                                                            x1 = xzr;
                                                            x29 = stack_8;
                                                            x30 = stack_0;
                                                            return x0;
                                                        } else {
                                                            x0 = stack_50;
label_3364dc:
                                                            if (/* Lt */ flags) {
label_336514:
                                                                x2 = stack_2c;
                                                                wzr = w2 + 5;
                                                                if (wzr == 0) {
                                                                    x2 = stack_40;
                                                                    w3 = *(void*)(x2);
                                                                    x2 = *(void*)(x2 + 4);
                                                                    x4 = 0x7cd0b7fd;
                                                                    w2 *= w4;
                                                                    x0 = sub_351f50(stack_48, x3 ^ x2);
                                                                    x1 = x0;
                                                                    x0 = 1;
                                                                    x29 = stack_8;
                                                                    x30 = stack_0;
                                                                    return x0;
                                                                } else {
                                                                    x2 += 4;
                                                                    if (w2 > 1 /* unsigned */) {
                                                                        x0 = 1;
                                                                        x1 = stack_70;
                                                                        x29 = stack_8;
                                                                        x30 = stack_0;
                                                                        return x0;
                                                                    } else {
                                                                        x0 = stack_38;
                                                                        if (x0 == 0) {
label_336610:
                                                                            sub_365130("", 14);
                                                                            goto label_336620;
                                                                        } else {
                                                                            x2 = stack_70;
                                                                            if (x0 > x2 /* unsigned */) {
                                                                                goto label_336610;
                                                                            } else {
                                                                                x2 -= x0;
                                                                                if (x2 > 0x14 /* unsigned */) {
                                                                                    goto label_336610;
                                                                                } else {
                                                                                    x1 = x0;
                                                                                    x0 = 1;
                                                                                    x29 = stack_8;
                                                                                    x30 = stack_0;
                                                                                    return x0;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                x2 = *(void*)(x0);
                                                                x3 = 0x2e7463656c666572;
                                                                if (x2 != x3) {
                                                                    goto label_336514;
                                                                } else {
                                                                    goto label_336500;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        goto label_3364dc;
                                                    }
                                                } else {
                                                    x3 = *(void*)(x0);
                                                    x4 = 0x2e656d69746e7572;
                                                    if (x3 == x4) {
                                                        goto label_336500;
                                                    } else {
                                                        goto label_3364a4;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (x0 == 0) {
                                                x3 = xzr;
                                                x1 = xzr;
                                            } else {
                                                x3 = *(void*)(x0 + 4);
                                            }
                                            goto label_336464;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        goto label_33637c;
                    }
                }
            }
        }
    }
}

