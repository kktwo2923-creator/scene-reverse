// sub_33ded0 at 0x33ded0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33ded0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33e2e0:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_33e1c4:
    x1 = xzr;
    x4 = x3;
    x3 = x2;
    x2 = x0;
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    x5 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x5 + 0xd0);
    stack_60 = x5;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    while (true) {
        if (x1 >= 4) {
            break;
        } else {
            x6 = *(void*)(x28 + 0x30);
            x7 = *(void*)(x6 + 0x668);
            x8 = 0x5f89e29b87429bd1;
            x7 -= x8;
            x8 = -0x18fc812e5f4bd725;
            x8 ^= x7;
            __asm("umulh x9, x7, x8");
            x8 = x7 * x8;
            *(void*)(x6 + 0x668) = x7;
            x27 += 0xbc8;
            x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
            x8 ^= x9;
            w9 = *(uint64_t*)0x6b9bc0;
            if (w9 == 0) {
                goto label_33e2d8;
            } else {
                __asm("udiv w10, w8, w9");
                w8 = w10 * w9;
                if (w7 == 0) {
                    goto label_33e2d4;
                } else {
                    __asm("udiv w11, w10, w7");
                    w10 = w11 * w7;
                    if (x10 >= x7 /* unsigned */) {
                        goto label_33e2d0;
                    } else {
                        stack_38 = x1;
                        w6 = *(void*)(x6 + (x10 << 2));
                        __asm("cset x7, eq");
                        stack_24 = w7;
                        x4 = xzr;
                        x10 = 1;
                        while (true) {
                            stack_28[0] = w4; stack_28[1] = w9;
                            stack_30[0] = w8; stack_30[1] = w6;
                            if (((w10 >> 0) & 1) == 0) {
                                x11 = x4 + 1;
                                stack_28 = w11;
                                x6 = x8 + x6;
                                if (w9 == 0) {
                                    goto label_33e2cc;
                                } else {
                                    __asm("udiv w8, w6, w9");
                                    w6 = w8 * w9;
                                    stack_30 = w6;
label_33dfdc:
                                    w6 = stack_28[0]; w8 = stack_28[1];
                                    if (w8 == w6) {
                                        break;
                                    } else {
                                        x6 += 0x688;
                                        w6 = *(uint64_t*)0x6bd688;
                                        __asm("ubfx x6, x6, #0x0, #0x8");
                                        if (w6 != 0) {
                                            goto label_33e1e4;
                                        } else {
                                            x27 += 0x6d0;
                                            x6 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
                                            w9 = stack_30;
                                            x11 = x9;
                                            if (x11 >= x8 /* unsigned */) {
                                                goto label_33e2c8;
                                            } else {
                                                x6 = *(void*)(x6 + (x11 << 3));
                                                if (x5 != x6) {
                                                    if (x1 != 3) {
                                                        x13 = 1;
                                                        x8 = xzr;
label_33e074:
                                                        stack_27 = w10;
                                                        if (((w8 >> 0) & 1) == 0) {
label_33e14c:
                                                            x27 += 0x6f0;
                                                            x8 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
                                                            w11 = stack_30;
                                                            x12 = x11 & 0x1f;
                                                            __asm("ubfx x11, x11, #0x5, #0x1b");
                                                            __asm("lsl x12, x13, x12");
                                                            if (x9 <= x11 /* unsigned */) {
                                                                sub_36bea0();
                                                                while (true) {
label_33e224:
                                                                    x6 = x5 + 0x190;
                                                                    w7 = *(void*)(x6);
                                                                    w8 = *(void*)(x5 + 0x194);
                                                                    if (w7 == w8) {
                                                                        goto label_33e290;
                                                                    } else {
                                                                        x8 = x5 + 0x198;
                                                                        x9 = x7 & 0xff;
                                                                        x8 = *(void*)(x8 + (x9 << 3));
                                                                        x9 = x7 + 1;
                                                                        w10 = *(uint64_t*)0x6e65b0;
                                                                        if (((w10 >> 0) & 1) == 0) {
                                                                            while (true) {
                                                                                __asm("ldaxr w27, [x6]");
                                                                                if (w27 != w7) {
                                                                                    break;
                                                                                } else {
                                                                                    __asm("stlxr w27, w9, [x6]");
                                                                                    if (x27 == 0) break;
                                                                                    continue;
                                                                                }
                                                                                break;
                                                                            }
                                                                            __asm("cset x10, eq");
                                                                        } else {
                                                                            __asm("sxtw x27, w7");
                                                                            __asm("casal w27, w9, [x6]");
                                                                            __asm("cset x10, eq");
                                                                        }
                                                                        if (((w10 >> 0) & 1) == 0) {
                                                                            continue;
                                                                        } else {
                                                                            goto label_33e284;
                                                                        }
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
label_33e298:
                                                                if (x6 != 0) {
                                                                    goto label_33e2a4;
                                                                } else {
                                                                    x2 = 1;
label_33e12c:
                                                                    x5 = stack_60;
                                                                    x6 = stack_58;
                                                                    w7 = stack_24;
                                                                    w10 = stack_27;
                                                                    x13 = 1;
                                                                    x3 = x2;
                                                                    x2 = x1;
                                                                    x1 = stack_38;
                                                                    goto label_33e14c;
                                                                }
                                                            } else {
                                                                x8 += (x11 << 2);
                                                                w8 = *(void*)(x8);
                                                                if ((w8 & w12) != 0) {
label_33dfa4:
                                                                    w4 = stack_28[0]; w9 = stack_28[1];
                                                                    w8 = stack_30[0]; w6 = stack_30[1];
                                                                    continue;
                                                                } else {
                                                                    stack_48 = x2;
                                                                    stack_40 = x0;
                                                                    x0 = sub_345b60(x5, x6, x7, w3);
                                                                    if (x0 != 0) {
                                                                        goto label_33e204;
                                                                    } else {
                                                                        x0 = stack_40;
                                                                        x1 = stack_38;
                                                                        x2 = stack_48;
                                                                        w3 = stack_26;
                                                                        x5 = stack_60;
                                                                        w7 = stack_24;
                                                                        w10 = stack_27;
                                                                        x13 = 1;
                                                                        goto label_33dfa4;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            stack_58 = x6;
                                                            stack_50 = x2;
                                                            stack_25 = w3;
                                                            x27 = *(void*)(x6);
                                                            x3 = 0x3568;
                                                            x3 = x6 + x3;
                                                            sub_354a30(x3, x0, xzr);
                                                            if (x1 == 0) {
                                                                x3 = stack_50;
label_33e0c0:
                                                                x1 = x3;
                                                            } else {
                                                                x3 = stack_50;
                                                                if (x3 != 0) {
                                                                    if (x1 >= x3) {
                                                                        goto label_33e0c0;
                                                                    }
                                                                }
                                                            }
                                                            if (((w2 >> 0) & 1) == 0) {
                                                                w2 = stack_25;
                                                                goto label_33e12c;
                                                            } else {
                                                                x5 = stack_60;
                                                                x6 = *(void*)(x5 + 0x998);
                                                                if (x6 == 0) {
                                                                    x8 = xzr;
                                                                } else {
                                                                    x7 = x5 + 0x998;
                                                                    w8 = *(uint64_t*)0x6e65b0;
                                                                    if (((w8 >> 0) & 1) == 0) {
                                                                        while (true) {
                                                                            __asm("ldaxr x27, [x7]");
                                                                            if (x27 != x6) {
                                                                                break;
                                                                            } else {
                                                                                __asm("stlxr w27, xzr, [x7]");
                                                                                if (x27 == 0) break;
                                                                                continue;
                                                                            }
                                                                            break;
                                                                        }
                                                                        __asm("cset x8, eq");
                                                                    } else {
                                                                        x27 = x6;
                                                                        __asm("casal x27, xzr, [x7]");
                                                                        __asm("cset x8, eq");
                                                                    }
                                                                }
                                                                if (((w8 >> 0) & 1) == 0) {
                                                                    goto label_33e224;
                                                                } else {
                                                                    x2 = 1;
                                                                }
                                                                goto label_33e298;
                                                            }
                                                        }
                                                    } else {
                                                        x27 += 0x710;
                                                        x8 = *(void*)(x27)[0]; x11 = *(void*)(x27)[1];
                                                        x12 = x9 & 0x1f;
                                                        __asm("ubfx x9, x9, #0x5, #0x1b");
                                                        x13 = 1;
                                                        __asm("lsl x12, x13, x12");
                                                        if (x11 <= x9 /* unsigned */) {
                                                            goto label_33e2c4;
                                                        } else {
                                                            x8 += (x9 << 2);
                                                            w8 = *(void*)(x8);
                                                            __asm("cset x8, ne");
                                                            goto label_33e074;
                                                        }
                                                    }
                                                } else {
                                                    x13 = 1;
                                                    goto label_33dfa4;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                x10 = xzr;
                                goto label_33dfdc;
                            }
                        }
                        x1 += 1;
                        continue;
                    }
                }
            }
        }
    }
    goto label_33e1c4;
label_33e1e4:
    x1 = xzr;
    x3 = x2;
    x4 = 1;
    x2 = x0;
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33e204:
    x1 = xzr;
    x2 = stack_40;
    x3 = stack_48;
    w4 = stack_26;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33e284:
    x6 = x8;
    x2 = xzr;
    goto label_33e298;
label_33e290:
    x6 = xzr;
    x2 = xzr;
    goto label_33e298;
label_33e2a4:
    x3 = x1;
    w4 = stack_25;
    x1 = x2;
    x2 = x0;
    x0 = x6;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33e2c4:
    sub_36bea0();
label_33e2c8:
    sub_36bea0();
label_33e2cc:
    sub_333200();
label_33e2d0:
    sub_36bea0();
label_33e2d4:
    sub_333200();
label_33e2d8:
    sub_333200();
    goto label_33e2e0;
}

