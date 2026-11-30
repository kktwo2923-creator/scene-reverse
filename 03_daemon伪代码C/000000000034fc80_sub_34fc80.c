// sub_34fc80 at 0x34fc80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34fc80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_350000:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_34fea4:
    x10 = 1;
    x11 += 0xa90;
label_34ff34:
    x0 = stack_34;
    x1 = stack_50;
    x2 = x9;
    x3 = x8;
    x4 = x11;
    x5 = x10;
    x6 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x7 = *(void*)(x0 + 0x18);
    if (x7 == 0) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x4 = xzr;
        x5 = xzr;
        x6 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        x2 = *(void*)(x0)[0]; x0 = *(void*)(x0)[1];
        stack_40 = x2;
        w3 = *(void*)(x2);
        x2 = *(void*)(x2 + 4);
        x4 = 0x7cd0b7fd;
        w2 *= w4;
        x0 = sub_351f50(x0, x3 ^ x2, x2, x3, x4, x5, x6, x7);
        x2 = stack_38;
        if (x0 != x2) {
            sub_352a30(stack_40, stack_48, 1, x2 - 1);
        } else {
            x0 = -1;
        }
        x2 = stack_68;
        x3 = *(void*)(x2 + 0x38);
        x4 = *(void*)(x2 + 0x28);
        x3 -= x4;
        wzr = w0 + 1;
        __asm("csel x4, x0, xzr, ne");
        stack_30 = w4;
        if (x3 <= 16 /* unsigned */) {
            x7 = xzr;
            x1 = xzr;
label_34fdc4:
            x0 = sub_34fa50(x2, x1, x2, x3, x4, x5, x6, w7);
            if (w0 <= 0) {
                x7 = stack_40;
                x9 = x0;
                x8 = x1;
                x0 = stack_48;
label_34fea0:
                if (((w2 >> 0) & 1) == 0) {
                    w10 = *(void*)(x7 + 0x2b);
                    if (w10 > 2 /* unsigned */) {
                        x10 = x7 + 0x2b;
                        x11 = *(void*)(x0 + 0x140);
                        w7 = *(void*)(x7 + 0x1c);
                        __asm("ubfiz x7, x7, #0x2, #0x20");
                        x7 += 9;
                        w7 = *(void*)(x10 + x7);
                        x10 = x7;
                        x10 += x11;
                        wzr = w7 + 1;
                        __asm("cset x7, eq");
                        x7 -= 1;
                        x7 = x10 & x7;
                    } else {
                        x7 = xzr;
                    }
                    if (x7 == 0) {
                        x10 = xzr;
                        x11 = xzr;
                        goto label_34ff34;
                    } else {
                        x10 = *(void*)(x7);
                        if (((x10 >> 63) & 1) != 0) {
label_34ff88:
                            sub_35e990();
label_34ff8c:
                            sub_352000(x0, *(void*)(x7 + 4));
                            sub_365130("", 16);
label_34ffa8:
                            sub_352000(x0, *(void*)(x7 + 4));
                            sub_365130("", 16);
label_34ffc4:
                            sub_352000(x0, *(void*)(x3 + 4));
                            sub_365130("", 16);
label_34ffe0:
                            sub_352000(x0, *(void*)(x3 + 4));
                            sub_365130("", 16);
                            goto label_350000;
                        } else {
                            x11 = 16;
                            __asm("umulh x11, x11, x10");
                            if (x11 != 0) {
label_34ff84:
                                sub_35e990();
                                goto label_34ff88;
                            } else {
                                x7 += 8;
                                x11 = x7;
                                x7 = xzr - x7;
                                if (x7 >= (x10 << 4) /* unsigned */) {
                                    goto label_34ff34;
                                } else {
                                    goto label_34ff84;
                                }
                            }
                        }
                    }
                } else {
                    goto label_34fea4;
                }
            } else {
                if (x1 == 0) {
                    x7 = stack_40;
                    w8 = *(void*)(x7 + 0x2b);
                    if (w8 != 0) {
                        x8 = x7 + 0x2b;
                        x0 = stack_48;
                        x9 = *(void*)(x0 + 0x140);
                        w10 = *(void*)(x7 + 0x1c);
                        __asm("ubfiz x10, x10, #0x2, #0x20");
                        x10 += 1;
                        w8 = *(void*)(x8 + x10);
                        x10 = x8;
                        x9 = x10 + x9;
                        wzr = w8 + 1;
                        __asm("cset x8, eq");
                        x8 -= 1;
                        x8 = x9 & x8;
                    } else {
                        x0 = stack_48;
                        x8 = xzr;
                    }
                    if (x8 == 0) {
                        goto label_34ffa8;
                    } else {
                        x9 = *(void*)(x8);
                        if (w9 <= 0) {
                            goto label_34ffa8;
                        } else {
                            x1 = stack_30;
                            if (((w1 >> 31) & 1) != 0) {
                                goto label_34ff8c;
                            } else {
                                if (w1 >= w9) {
                                    goto label_34ff8c;
                                } else {
                                    x9 = *(void*)(x8 + 4);
                                    if (w9 != 0) {
                                        x8 += 8;
                                        x10 = x9 + 7;
                                        __asm("sbfx x10, x10, #0x3, #0x1d");
                                        w10 = w1 * w10;
                                        __asm("sxtw x10, w10");
                                        x8 += x10;
                                    } else {
                                        x9 = xzr;
                                        x8 = xzr;
                                    }
                                    goto label_34fea0;
                                }
                            }
                        }
                    }
                } else {
                    x7 = stack_40;
                    x9 = x0;
                    x8 = x1;
                    x0 = stack_48;
                    goto label_34fea0;
                }
            }
        } else {
            x3 = stack_40;
            w5 = *(void*)(x3 + 0x2b);
            if (w5 > 1 /* unsigned */) {
                x5 = x3 + 0x2b;
                x0 = stack_48;
                x6 = *(void*)(x0 + 0x140);
                w7 = *(void*)(x3 + 0x1c);
                __asm("ubfiz x7, x7, #0x2, #0x20");
                x7 += 5;
                w5 = *(void*)(x5 + x7);
                x7 = x5;
                x6 = x7 + x6;
                wzr = w5 + 1;
                __asm("cset x5, eq");
                x5 -= 1;
                x5 = x6 & x5;
            } else {
                x0 = stack_48;
                x5 = xzr;
            }
            if (x5 == 0) {
                goto label_34ffe0;
            } else {
                x6 = *(void*)(x5);
                if (w6 <= 0) {
                    goto label_34ffe0;
                } else {
                    x7 = *(void*)(x5 + 4);
                    if (w7 <= 0) {
                        x7 = xzr;
                        x1 = xzr;
                        goto label_34fdc4;
                    } else {
                        if (((w4 >> 31) & 1) != 0) {
                            goto label_34ffc4;
                        } else {
                            if (w4 >= w6) {
                                goto label_34ffc4;
                            } else {
                                x1 = x5 + 8;
                                x5 = x7 + 7;
                                __asm("sbfx x5, x5, #0x3, #0x1d");
                                w5 = w4 * w5;
                                __asm("sxtw x5, w5");
                                x1 += x5;
                                goto label_34fdc4;
                            }
                        }
                    }
                }
            }
        }
    }
}

