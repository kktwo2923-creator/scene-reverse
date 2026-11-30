// sub_2f5580 at 0x2f5580, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f5580()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f5894:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_2f567c:
    x7 = 0x199999999999999a;
label_2f56b0:
    x8 = 1;
    __asm("lsl x8, x8, x3");
    __asm("csel x3, x8, xzr, lo");
    x3 -= 1;
    x8 = xzr;
    x9 = xzr;
    x10 = xzr;
    while (true) {
        if (x8 >= x5) {
            goto label_2f5840;
        } else {
            w11 = *(void*)(x4 + x8);
            x12 = x11;
            if (w12 != 0x5f) {
label_2f5764:
                x12 = x11 - 0x30;
                __asm("ubfx x13, x12, #0x0, #0x8");
                if (w13 <= 9 /* unsigned */) {
label_2f578c:
                    __asm("ubfx x11, x6, #0x0, #0x8");
                    __asm("ubfx x13, x12, #0x0, #0x8");
                    if (w13 >= w11 /* unsigned */) {
                        goto label_2f5800;
                    } else {
                        if (x9 >= x7 /* unsigned */) {
                            goto label_2f57e0;
                        } else {
                            x9 *= x6;
                            __asm("ubfx x11, x12, #0x0, #0x8");
                            x11 += x9;
                            if (x9 > x11 /* unsigned */) {
                                break;
                            } else {
                                if (x3 >= x11 /* unsigned */) {
label_2f5734:
                                    x8 += 1;
                                    x9 = x11;
                                    continue;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    x11 |= 0x20;
                    x12 = x11 - 0x61;
                    __asm("ubfx x12, x12, #0x0, #0x8");
                    if (w12 > 0x19 /* unsigned */) {
                        goto label_2f5820;
                    } else {
                        x12 = x11 - 0x57;
                        goto label_2f578c;
                    }
                }
            } else {
                if (x2 != 0) {
                    goto label_2f5764;
                } else {
                    x11 = x9;
                    x10 = 1;
                    goto label_2f5734;
                }
            }
        }
    }
    x0 = x3;
    x1 += 0x9c0;
    x2 += 0xb90;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    if (x1 == 0) {
        x0 = xzr;
        x1 += 0x9c0;
        x2 += 0xb98;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x2 - 2;
        if (x4 > 0x22 /* unsigned */) {
            if (x2 != 0) {
                x0 = xzr;
                x1 += 0x9c0;
                x2 += 0xbb8;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w4 = *(void*)(x0);
                if (w4 != 0x30) {
                    x6 = 10;
                    x5 = x1;
                    x4 = x0;
                } else {
                    if (x1 < 3) {
label_2f5638:
                        x5 = x1 - 1;
                        x6 = xzr - x5;
                        __asm("asr x6, x6, #0x3f");
                        x6 &= 1;
                        x4 = x0 + x6;
                        x6 = 8;
                    } else {
                        w4 = *(void*)(x0 + 1);
                        x4 |= 0x20;
                        __asm("ubfx x4, x4, #0x0, #0x8");
                        if (w4 != 0x62) {
                            if (x1 < 3) {
                                goto label_2f5638;
                            } else {
                                if (w4 != 0x6f) {
                                    if (x1 < 3) {
                                        goto label_2f5638;
                                    } else {
                                        if (w4 != 0x78) {
                                            goto label_2f5638;
                                        } else {
                                            x4 = x0 + 2;
                                            x5 = x1 - 2;
                                            x6 = 16;
                                        }
                                    }
                                } else {
                                    x4 = x0 + 2;
                                    x5 = x1 - 2;
                                    x6 = 8;
                                }
                            }
                        } else {
                            x4 = x0 + 2;
                            x5 = x1 - 2;
                            x6 = 2;
                        }
                    }
                }
label_2f5660:
                if (x3 != 0) {
                    if (x3 > 0x40 /* unsigned */) {
                        x0 = xzr;
                        x1 += 0x9c0;
                        x2 += 0xd68;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
label_2f5674:
                        if (x6 != 10) {
                            if (x6 != 16) {
                                if (x6 == 0) {
                                    sub_333200();
                                    goto label_2f5894;
                                } else {
                                    x7 = -1;
                                    __asm("udiv x7, x7, x6");
                                    x7 += 1;
                                    goto label_2f56b0;
                                }
                            } else {
                                x7 = 0x1000000000000000;
                                goto label_2f56b0;
                            }
                        } else {
                            goto label_2f567c;
                        }
                    }
                } else {
                    x3 = 0x40;
                    goto label_2f5674;
                }
            }
        } else {
            x6 = x2;
            x5 = x1;
            x4 = x0;
            goto label_2f5660;
        }
    }
label_2f57e0:
    x0 = x3;
    x1 += 0x9c0;
    x2 += 0xb90;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2f5800:
    x0 = xzr;
    x1 += 0x9c0;
    x2 += 0xb98;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2f5820:
    x0 = xzr;
    x1 += 0x9c0;
    x2 += 0xb98;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2f5840:
    if (((w10 >> 0) & 1) == 0) {
label_2f5854:
        x0 = x9;
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_20 = x9;
        x0 = sub_2f5ba0();
        if (((w0 >> 0) & 1) == 0) {
            x0 = xzr;
            x1 += 0x9c0;
            x2 += 0xb98;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x9 = stack_20;
            goto label_2f5854;
        }
    }
}

