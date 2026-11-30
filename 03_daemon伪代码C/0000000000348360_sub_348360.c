// sub_348360 at 0x348360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_348360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_3486d0:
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
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b8 = x2;
    while (true) {
        if (x1 != 0) {
            if (x2 == 0) {
                x0 = sub_2f3b00(x0, x1, 0x2c);
                if (((x0 >> 63) & 1) == 0) {
                    x3 = stack_38;
                    if (x0 > x3 /* unsigned */) {
label_348660:
                        sub_36bea0();
label_348664:
                        x3 -= 1;
label_348668:
                        if (((x3 >> 63) & 1) != 0) {
label_3486a8:
                            x3 = xzr;
                            x4 = x0;
                            x0 = xzr;
label_3486b4:
                            x5 = x4;
                            x4 = x0;
                            x0 = x1;
label_3483fc:
                            stack_48 = x0;
                            stack_80 = x5;
                            x0 = sub_2f3b00(x5, x0, 0x3d, x3, x4);
                            if (((x0 >> 63) & 1) == 0) {
                                x4 = stack_48;
                                if (x0 > x4 /* unsigned */) {
label_348658:
                                    sub_36bea0();
label_34865c:
                                    sub_36bea0();
                                    goto label_348660;
                                } else {
                                    x5 = x0 + 1;
                                    if (x4 < x5 /* unsigned */) {
label_348654:
                                        sub_36bea0();
                                        goto label_348658;
                                    } else {
                                        stack_40 = x0;
                                        x0 += 0xaa0;
                                        sub_301620(x0, stack_b8, stack_80, x0, x4, x5);
                                        x4 = stack_48;
                                        x3 = stack_40;
                                        x4 -= x3;
                                        x1 = x4 - 1;
                                        x4 = xzr - x1;
                                        x5 = stack_58;
                                        x4 = x5 & ((int64_t)x4 >> 63);
                                        x2 = stack_80;
                                        x4 += x2;
                                        w5 = *(void*)(x0);
                                        if (((w5 >> 0) & 1) == 0) {
                                            stack_30 = x1;
                                            stack_68 = x4;
                                            x0 = stack_b8;
                                            if (x0 != 0) {
                                                x0 += 0xaa0;
                                                x0 = sub_301b20(x0, x0);
                                                x4 = 1;
                                                *(void*)(x0) = w4;
                                                x0 = stack_b8;
                                                x1 = stack_30;
                                                x2 = stack_80;
                                                x3 = stack_40;
                                                x4 = stack_68;
                                            }
                                            if (x0 != 0) {
label_348538:
                                                x27 += 0x980;
                                                x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
                                                stack_58 = x6;
                                                stack_88 = x5;
                                                x7 = xzr;
                                                while (true) {
                                                    if (x7 >= x6) {
                                                        break;
                                                    } else {
                                                        x8 = *(void*)(x5 + (x7 << 3));
                                                        x9 = *(void*)(x8)[0]; x10 = *(void*)(x8)[1];
                                                        if (x3 == x10) {
                                                            stack_70 = x8;
                                                            x0 = sub_2f3790(x9, x2, x10, x3, x4, x5, x6, x7);
                                                            if (((w0 >> 0) & 1) != 0) {
                                                                sub_2f58b0(stack_68, stack_30, 10, 0x20);
                                                                if (x1 == 0) {
                                                                    x1 = stack_b8;
                                                                    if (x1 == 0) {
                                                                        x3 = stack_70;
                                                                        x4 = *(void*)(x3 + 16);
                                                                        if (x4 == 0) {
label_3485f4:
                                                                            x3 = *(void*)(x3 + 0x18);
                                                                            if (x3 != 0) {
                                                                                *(void*)(x3) = w0;
                                                                            }
                                                                        } else {
                                                                            *(void*)(x4) = w0;
                                                                        }
                                                                    } else {
                                                                        x3 = stack_70;
                                                                        goto label_3485f4;
                                                                    }
                                                                } else {
                                                                    x1 = stack_b8;
                                                                }
                                                                x0 = x1;
                                                                x1 = stack_30;
                                                                x2 = stack_80;
                                                                x3 = stack_40;
                                                                x4 = stack_68;
                                                                x5 = stack_88;
                                                                x6 = stack_58;
                                                                x7 = stack_50;
                                                            } else {
                                                                x0 = stack_b8;
                                                                x1 = stack_30;
                                                                x2 = stack_80;
                                                                x3 = stack_40;
                                                                x4 = stack_68;
                                                                x5 = stack_88;
                                                                x6 = stack_58;
                                                                x7 = stack_50;
                                                            }
                                                        }
                                                        x7 += 1;
                                                        continue;
                                                    }
                                                    break;
                                                }
                                            } else {
                                                if (x3 != 14) {
                                                    goto label_348538;
                                                } else {
                                                    x5 = *(void*)(x2);
                                                    x6 = 0x69666f72706d656d;
                                                    if (x5 != x6) {
                                                        goto label_348538;
                                                    } else {
                                                        w5 = *(void*)(x2 + 8);
                                                        x6 = 0x6172656c;
                                                        if (w5 != w6) {
                                                            goto label_348538;
                                                        } else {
                                                            w5 = *(void*)(x2 + 12);
                                                            x6 = 0x6574;
                                                            if (w5 != w6) {
                                                                goto label_348538;
                                                            } else {
                                                                sub_2f5a70(x4);
                                                                if (x1 == 0) {
                                                                    *(uint64_t*)0x698468 = x0;
                                                                }
                                                                x0 = stack_b8;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            x0 = stack_b8;
                                        }
label_348388:
                                        x2 = x0;
                                        x1 = stack_60;
                                        x0 = stack_90;
                                        continue;
                                    }
                                }
                            } else {
                                x0 = stack_b8;
                                goto label_348388;
                            }
                        } else {
                            w4 = *(void*)(x0 + x3);
                            if (w4 != 0x2c) {
                                goto label_348664;
                            } else {
                                if (((x3 >> 63) & 1) != 0) {
                                    goto label_3486a8;
                                } else {
                                    if (x3 > x1 /* unsigned */) {
                                        goto label_3486c8;
                                    } else {
                                        x4 = x3 + 1;
                                        if (x1 < x4 /* unsigned */) {
                                            goto label_3486c4;
                                        } else {
                                            x5 = x1 - x3;
                                            x1 = x5 - 1;
                                            x5 = xzr - x1;
                                            x4 &= ((int64_t)x5 >> 63);
                                            x4 = x0 + x4;
                                            goto label_3486b4;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        x4 = x0 + 1;
                        if (x3 < x4 /* unsigned */) {
                            goto label_34865c;
                        } else {
                            x3 -= x0;
                            x3 -= 1;
                            x5 = xzr - x3;
                            x4 &= ((int64_t)x5 >> 63);
                            x5 = stack_78;
                            x4 = x5 + x4;
                            goto label_3483fc;
                        }
                    }
                } else {
                    x5 = stack_78;
                    x3 = xzr;
                    x0 = stack_38;
                    x4 = xzr;
                    goto label_3483fc;
                }
            } else {
                x3 = x1 - 1;
                goto label_348668;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    x2 = *(uint64_t*)0x6e70a0;
    if (w2 > 1) {
        x0 += 0x25e;
        sub_365130(x0, 0x66);
        goto label_348654;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3486c4:
    sub_36bea0();
label_3486c8:
    sub_36bea0();
    goto label_3486d0;
}

