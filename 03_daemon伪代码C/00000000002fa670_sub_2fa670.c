// sub_2fa670 at 0x2fa670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fa670()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xa0;
        if (x17 <= x16 /* unsigned */) {
label_2faebc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            stack_48[0] = x8; stack_48[1] = x9;
            stack_58[0] = x10; stack_58[1] = x11;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            x8 = stack_48[0]; x9 = stack_48[1];
            x10 = stack_58[0]; x11 = stack_58[1];
            continue;
        }
    }
label_2fac34:
    x2 = x1;
    x1 = x0;
    x0 = xzr;
    return x0;
    x20 = sp - 0x120;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_170 = x9;
    stack_168 = x8;
    stack_160 = x7;
    stack_158 = x6;
    stack_150 = x5;
    stack_148 = x4;
    stack_140 = x3;
    stack_138 = x2;
    x12 = sp + 0xc0;
    *(void*)(x12)[0] = xzr; *(void*)(x12)[1] = xzr;
    *(void*)(x12 + 16)[0] = xzr; *(void*)(x12 + 16)[1] = xzr;
    *(void*)(x12 + 0x20)[0] = xzr; *(void*)(x12 + 0x20)[1] = xzr;
    *(void*)(x12 + 0x30)[0] = xzr; *(void*)(x12 + 0x30)[1] = xzr;
    stack_c0[0] = x1; stack_c0[1] = x0;
    stack_e0 = x11;
    stack_d0[0] = x9; stack_d0[1] = x10;
    x1 = -1;
    stack_e8[0] = xzr; stack_e8[1] = x1;
    while (true) {
label_2fa6e4:
        x0 = sub_2fbcb0(x12);
        stack_68 = x0;
        stack_b8 = x1;
        x27 += 0xab0;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        if (x0 != x2) {
label_2fa71c:
            x27 += 0xad0;
            x4 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            if (x0 != x4) {
label_2fa740:
                if (x0 != 0) {
                    goto label_2fac34;
                } else {
label_2fa744:
                    x4 = stack_f0;
                    if (((x4 >> 63) & 1) == 0) {
                        x5 = stack_e0;
                        if (x5 < x4 /* unsigned */) {
                            goto label_2faeb0;
                        } else {
                            x6 = stack_d0;
                            x0 = x4;
                            x4 = x5;
                            x5 = x0;
label_2fa77c:
                            x0 = xzr;
                            while (true) {
                                stack_58 = x4;
                                stack_50 = x5;
                                stack_b0 = x6;
                                if (x0 >= 3) {
                                    goto label_2fa7f8;
                                } else {
                                    stack_a0 = x0;
                                    x0 = sub_2f3af0(x6, x5, x4, 0x20);
                                    if (((x0 >> 63) & 1) != 0) {
                                        goto label_2fac68;
                                    } else {
                                        x4 = x0 + 1;
                                        x5 = stack_50;
                                        if (x5 >= x4 /* unsigned */) {
                                            x7 = x5 - x0;
                                            x8 = stack_58;
                                            x8 -= x0;
                                            x8 -= 1;
                                            x9 = xzr - x8;
                                            x9 = x4 & ((int64_t)x9 >> 63);
                                            x10 = stack_b0;
                                            x6 = x10 + x9;
                                            x5 = x7 - 1;
                                            x7 = stack_a0;
                                            x0 = x7 + 1;
                                            x4 = x8;
                                            continue;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                            goto label_2fa7f4;
                        }
                    } else {
                        x4 = stack_e0[0]; x5 = stack_e0[1];
                        if (x4 < x5 /* unsigned */) {
                            goto label_2faeb4;
                        } else {
                            x6 = stack_d0;
                            goto label_2fa77c;
                        }
                    }
                }
            } else {
                x0 = sub_303b70();
                if (((w0 >> 0) & 1) != 0) {
                    goto label_2fac4c;
                } else {
                    x0 = stack_68;
                    x1 = stack_b8;
                    goto label_2fa740;
                }
            }
        } else {
            x0 = sub_303b70(x0, x1, x3);
            if (((w0 >> 0) & 1) != 0) {
                goto label_2fa744;
            } else {
                x0 = stack_68;
                x1 = stack_b8;
                goto label_2fa71c;
            }
        }
    }
label_2faeac:
    sub_36bea0();
label_2faeb0:
    sub_36bea0();
label_2faeb4:
    sub_36bea0();
    goto label_2faebc;
label_2fa6e0:
    x12 = sp + 0xc0;
    goto label_2fa6e4;
label_2fa7f8:
    x0 = sub_2f3af0(x6, x5, x4, 0x20);
    if (((x0 >> 63) & 1) != 0) {
        x27 += 0xa80;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = xzr;
        return x0;
    } else {
        x4 = stack_58;
        if (x0 > x4 /* unsigned */) {
label_2faea8:
            sub_36bea0();
            goto label_2faeac;
        } else {
            if (x0 == 0) {
                x27 += 0xa80;
                x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                x0 = xzr;
                return x0;
            } else {
                x5 = stack_b0;
                w6 = *(void*)(x5);
                if (w6 != 0x2f) {
                    x27 += 0xa80;
                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                    x0 = xzr;
                    return x0;
                } else {
                    x6 = x0 + 1;
                    x7 = stack_50;
                    if (x7 < x6 /* unsigned */) {
label_2faea4:
                        sub_36bea0();
                        goto label_2faea8;
                    } else {
                        stack_60 = x0;
                        x4 -= x0;
                        x7 -= x0;
                        x2 = x4 - 1;
                        stack_a0 = x2;
                        x1 = x7 - 1;
                        x4 = xzr - x2;
                        x4 = x6 & ((int64_t)x4 >> 63);
                        x0 = x5 + x4;
                        x0 = sub_2f3af0(x0, x1, x2, 0x20);
                        if (((x0 >> 63) & 1) != 0) {
                            x27 += 0xa80;
                            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                            x0 = xzr;
                            return x0;
                        } else {
                            x4 = stack_a0;
                            if (x0 > x4 /* unsigned */) {
label_2faea0:
                                sub_36bea0();
                                goto label_2faea4;
                            } else {
                                x5 = x0 + 1;
                                x6 = stack_98;
                                if (x6 < x5 /* unsigned */) {
label_2fae9c:
                                    sub_36bea0();
                                    goto label_2faea0;
                                } else {
                                    stack_98 = x0;
                                    x6 = stack_60;
                                    x7 = x0 + x6;
                                    x8 = stack_58;
                                    x9 = x8 - x7;
                                    x10 = stack_50;
                                    x7 = x10 - x7;
                                    x9 -= 2;
                                    x10 = xzr - x9;
                                    x5 &= ((int64_t)x10 >> 63);
                                    x10 = stack_110;
                                    x5 += x10;
                                    x7 -= 2;
                                    while (true) {
                                        stack_50 = x7;
                                        stack_108 = x5;
                                        stack_90 = x9;
                                        x0 = sub_2f3af0(x5, x7, x9, 0x20);
                                        if (((x0 >> 63) & 1) != 0) {
                                            goto label_2fae44;
                                        } else {
                                            x4 = x0 + 3;
                                            x5 = stack_50;
                                            if (x5 <= x4) {
                                                goto label_2fae28;
                                            } else {
                                                x6 = stack_90;
                                                if (x6 < x4 /* unsigned */) {
                                                    goto label_2fae98;
                                                } else {
                                                    x7 = stack_108;
                                                    w8 = *(void*)(x7 + x0);
                                                    x9 = x6 - x0;
                                                    x10 = x7 + x0;
                                                    x11 = 0x2d20;
                                                    if (w8 != w11) {
label_2fa8cc:
                                                        x4 = x5 - x0;
                                                        x9 -= 1;
                                                        x6 = xzr - x9;
                                                        x8 = x0 + 1;
                                                        x6 = x8 & ((int64_t)x6 >> 63);
                                                        x5 = x7 + x6;
                                                        x7 = x4 - 1;
                                                        continue;
                                                    } else {
                                                        w8 = *(void*)(x10 + 2);
                                                        if (w8 != 0x20) {
                                                            goto label_2fa8cc;
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    stack_88 = x0;
                                    x5 -= x0;
                                    x1 = x5 - 3;
                                    x2 = x9 - 3;
                                    stack_78 = x2;
                                    x5 = xzr - x2;
                                    x4 &= ((int64_t)x5 >> 63);
                                    stack_70 = x4;
                                    x0 = x7 + x4;
                                    x0 = sub_2f3af0(x0, x1, x2, 0x20);
                                    if (((x0 >> 63) & 1) != 0) {
                                        x27 += 0xa80;
                                        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                        x0 = xzr;
                                        return x0;
                                    } else {
                                        x6 = stack_78;
                                        if (x0 > x6 /* unsigned */) {
label_2fae94:
                                            sub_36bea0();
label_2fae98:
                                            sub_36bea0();
                                            goto label_2fae9c;
                                        } else {
                                            x6 = x0 + 1;
                                            x7 = stack_80;
                                            if (x7 < x6 /* unsigned */) {
label_2fae90:
                                                sub_36bea0();
                                                goto label_2fae94;
                                            } else {
                                                x7 = stack_88;
                                                x7 = x0 + x7;
                                                x8 = stack_90;
                                                x9 = x8 - x7;
                                                x2 = x9 - 4;
                                                x9 = xzr - x2;
                                                x6 &= ((int64_t)x9 >> 63);
                                                x9 = stack_100;
                                                x6 += x9;
                                                x10 = stack_50;
                                                x11 = x10 - x7;
                                                x12 = stack_168;
                                                if (x12 != 1) {
                                                    if (x12 != 2) {
label_2fae7c:
                                                        sub_3650f0("", 0x19);
label_2fae8c:
                                                        sub_36bea0();
                                                        goto label_2fae90;
                                                    } else {
                                                        if (x0 != 7) {
label_2faad8:
                                                            x4 = stack_158;
                                                            x5 = stack_150;
                                                            goto label_2fa6e0;
                                                        } else {
                                                            x6 = stack_70;
                                                            x7 = stack_108;
                                                            w6 = *(void*)(x7 + x6);
                                                            x7 = 0x6f726763;
                                                            if (w6 != w7) {
                                                                goto label_2faad8;
                                                            } else {
                                                                w6 = *(void*)(x9 + 4);
                                                                x7 = 0x7075;
                                                                if (w6 != w7) {
                                                                    goto label_2faad8;
                                                                } else {
                                                                    w6 = *(void*)(x9 + 6);
                                                                    if (w6 == 0x32) {
label_2faae4:
                                                                        x0 = stack_b0;
                                                                        x1 = stack_60;
                                                                        x2 = stack_58;
                                                                        sub_2faf00(x0, x1, x2, x0, x1, x2);
                                                                        if (x1 != 0) {
                                                                            x0 = xzr;
                                                                            return x0;
                                                                        } else {
                                                                            x4 = stack_58;
                                                                            if (x0 > x4 /* unsigned */) {
label_2fae78:
                                                                                sub_36bea0();
                                                                                goto label_2fae7c;
                                                                            } else {
                                                                                if (x0 == 1) {
                                                                                    x3 = x0;
                                                                                    x4 = stack_158;
                                                                                    x5 = stack_150;
label_2fab88:
                                                                                    if (x3 > x4 /* unsigned */) {
label_2fae74:
                                                                                        sub_36bea0();
                                                                                        goto label_2fae78;
                                                                                    } else {
label_2fab94:
                                                                                        x6 = stack_160;
                                                                                        x7 = x3 - x6;
                                                                                        x7 = x3 & ((int64_t)x7 >> 63);
                                                                                        x8 = x4 - x3;
                                                                                        x7 = x5 + x7;
                                                                                        if (/* Ne */ flags) {
                                                                                            x0 = x4;
                                                                                            x1 = x5;
                                                                                            x4 = x8;
                                                                                            x5 = x7;
                                                                                        } else {
                                                                                            if (x4 <= 1) {
                                                                                                x0 = x4;
                                                                                                x1 = x5;
                                                                                                x4 = x8;
                                                                                                x5 = x7;
                                                                                            } else {
                                                                                                x0 = x4;
                                                                                                x1 = x5;
                                                                                            }
                                                                                        }
                                                                                        stack_48 = x4;
                                                                                        stack_a8 = x5;
                                                                                        if (x4 < 3) {
label_2facfc:
                                                                                            x0 = sub_2f36a0(stack_110, stack_98, stack_a0, 0x5c);
                                                                                            x4 = x0 + (x0 << 1);
                                                                                            x5 = stack_98;
                                                                                            x1 = x5 - x4;
                                                                                            x6 = stack_48;
                                                                                            x7 = x6 + x1;
                                                                                            x8 = stack_140;
                                                                                            if (x8 < x7) {
                                                                                                x27 += 0xaa0;
                                                                                                x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                                                                                x0 = xzr;
                                                                                                return x0;
                                                                                            } else {
                                                                                                if (x8 < x1 /* unsigned */) {
label_2fae70:
                                                                                                    sub_36bea0();
                                                                                                    goto label_2fae74;
                                                                                                } else {
                                                                                                    stack_38 = x1;
                                                                                                    stack_90 = x7;
                                                                                                    x2 = stack_148;
                                                                                                    x9 = x4 + x2;
                                                                                                    x8 = x4 + x8;
                                                                                                    x8 -= x5;
                                                                                                    x9 = x5 - x9;
                                                                                                    x9 = x1 & ((int64_t)x9 >> 63);
                                                                                                    x0 = stack_138;
                                                                                                    x9 = x0 + x9;
                                                                                                    __asm("csel x6, x6, x8, lt");
                                                                                                    x8 = stack_a8;
                                                                                                    if (x8 != x9) {
                                                                                                        sub_36c0b0(x9, x8, x6);
                                                                                                        x0 = stack_138;
                                                                                                        x1 = stack_38;
                                                                                                        x2 = stack_148;
                                                                                                        x5 = stack_98;
                                                                                                    }
                                                                                                    sub_2faf00(x0, x1, x2, stack_110, x5, stack_a0);
                                                                                                    if (x1 != 0) {
                                                                                                        x0 = xzr;
                                                                                                        return x0;
                                                                                                    } else {
                                                                                                        x3 = stack_38;
                                                                                                        if (x0 != x3) {
                                                                                                            sub_3650f0("wrong unescaped len/cpu.cfs_period_us", 0x13);
                                                                                                            goto label_2fae70;
                                                                                                        } else {
                                                                                                            x0 = stack_90;
                                                                                                            x1 = xzr;
                                                                                                            x2 = xzr;
                                                                                                            return x0;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            x0 = sub_2f3790("/..netgcmbpf%v rfpr%d - TextModeTypeMapsGameExitLinkSpecVarsSizeTimeDepsLostNameInfoCallAppsFuncPathAddrDescBaseMiscCpus...", x5, 3);
                                                                                            x3 = stack_48;
                                                                                            if (((w0 >> 0) & 1) == 0) {
                                                                                                x4 = x3;
                                                                                                x5 = stack_a8;
                                                                                                goto label_2facfc;
                                                                                            } else {
                                                                                                if (/* Eq */ flags) {
label_2fac28:
                                                                                                    x4 = stack_158;
                                                                                                    x5 = stack_150;
                                                                                                    goto label_2fa6e0;
                                                                                                } else {
                                                                                                    x4 = stack_a8;
                                                                                                    w5 = *(void*)(x4 + 3);
                                                                                                    if (w5 != 0x2f) {
                                                                                                        goto label_2facfc;
                                                                                                    } else {
                                                                                                        goto label_2fac28;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    x3 = stack_158;
                                                                                    if (x0 > x3) {
label_2fab70:
                                                                                        x4 = x3;
                                                                                        x5 = stack_150;
                                                                                        goto label_2fa6e0;
                                                                                    } else {
                                                                                        stack_40 = x0;
                                                                                        x0 = sub_2f3790(stack_b0, stack_150, x0);
                                                                                        x3 = stack_40;
                                                                                        x4 = stack_158;
                                                                                        if (((w0 >> 0) & 1) == 0) {
                                                                                            x3 = x4;
                                                                                            goto label_2fab70;
                                                                                        } else {
                                                                                            if (/* Eq */ flags) {
                                                                                                x5 = stack_150;
                                                                                                goto label_2fab94;
                                                                                            } else {
                                                                                                x5 = stack_150;
                                                                                                w6 = *(void*)(x5 + x3);
                                                                                                if (w6 != 0x2f) {
                                                                                                    goto label_2fa6e0;
                                                                                                } else {
                                                                                                    goto label_2fab88;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        goto label_2faad8;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (x0 != 6) {
label_2faa10:
                                                        x4 = stack_158;
                                                        x5 = stack_150;
                                                        goto label_2fa6e0;
                                                    } else {
                                                        x4 = stack_70;
                                                        x5 = stack_108;
                                                        w4 = *(void*)(x5 + x4);
                                                        x5 = 0x6f726763;
                                                        if (w4 != w5) {
                                                            goto label_2faa10;
                                                        } else {
                                                            w4 = *(void*)(x9 + 4);
                                                            x5 = 0x7075;
                                                            if (w4 == w5) {
                                                                stack_108 = x6;
                                                                x1 = x11 - 4;
                                                                x0 = sub_2f3af0(x6, x1, x2, 0x20, x4, x5, x6, x7);
                                                                if (((x0 >> 63) & 1) != 0) {
                                                                    x27 += 0xa80;
                                                                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                                                    x0 = xzr;
                                                                    return x0;
                                                                } else {
                                                                    x3 = x0 + 1;
                                                                    x4 = stack_80;
                                                                    if (x4 < x3 /* unsigned */) {
                                                                        goto label_2fae8c;
                                                                    } else {
                                                                        x4 = stack_88;
                                                                        x4 = x0 + x4;
                                                                        x5 = stack_90;
                                                                        x5 -= x4;
                                                                        x6 = stack_50;
                                                                        x4 = x6 - x4;
                                                                        x2 = x5 - 5;
                                                                        x5 = xzr - x2;
                                                                        x3 &= ((int64_t)x5 >> 63);
                                                                        x5 = stack_108;
                                                                        x0 = sub_2fa540(x3 + x5, x4 - 5);
                                                                        if (((w0 >> 0) & 1) != 0) {
                                                                            goto label_2faae4;
                                                                        } else {
                                                                            x4 = stack_158;
                                                                            x5 = stack_150;
                                                                            goto label_2fa6e0;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                goto label_2faa10;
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
            }
        }
    }
label_2fac4c:
    x27 += 0xa70;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = xzr;
    return x0;
label_2fac68:
    x27 += 0xa80;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = xzr;
    return x0;
label_2fae28:
    x27 += 0xa80;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = xzr;
    return x0;
label_2fae44:
    x27 += 0xa80;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = xzr;
    return x0;
}

