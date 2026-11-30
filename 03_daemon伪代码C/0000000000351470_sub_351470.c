// sub_351470 at 0x351470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_351470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x110;
        if (x17 <= x16 /* unsigned */) {
label_351b04:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3518f4:
    0 = *(void*)(x13)[0]; 0 = *(void*)(x13)[1];
    *(void*)(x12)[0] = 0; *(void*)(x12)[1] = 0;
    0 = *(void*)(x13 + 0x20)[0]; 0 = *(void*)(x13 + 0x20)[1];
    *(void*)(x12 + 0x20)[0] = 0; *(void*)(x12 + 0x20)[1] = 0;
    0 = *(void*)(x13 + 0x40);
    *(void*)(x12 + 0x40) = 0;
    x25 = *(void*)(x13 + 0x50);
    *(void*)(x12 + 0x50) = x25;
    x12 = 2;
    *(void*)(x0 + 0x28)[0] = xzr; *(void*)(x0 + 0x28)[1] = x12;
    x12 = x0 + 0x38;
    w13 = *(uint64_t*)0x6e5aa0;
    if (w13 != 0) {
        x13 = *(void*)(x0 + 0x20);
        sub_36bbd0();
        *(void*)(x25)[0] = x12; *(void*)(x25)[1] = x13;
    }
    *(void*)(x0 + 0x20) = x12;
label_351a8c:
    x12 = *(void*)(x0 + 0x28);
    x0 = stack_100;
    if (x0 != 0) {
        stack_98 = x12;
        x0 = sub_367d50(x0, stack_108, stack_b8, xzr);
        stack_d8 = x0;
        __asm("sxtw x4, w2");
        stack_e0[0] = x1; stack_e0[1] = x4;
        x12 = stack_98;
    }
    x0 = stack_b8[0]; x1 = stack_b8[1];
    x2 = stack_c8[0]; x3 = stack_c8[1];
    x4 = stack_d8[0]; x5 = stack_d8[1];
    x6 = stack_e8[0]; x7 = stack_e8[1];
    x8 = stack_f8[0]; x9 = stack_f8[1];
    x10 = stack_108;
    __asm("cset x11, ne");
    return x0;
    x20 = sp - 0x190;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_198 = x0;
    x12 = sp + 0xb8;
    *(void*)(x12)[0] = xzr; *(void*)(x12)[1] = xzr;
    *(void*)(x12 + 16)[0] = xzr; *(void*)(x12 + 16)[1] = xzr;
    *(void*)(x12 + 0x20)[0] = xzr; *(void*)(x12 + 0x20)[1] = xzr;
    *(void*)(x12 + 0x30)[0] = xzr; *(void*)(x12 + 0x30)[1] = xzr;
    *(void*)(x12 + 0x40)[0] = xzr; *(void*)(x12 + 0x40)[1] = xzr;
    *(void*)(x12 + 0x50) = xzr;
    while (true) {
        x13 = *(void*)(x0 + 0x20)[0]; x14 = *(void*)(x0 + 0x20)[1];
        if (x14 >= 2) {
            goto label_351970;
        } else {
            x15 = *(void*)(x0)[0]; x16 = *(void*)(x0)[1];
            if (x16 == 0) {
                break;
            } else {
                x1 = *(void*)(x0 + 0x18);
                if (x1 == 0) {
                    x1 = *(void*)(x0 + 16);
                    x1 -= 1;
                    x2 = xzr - x1;
                    __asm("asr x2, x2, #0x3f");
                    x2 &= 8;
                    x3 = x16 - 1;
                    x4 = *(void*)(x15);
                    *(void*)(x0 + 8)[0] = x3; *(void*)(x0 + 8)[1] = x1;
                    x1 = x15 + x2;
                    w2 = *(uint64_t*)0x6e6aa0;
                    if (w2 != 0) {
                        sub_36bbd0(x0, x1, *(void*)(x0));
                        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
                    }
                    *(void*)(x0) = x1;
                } else {
                    *(void*)(x0 + 0x18) = xzr;
                    x4 = x1;
                }
                stack_70 = x4;
                x0 = sub_367bd0(x4);
                if (x0 != 0) {
                    x0 = sub_352190(x0, x1);
                    stack_78 = x0;
                    x1 = stack_70;
                    __asm("cset x2, lo");
                    x2 = x1 - x2;
                    x0 = sub_367e50(stack_88, stack_80, x2);
                    stack_a0 = x0;
                    stack_a8[0] = x1; stack_a8[1] = x2;
                    if (((w4 >> 31) & 1) == 0) {
                        x27 = *(void*)(x2);
                        __asm("sxtw x5, w4");
                        if (x5 >= 0x100000 /* unsigned */) {
                            goto label_351af8;
                        } else {
                            x8 = x2 + (x5 << 4);
                            x5 = *(void*)(x8 + 4);
                            x6 = *(void*)(x8 + 12);
                            w7 = *(void*)(x8);
label_3516b0:
                            stack_60 = w6;
                            if (((w4 >> 31) & 1) == 0) {
                                stack_68 = x1;
                                sub_352d70(sp + 0xa0, x3, x4, x3, x4, w5, x6, w7);
                                while (true) {
                                    if (x0 == 0) {
                                        goto label_35177c;
                                    } else {
                                        x3 = stack_198;
                                        x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
                                        if (x5 == 0) {
                                            goto label_351780;
                                        } else {
                                            x4 = *(void*)(x4);
                                            x5 = x0 + 1;
                                            if (x4 == x5) {
                                                goto label_351780;
                                            } else {
                                                if (((w1 >> 31) & 1) == 0) {
                                                    x4 = stack_b0;
                                                    x27 = *(void*)(x4);
                                                    __asm("sxtw x6, w1");
                                                    if (x6 >= 0x100000 /* unsigned */) {
                                                        goto label_351af0;
                                                    } else {
                                                        x6 = x4 + (x6 << 4);
                                                        w4 = *(void*)(x6);
label_351748:
                                                        __asm("ubfx x4, x4, #0x0, #0x8");
                                                        if (w4 != 0x17) {
                                                            goto label_351774;
                                                        } else {
                                                            w4 = stack_5f;
                                                            x6 = x4;
                                                            if (w6 == 10) {
                                                                goto label_351774;
                                                            } else {
                                                                if (w6 == 0x14) {
                                                                    goto label_351774;
                                                                } else {
                                                                    if (w6 != 15) {
                                                                        sub_352d70(sp + 0xa0, x0, x1);
                                                                        continue;
                                                                    } else {
                                                                        goto label_351774;
                                                                    }
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                } else {
                                                    x4 = stack_a0;
                                                    if (x4 == 0) {
                                                        x4 = xzr;
                                                    } else {
                                                        w4 = *(void*)(x4 + 0x28);
                                                    }
                                                    goto label_351748;
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    break;
                                }
                            } else {
                                x0 = stack_88;
label_351790:
                                stack_110 = x0;
                                if (x1 != 0) {
                                    x0 = sub_352000(x1, x5);
                                    x6 = stack_60;
                                    x2 = x0;
                                } else {
                                    x1 = xzr;
                                    x2 = xzr;
                                }
                                __asm("sxtw x3, w6");
                                x0 = sub_357470(x2, x1, x2, x3);
                                sub_350360(xzr, x0, x1, x2, x3, x4, x5);
                                x2 = sp + 0x118;
                                *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                                *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
                                *(void*)(x2 + 0x20)[0] = xzr; *(void*)(x2 + 0x20)[1] = xzr;
                                *(void*)(x2 + 0x30)[0] = xzr; *(void*)(x2 + 0x30)[1] = xzr;
                                *(void*)(x2 + 0x40)[0] = xzr; *(void*)(x2 + 0x40)[1] = xzr;
                                *(void*)(x2 + 0x50) = xzr;
                                x3 = stack_70;
                                x4 = stack_110;
                                stack_118[0] = x3; stack_118[1] = x4;
                                stack_128[0] = x0; stack_128[1] = x1;
                                x3 = stack_98;
                                x4 = stack_78;
                                stack_150[0] = x3; stack_150[1] = x4;
                                x3 = stack_88;
                                x4 = stack_80;
                                stack_160[0] = x3; stack_160[1] = x4;
                                x3 = stack_198;
                                x0 = *(void*)(x3 + 0x20)[0]; x4 = *(void*)(x3 + 0x20)[1];
                                x5 = *(void*)(x3 + 0x30);
                                x1 = x4 + 1;
                                if (x5 < x1 /* unsigned */) {
                                    x4 += 0x8a0;
                                    sub_366eb0(x0, x1, x5, 1);
                                    x5 = stack_198;
                                    *(void*)(x5 + 0x30) = x2;
                                    w6 = *(uint64_t*)0x6e5aa0;
                                    if (w6 != 0) {
                                        x12 = *(void*)(x5 + 0x20);
                                        x0 = sub_36bbd0();
                                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x12;
                                    }
                                    *(void*)(x5 + 0x20) = x0;
                                    x2 = sp + 0x118;
                                    x3 = x5;
                                }
                                *(void*)(x3 + 0x28) = x1;
                                x12 = 0x58;
                                x12 = x1 * x12;
                                x12 -= 0x58;
                                x1 = x12 + x0;
                                w12 = *(uint64_t*)0x6e5aa0;
                                if (w12 != 0) {
                                    x0 += 0x8a0;
                                    sub_30e8e0(x0, x1);
                                    x1 = stack_180;
                                    x2 = sp + 0x118;
                                    x3 = stack_198;
                                }
                                0 = *(void*)(x2)[0]; 0 = *(void*)(x2)[1];
                                *(void*)(x1)[0] = 0; *(void*)(x1)[1] = 0;
                                0 = *(void*)(x2 + 0x20)[0]; 0 = *(void*)(x2 + 0x20)[1];
                                *(void*)(x1 + 0x20)[0] = 0; *(void*)(x1 + 0x20)[1] = 0;
                                0 = *(void*)(x2 + 0x40);
                                *(void*)(x1 + 0x40) = 0;
                                x25 = *(void*)(x2 + 0x50);
                                *(void*)(x1 + 0x50) = x25;
                                x7 = x3;
label_3514b4:
                                x0 = x7;
                                x12 = sp + 0xb8;
                                continue;
                            }
                        }
                    } else {
                        if (x0 == 0) {
                            x7 = xzr;
                            x6 = xzr;
                            x5 = xzr;
                            x1 = xzr;
                        } else {
                            x5 = *(void*)(x0 + 4);
                            x6 = *(void*)(x0 + 0x24);
                            w7 = *(void*)(x0 + 0x28);
                        }
                        goto label_3516b0;
                    }
                } else {
                    x12 = *(uint64_t*)0x6b9ba0;
                    if (x12 == 0) {
label_351624:
                        x7 = stack_198;
                    } else {
                        x12 = *(uint64_t*)0x6a6a00;
                        if (x12 == 0) {
                            goto label_351624;
                        } else {
                            sub_351b20(stack_70);
                            x2 = stack_198;
                            x3 = *(void*)(x2 + 0x30);
                            x4 = *(void*)(x2 + 0x20)[0]; x5 = *(void*)(x2 + 0x20)[1];
                            x6 = x5 + x1;
                            if (x3 < x6 /* unsigned */) {
                                stack_90 = x1;
                                stack_180 = x0;
                                x4 += 0x8a0;
                                x0 = sub_366eb0(x4, x6, x3, x1, x4, x5);
                                x5 = stack_98;
                                x4 = x0;
                                x3 = x2;
                                x6 = x1;
                                x0 = stack_180;
                                x1 = stack_90;
                            }
                            stack_98 = x3;
                            stack_90 = x6;
                            stack_180 = x4;
                            x6 = 0x58;
                            x6 *= x5;
                            x5 -= x3;
                            x5 = x6 & ((int64_t)x5 >> 63);
                            x5 = x4 + x5;
                            x0 += 0x8a0;
                            sub_3637f0(x0, x5, x6 - x5, x0, x1);
                            x5 = stack_90;
                            x6 = stack_98;
                            x7 = stack_198;
                            *(void*)(x7 + 0x28)[0] = x5; *(void*)(x7 + 0x28)[1] = x6;
                            w5 = *(uint64_t*)0x6e6aa0;
                            if (w5 != 0) {
                                x12 = *(void*)(x7 + 0x20);
                                sub_36bbd0();
                                x13 = stack_180;
                                *(void*)(x25)[0] = x13; *(void*)(x25)[1] = x12;
                            } else {
                                x13 = stack_180;
                            }
                            *(void*)(x7 + 0x20) = x13;
                        }
                    }
                    goto label_3514b4;
                }
            }
        }
    }
    if (x14 == 0) {
        x0 = stack_b8[0]; x1 = stack_b8[1];
        x2 = stack_c8[0]; x3 = stack_c8[1];
        x4 = stack_d8[0]; x5 = stack_d8[1];
        x6 = stack_e8[0]; x7 = stack_e8[1];
        x8 = stack_f8[0]; x9 = stack_f8[1];
        x10 = stack_108;
        x11 = xzr;
        return x0;
    } else {
        if (x14 != 1) {
label_351970:
            if (/* Ne */ flags) {
                0 = *(void*)(x13)[0]; 0 = *(void*)(x13)[1];
                *(void*)(x12)[0] = 0; *(void*)(x12)[1] = 0;
                0 = *(void*)(x13 + 0x20)[0]; 0 = *(void*)(x13 + 0x20)[1];
                *(void*)(x12 + 0x20)[0] = 0; *(void*)(x12 + 0x20)[1] = 0;
                0 = *(void*)(x13 + 0x40);
                *(void*)(x12 + 0x40) = 0;
                x25 = *(void*)(x13 + 0x50);
                *(void*)(x12 + 0x50) = x25;
                x12 = *(void*)(x0 + 0x20)[0]; x13 = *(void*)(x0 + 0x20)[1];
                if (x13 < 1 /* unsigned */) {
                    sub_36bea0();
label_351aec:
                    sub_36bea0();
label_351af0:
                    sub_36bea0(0x100000);
label_351af8:
                    sub_36bea0(0x100000);
                    goto label_351b04;
                } else {
                    x14 = *(void*)(x0 + 0x30);
                    x14 -= 1;
                    x15 = xzr - x14;
                    x13 -= 1;
                    *(void*)(x0 + 0x28)[0] = x13; *(void*)(x0 + 0x28)[1] = x14;
                    __asm("asr x13, x15, #0x3f");
                    x14 = 0x58;
                    x13 &= x14;
                    x12 = x13 + x12;
                    w13 = *(uint64_t*)0x6e5aa0;
                    if (w13 != 0) {
                        x13 = *(void*)(x0 + 0x20);
                        sub_36bbd0();
                        *(void*)(x25)[0] = x12; *(void*)(x25)[1] = x13;
                    }
                    *(void*)(x0 + 0x20) = x12;
                    goto label_351a8c;
                }
            } else {
                0 = *(void*)(x13)[0]; 0 = *(void*)(x13)[1];
                *(void*)(x12)[0] = 0; *(void*)(x12)[1] = 0;
                0 = *(void*)(x13 + 0x20)[0]; 0 = *(void*)(x13 + 0x20)[1];
                *(void*)(x12 + 0x20)[0] = 0; *(void*)(x12 + 0x20)[1] = 0;
                0 = *(void*)(x13 + 0x40);
                *(void*)(x12 + 0x40) = 0;
                x25 = *(void*)(x13 + 0x50);
                *(void*)(x12 + 0x50) = x25;
                x12 = *(void*)(x0 + 0x20)[0]; x13 = *(void*)(x0 + 0x20)[1];
                if (x13 <= 1 /* unsigned */) {
                    goto label_351aec;
                } else {
                    x1 = x0 + 0x38;
                    x2 = x12 + 0x58;
                    x12 = x0 + 0x38;
                    w13 = *(uint64_t*)0x6e5aa0;
                    if (w13 != 0) {
                        stack_170 = x12;
                        sub_36bbd0(x0, x1, x2, *(void*)(x0 + 0x20));
                        *(void*)(x25)[0] = x12; *(void*)(x25)[1] = x3;
                        x0 += 0x8a0;
                        sub_30e8e0();
                        x0 = stack_198;
                        x1 = stack_178;
                        x2 = stack_180;
                        x12 = stack_170;
                    }
                    0 = *(void*)(x2)[0]; 0 = *(void*)(x2)[1];
                    *(void*)(x1)[0] = 0; *(void*)(x1)[1] = 0;
                    0 = *(void*)(x2 + 0x20)[0]; 0 = *(void*)(x2 + 0x20)[1];
                    *(void*)(x1 + 0x20)[0] = 0; *(void*)(x1 + 0x20)[1] = 0;
                    0 = *(void*)(x2 + 0x40);
                    *(void*)(x1 + 0x40) = 0;
                    x25 = *(void*)(x2 + 0x50);
                    *(void*)(x1 + 0x50) = x25;
                    x13 = 2;
                    *(void*)(x0 + 0x30) = x13;
                    x13 = 1;
                    *(void*)(x0 + 0x20)[0] = x12; *(void*)(x0 + 0x20)[1] = x13;
                    goto label_351a8c;
                }
            }
        } else {
            goto label_3518f4;
        }
    }
label_351774:
    *(void*)(x3 + 0x18) = x5;
label_351780:
    x1 = stack_68;
    x5 = stack_64;
    x6 = stack_60;
    x0 = xzr;
    goto label_351790;
label_35177c:
    x3 = stack_198;
    goto label_351780;
}

