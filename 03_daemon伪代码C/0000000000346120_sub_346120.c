// sub_346120 at 0x346120, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_346120()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_346670:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            stack_48 = x8;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            x8 = stack_48;
            continue;
        }
    }
label_346154:
    stack_b8 = x0;
    stack_c0 = x1;
    stack_c8 = x2;
    stack_f0 = x7;
    stack_e8 = x6;
    stack_d0 = x3;
    stack_d8 = x4;
    x9 = x0 + 16;
    stack_a0 = x9;
    x10 = *(void*)(x9);
    if (w10 != 0) {
        stack_50 = x10;
        sub_346020(x0, 1, x7);
        x1 = stack_c0;
        x2 = stack_c8;
        x3 = stack_d0;
        x4 = stack_d8;
        x6 = stack_e8;
        x7 = stack_f0;
        x9 = stack_a0;
        x10 = stack_50;
        x5 = x0;
        x0 = stack_b8;
    } else {
        x5 = xzr;
    }
    if (((w5 >> 0) & 1) == 0) {
        if (w10 == 0) {
            x0 = sub_345f50(x0, x7);
            x2 = x0 ^ 1;
            x0 = stack_b8;
            x1 = stack_c0;
            x3 = stack_d0;
            x4 = stack_d8;
            x6 = stack_e8;
            x7 = stack_f0;
            x9 = stack_a0;
            x5 = x2;
            x2 = stack_c8;
        } else {
            x5 = 1;
        }
        if (((w5 >> 0) & 1) == 0) {
label_346234:
            x5 = x0 + 8;
            x8 = *(void*)(x0);
            x8 = *(void*)(x5);
            x9 = *(void*)(x0 + 0x48)[0]; x10 = *(void*)(x0 + 0x48)[1];
            if (w10 == 0) {
label_34651c:
                sub_333200();
                while (true) {
label_346520:
                    x1 = *(void*)(x9);
                    if (w1 == 0) {
                        goto label_346578;
                    } else {
                        wzr = w1 + 1;
                        if (wzr == 0) {
                            break;
                        } else {
                            x3 = x1 + 1;
                            w4 = *(uint64_t*)0x6e65b0;
                            if (((w4 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxr x27, [x9]");
                                    if (x27 != x1) {
                                        break;
                                    } else {
                                        __asm("stlxr w27, x3, [x9]");
                                        if (x27 == 0) break;
                                        continue;
                                    }
                                    break;
                                }
                                __asm("cset x4, eq");
                            } else {
                                x27 = x1;
                                __asm("casal x27, x3, [x9]");
                                __asm("cset x4, eq");
                            }
                            if (((w4 >> 0) & 1) == 0) {
                                continue;
                            } else {
                                goto label_346574;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
                sub_346720();
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                __asm("lsr x11, x8, #0x22");
                __asm("udiv w12, w11, w10");
                w11 = w12 * w10;
                if (x1 == 0) {
label_34626c:
                    x9 = *(void*)(x0 + 0x30)[0]; x10 = *(void*)(x0 + 0x30)[1];
                    if (w10 == 0) {
label_346514:
                        sub_333200();
label_346518:
                        sub_36bea0();
                        goto label_34651c;
                    } else {
                        __asm("udiv w11, w8, w10");
                        w8 = w11 * w10;
                        x11 = *(void*)(x0 + 0x28);
                        x11 = x8 + x11;
                        x11 = x7 + x11;
                        x11 += 2;
                        if (x10 >= x11) {
                            x9 = xzr;
label_3462b4:
                            x10 = *(void*)(x0 + 0x30)[0]; x11 = *(void*)(x0 + 0x30)[1];
                            if (x8 > x11 /* unsigned */) {
label_34650c:
                                sub_36bea0();
label_346510:
                                sub_36bea0();
                                goto label_346514;
                            } else {
                                x12 = *(void*)(x0 + 0x40);
                                x13 = x8 - x12;
                                x13 = x8 & ((int64_t)x13 >> 63);
                                x14 = *(void*)(x0 + 0x28);
                                x15 = x12 - x8;
                                x16 = x10 + (x13 << 3);
                                x14 = x7 + x14;
                                x11 -= x8;
                                if (x11 == 0) {
label_346508:
                                    sub_36bea0();
                                    goto label_34650c;
                                } else {
                                    x14 += 2;
                                    *(void*)(x10 + (x13 << 3)) = x14;
                                    if (x11 <= 1 /* unsigned */) {
label_346504:
                                        sub_36bea0();
                                        goto label_346508;
                                    } else {
                                        *(void*)(x16 + 8) = x2;
                                        x10 = *(void*)(x0 + 0x28);
                                        x13 = x10 + 2;
                                        if (x15 < x13 /* unsigned */) {
label_346500:
                                            sub_36bea0();
                                            goto label_346504;
                                        } else {
                                            if (x13 < 2 /* unsigned */) {
label_3464fc:
                                                sub_36bea0();
                                                goto label_346500;
                                            } else {
                                                stack_90 = x5;
                                                stack_78 = x11;
                                                stack_98 = x16;
                                                stack_68 = x9;
                                                x13 = x15 - 2;
                                                x13 = xzr - x13;
                                                __asm("asr x13, x13, #0x3f");
                                                x13 &= 16;
                                                x13 = x16 + x13;
                                                __asm("csel x4, x4, x10, lt");
                                                if (x3 != x13) {
                                                    stack_88 = x12;
                                                    stack_58 = x8;
                                                    stack_80 = x15;
                                                    stack_70 = x4;
                                                    __asm("lsl x2, x4, #0x3");
                                                    sub_36c0b0(x13, x3);
                                                    x0 = stack_b8;
                                                    x4 = stack_70;
                                                    x5 = stack_90;
                                                    x6 = stack_e8;
                                                    x7 = stack_f0;
                                                    x8 = stack_58;
                                                    x9 = stack_68;
                                                    x11 = stack_78;
                                                    x12 = stack_88;
                                                    x15 = stack_80;
                                                    x16 = stack_98;
                                                }
                                                x2 = *(void*)(x0 + 0x28);
                                                x3 = x2 + 2;
                                                if (x15 < x3 /* unsigned */) {
label_3464f8:
                                                    sub_36bea0();
                                                    goto label_3464fc;
                                                } else {
                                                    x10 = x4 + 2;
                                                    if (x3 < x10 /* unsigned */) {
label_3464f4:
                                                        sub_36bea0();
                                                        goto label_3464f8;
                                                    } else {
                                                        x2 -= x4;
                                                        x3 = x4 + x8;
                                                        x3 = x12 - x3;
                                                        x3 -= 2;
                                                        x3 = xzr - x3;
                                                        x3 = x10 & ((int64_t)x3 >> 63);
                                                        x4 = x2 + 2;
                                                        x3 = x16 + (x3 << 3);
                                                        if (x4 != 2) {
                                                            __asm("lsl x1, x2, #0x3");
                                                            sub_36bf00(x3);
                                                            x0 = stack_b8;
                                                            x5 = stack_90;
                                                            x6 = stack_e8;
                                                            x7 = stack_f0;
                                                            x9 = stack_68;
                                                            x11 = stack_78;
                                                            x16 = stack_98;
                                                        }
                                                        x1 = xzr;
                                                        while (true) {
                                                            if (x7 <= x1) {
                                                                goto label_346430;
                                                            } else {
                                                                x2 = *(void*)(x0 + 0x28);
                                                                x2 = x1 + x2;
                                                                x2 += 2;
                                                                x3 = *(void*)(x6 + (x1 << 3));
                                                                if (x11 > x2 /* unsigned */) {
                                                                    *(void*)(x16 + (x2 << 3)) = x3;
                                                                    x1 += 1;
                                                                    continue;
                                                                } else {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        sub_36bea0();
                                                        goto label_3464f4;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (x8 >= x10 /* unsigned */) {
                                goto label_346510;
                            } else {
                                *(void*)(x9 + (x8 << 3)) = xzr;
                                x9 = *(void*)(x0 + 0x38);
                                x9 -= x8;
                                x8 = xzr;
                                goto label_3462b4;
                            }
                        }
                    }
                } else {
                    if (x11 >= x10 /* unsigned */) {
                        goto label_346518;
                    } else {
                        x10 = *(void*)(x1);
                        *(void*)(x9 + (x11 << 3)) = x10;
                        goto label_34626c;
                    }
                }
            }
        } else {
            goto label_346520;
        }
    } else {
        x10 = x0 + 0x18;
        x11 = *(void*)(x9);
        x12 = *(void*)(x10);
        while (true) {
            if (w11 == 0) {
                goto label_346608;
            } else {
                __asm("lsr x13, x11, #0x20");
                x13 += 1;
                __asm("lsl x13, x13, #0x20");
                w14 = *(uint64_t*)0x6e65b0;
                if (((w14 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x27, [x9]");
                        if (x27 != x11) {
                            break;
                        } else {
                            __asm("stlxr w27, x13, [x9]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x14, eq");
                } else {
                    x27 = x11;
                    __asm("casal x27, x13, [x9]");
                    __asm("cset x14, eq");
                }
                if (((w14 >> 0) & 1) == 0) {
                    x11 = *(void*)(x9);
                    x12 = *(void*)(x10);
                    continue;
                } else {
                    goto label_346604;
                }
                break;
            }
            break;
        }
label_34660c:
        if (w11 != 0) {
            w9 = w11;
            stack_60 = x9;
            x7 = 1;
            x8 = x7;
            sub_346120(x0, xzr, x12, xzr, xzr, xzr, sp + 0x60);
            x0 = stack_b8;
            x1 = stack_c0;
            x2 = stack_c8;
            x3 = stack_d0;
            x4 = stack_d8;
            x6 = stack_e8;
            x7 = stack_f0;
        }
        goto label_346234;
    }
    stack_b0 = x30;
    stack_8 = x29;
    stack_d0 = x3;
    stack_e8 = x6;
    if (x0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x9 = *(void*)(x0 + 0x28);
        if (x4 > x9) {
            sub_365130("", 0x17);
            goto label_346670;
        } else {
            goto label_346154;
        }
    }
    while (true) {
label_346430:
        x1 = x7 + x9;
        x2 = *(void*)(x5);
        x3 = *(void*)(x0 + 0x28);
        x1 += x3;
        x1 += 2;
        __asm("lsr x3, x2, #0x22");
        x3 += 1;
        x1 = x2 + x1;
        x1 |= (x3 << 34);
        x3 = *(void*)(x0);
        x3 = x1 - x3;
        __asm("sbfx x3, x3, #0x0, #0x1e");
        if (((x3 >> 63) & 1) != 0) {
            x4 = *(void*)(x0 + 0x38);
            x3 += x4;
        }
    }
label_3464d4:
    if (!(/* Lt */ flags)) {
        if (((x2 >> 32) & 1) != 0) {
            x0 += 0x80;
            sub_30b390();
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    x4 = *(void*)(x0 + 0x38);
    x6 = x2 & 0x100000000;
    x6 = x1 | x6;
    __asm("csel x1, x6, x1, lt");
    w6 = *(uint64_t*)0x6e65b0;
    if (((w6 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x5]");
            if (x27 != x2) {
                break;
            } else {
                __asm("stlxr w27, x1, [x5]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x6, eq");
    } else {
        x27 = x2;
        __asm("casal x27, x1, [x5]");
        __asm("cset x6, eq");
    }
    if (((w6 >> 0) & 1) == 0) {
        goto label_346430;
    }
    goto label_3464d4;
label_346574:
    sub_346720();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_346578:
    __asm("lsr x1, x1, #0x20");
    x1 += 1;
    __asm("lsl x1, x1, #0x20");
    x1 += 1;
    x3 = x0 + 0x18;
    *(void*)(x3) = x2;
    *(void*)(x9) = x1;
    sub_346720();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_346604:
    goto label_34660c;
label_346608:
    x12 = xzr;
    goto label_34660c;
}

