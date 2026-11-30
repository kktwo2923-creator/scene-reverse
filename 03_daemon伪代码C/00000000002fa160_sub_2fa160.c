// sub_2fa160 at 0x2fa160, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fa160()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x50;
        if (x17 <= x16 /* unsigned */) {
label_2fa514:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            continue;
        }
    }
label_2fa3c0:
    __asm("csel x0, x4, x3, gt");
    x4 = stack_e8;
    x1 = stack_78;
    if (x4 != x1) {
        stack_68 = x0;
        sub_36c0b0(x4, x1, x0);
        x0 = stack_68;
    }
    x1 = 1;
    x2 = xzr;
    x3 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_d0 = x30;
    stack_8 = x29;
    stack_100 = x5;
    stack_f0 = x3;
    stack_e8 = x2;
    x4 = sp + 0x88;
    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
    *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
    *(void*)(x4 + 0x20)[0] = xzr; *(void*)(x4 + 0x20)[1] = xzr;
    *(void*)(x4 + 0x30)[0] = xzr; *(void*)(x4 + 0x30)[1] = xzr;
    stack_88[0] = x1; stack_88[1] = x0;
    stack_a8 = x7;
    stack_98[0] = x5; stack_98[1] = x6;
    x1 = -1;
    stack_b0[0] = xzr; stack_b0[1] = x1;
    x0 = xzr;
    while (true) {
        stack_40 = x0;
        x0 = sub_2fbcb0(x4);
        stack_60 = x0;
        stack_80 = x1;
        x27 += 0xab0;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        if (x0 != x2) {
label_2fa200:
            x27 += 0xad0;
            x4 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            if (x0 != x4) {
label_2fa224:
                if (x0 != 0) {
                    goto label_2fa480;
                } else {
                    x4 = stack_b8;
                    if (((x4 >> 63) & 1) == 0) {
                        x5 = stack_a8;
                        if (x5 < x4 /* unsigned */) {
                            goto label_2fa508;
                        } else {
                            x6 = stack_98;
                            x0 = x4;
                            x4 = x5;
                            x5 = x0;
label_2fa260:
                            stack_38 = x4;
                            stack_30 = x5;
                            stack_70 = x6;
                            x0 = sub_2f3af0(x6, x5, x4, 0x3a);
                            if (((x0 >> 63) & 1) != 0) {
                                goto label_2fa460;
                            } else {
                                x4 = stack_38;
                                if (x0 > x4 /* unsigned */) {
                                    goto label_2fa504;
                                } else {
                                    x5 = x0 + 1;
                                    x6 = stack_30;
                                    if (x6 < x5 /* unsigned */) {
                                        goto label_2fa500;
                                    } else {
                                        stack_58 = x0;
                                        x6 -= x0;
                                        x4 -= x0;
                                        x2 = x4 - 1;
                                        stack_50 = x2;
                                        x1 = x6 - 1;
                                        x4 = xzr - x2;
                                        x4 = x5 & ((int64_t)x4 >> 63);
                                        x5 = stack_70;
                                        x0 = x5 + x4;
                                        x0 = sub_2f3af0(x0, x1, x2, 0x3a);
                                        if (((x0 >> 63) & 1) != 0) {
                                            goto label_2fa440;
                                        } else {
                                            x2 = stack_50;
                                            if (x0 > x2 /* unsigned */) {
                                                goto label_2fa4fc;
                                            } else {
                                                x4 = x0 + 1;
                                                x5 = stack_48;
                                                if (x5 < x4 /* unsigned */) {
                                                    goto label_2fa4f8;
                                                } else {
                                                    x5 = stack_58;
                                                    x6 = x0 + x5;
                                                    x7 = stack_30;
                                                    x7 -= x6;
                                                    x8 = stack_38;
                                                    x6 = x8 - x6;
                                                    x6 -= 2;
                                                    x6 = xzr - x6;
                                                    x4 &= ((int64_t)x6 >> 63);
                                                    x6 = stack_78;
                                                    x1 = x6 + x4;
                                                    if (x7 == 2) {
                                                        goto label_2fa420;
                                                    } else {
                                                        w4 = *(void*)(x6 + x4);
                                                        if (w4 != 0x2f) {
                                                            goto label_2fa420;
                                                        } else {
                                                            x4 = x7 - 2;
                                                            x7 = stack_f0;
                                                            if (x7 < x4) {
                                                                goto label_2fa400;
                                                            } else {
                                                                stack_48 = x4;
                                                                stack_78 = x1;
                                                                if (x5 != 1) {
label_2fa394:
                                                                    x0 = sub_2fa540(x6, x0);
                                                                    x3 = stack_f0;
                                                                    x4 = stack_48;
                                                                    if (((w0 >> 0) & 1) != 0) {
                                                                        break;
                                                                    } else {
                                                                        x0 = stack_e8;
                                                                        x7 = x3;
                                                                        x2 = stack_40;
label_2fa1bc:
                                                                        x4 = sp + 0x88;
                                                                        x0 = x2;
                                                                        continue;
                                                                    }
                                                                } else {
                                                                    x3 = stack_70;
                                                                    w3 = *(void*)(x3);
                                                                    if (w3 != 0x30) {
                                                                        goto label_2fa394;
                                                                    } else {
                                                                        __asm("csel x2, x4, x7, gt");
                                                                        x0 = stack_e8;
                                                                        if (x0 != x1) {
                                                                            sub_36c0b0(x0, x1, x2);
                                                                            x0 = stack_e8;
                                                                            x2 = stack_68;
                                                                            x7 = stack_f0;
                                                                        }
                                                                        goto label_2fa1bc;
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
                            }
                        }
                    } else {
                        x4 = stack_a8[0]; x5 = stack_a8[1];
                        if (x5 > x4 /* unsigned */) {
                            goto label_2fa50c;
                        } else {
                            x6 = stack_98;
                            goto label_2fa260;
                        }
                    }
                }
            } else {
                x0 = sub_303b70();
                if (((w0 >> 0) & 1) != 0) {
                    goto label_2fa49c;
                } else {
                    x0 = stack_60;
                    x1 = stack_80;
                    goto label_2fa224;
                }
            }
        } else {
            x0 = sub_303b70(x0, x1, x3);
            if (((w0 >> 0) & 1) != 0) {
                goto label_2fa4dc;
            } else {
                x0 = stack_60;
                x1 = stack_80;
                goto label_2fa200;
            }
        }
    }
    goto label_2fa3c0;
label_2fa400:
    x27 += 0xaa0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa420:
    x27 += 0xa80;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa440:
    x27 += 0xa80;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa460:
    x27 += 0xa80;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa480:
    x2 = x0;
    x3 = x1;
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa49c:
    x0 = stack_40;
    if (x0 != 0) {
        x1 = 2;
        x2 = xzr;
        x3 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0xa70;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_2fa4dc:
    x0 = xzr;
    x1 = xzr;
    x2 = stack_60;
    x3 = stack_80;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa4f8:
    sub_36bea0();
label_2fa4fc:
    sub_36bea0();
label_2fa500:
    sub_36bea0();
label_2fa504:
    sub_36bea0();
label_2fa508:
    sub_36bea0();
label_2fa50c:
    sub_36bea0();
    goto label_2fa514;
}

