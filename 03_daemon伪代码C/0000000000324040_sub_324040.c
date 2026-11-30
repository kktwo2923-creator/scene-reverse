// sub_324040 at 0x324040, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_324040()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x80;
        if (x17 <= x16 /* unsigned */) {
label_324e2c:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_3243c8:
    __asm("ubfx x11, x8, #0xd, #0xd");
    x6 = *(void*)(x6 + (x10 << 3));
    x27 = *(void*)(x6);
    x10 = 0x10800;
    x6 += x10;
    __asm("ubfx x8, x8, #0xd, #0x3");
    x10 = 1;
    __asm("lsl x8, x10, x8");
    x6 += ((uint64_t)x11 >> 3);
    __asm("mvn x8, x8");
    w11 = *(uint64_t*)0x6e65b0;
    if (((w11 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxrb w12, [x6]");
            x11 = x12 & x8;
            __asm("stlxrb w27, w11, [x6]");
            if (x27 == 0) break;
        }
    } else {
        __asm("mvn x27, x8");
        __asm("ldclralb w27, w11, [x6]");
    }
label_324424:
    w6 = *(uint64_t*)0x6be531;
    if (((w6 >> 0) & 1) != 0) {
label_32443c:
        x6 = *(void*)(x3 + 0x68);
        x6 -= 16;
        if (x6 > 0x1f0 /* unsigned */) {
            x6 = *(void*)(x3 + 0x48);
            x27 = *(void*)(x6);
        } else {
            x6 = *(void*)(x3 + 0x18);
            x8 = 0x1f80;
            x6 += x8;
            x27 = *(void*)(x6);
            x6 += 0x40;
        }
        stack_c0 = x6;
        stack_c8 = w10;
        stack_d0 = xzr;
        x6 = *(void*)(x3 + 0x40);
        x27 = *(void*)(x6);
        stack_d8 = x6;
        stack_e0 = w10;
        stack_e8 = xzr;
        x0 = xzr;
        while (true) {
            w6 = *(void*)(x3 + 0x32);
            if (x0 >= x6 /* unsigned */) {
                break;
            } else {
                x6 = stack_c0;
                w8 = stack_c8;
                w6 = *(void*)(x6);
                x6 &= x8;
                __asm("ubfx x6, x6, #0x0, #0x8");
                if (w6 == 0) {
                    x6 = stack_e8;
                    w8 = *(void*)(x3 + 0x30);
                    if (x8 > x6 /* unsigned */) {
label_324bc8:
                        x6 = *(void*)(x3 + 0x68);
                        x8 = *(void*)(x3 + 0x18);
                        x6 *= x0;
                        w8 = *(uint64_t*)0x6bd531;
                        if (((w8 >> 0) & 1) != 0) {
                            stack_58 = x0;
                            stack_38 = x6;
                            w8 = *(uint64_t*)0x6bd530;
                            if (((w8 >> 0) & 1) != 0) {
                                sub_3596d0();
                                x2 = stack_40;
                                x3 = stack_48;
                                x4 = stack_f0;
                                w5 = stack_2c;
                                x6 = stack_38;
                                w7 = stack_34;
                                w9 = stack_27;
                                x10 = 1;
                                x8 = x1;
                                x11 = x0;
                                x0 = stack_58;
                                w1 = stack_110;
                            } else {
                                x8 = xzr;
                                x11 = xzr;
                            }
                            if (x8 != 0) {
                                stack_a0 = x11;
                                sub_356690(x11, x8, x6);
                                x3 = stack_a0;
                                w4 = *(void*)(x3 + 0x350);
                                if (w4 == 0) {
                                    x4 = x3 + 0x320;
                                    *(void*)(x4) = wzr;
                                } else {
                                    x4 -= 1;
                                    *(void*)(x3 + 0x350) = w4;
                                }
                                x4 = *(void*)(x3 + 0x108);
                                x5 = x4 - 1;
                                *(void*)(x3 + 0x108) = w5;
                                if (w4 == 1) {
                                    w3 = *(void*)(x28 + 0xb1);
                                    if (((w3 >> 0) & 1) != 0) {
                                        x3 = -0x522;
                                        *(void*)(x28 + 16) = x3;
                                    }
                                }
                                x0 = stack_58;
                                w1 = stack_110;
                                x2 = stack_40;
                                x3 = stack_48;
                                x4 = stack_f0;
                                w5 = stack_2c;
                                x6 = stack_38;
                                w7 = stack_34;
                                w9 = stack_27;
                                x10 = 1;
                            }
                        }
                        x8 = *(uint64_t*)0x6e60a4;
                        if (w8 != 0) {
                            x8 = xzr;
                            while (true) {
                                if (x8 < x2 /* unsigned */) {
                                    x11 = -0x21524111;
                                    *(void*)(x6 + x8) = w11;
                                    x8 += 4;
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                        }
                    } else {
                        w6 = stack_e0;
                        x8 = stack_d8;
                        w8 = *(void*)(x8);
                        x6 = x8 & x6;
                        __asm("ubfx x6, x6, #0x0, #0x8");
                        if (w6 != 0) {
                            goto label_324bc8;
                        }
                    }
                }
                w6 = stack_c8;
                x8 = x6;
                if (w8 != 0x80) {
                    x6 += x6;
                    stack_c8 = w6;
                } else {
                    x6 = stack_c0;
                    x6 += 1;
                    stack_c0 = x6;
                    stack_c8 = w10;
                }
                x6 = stack_d0;
                x6 += 1;
                stack_d0 = x6;
                w6 = stack_e0;
                x8 = x6;
                if (w8 != 0x80) {
                    x6 += x6;
                    stack_e0 = w6;
                } else {
                    x6 = stack_d8;
                    x6 += 1;
                    stack_d8 = x6;
                    stack_e0 = w10;
                }
                x6 = stack_e8;
                x6 += 1;
                stack_e8 = x6;
                x0 += 1;
                continue;
            }
            break;
        }
    } else {
        x6 = *(uint64_t*)0x6e70a4;
        if (w6 != 0) {
            goto label_32443c;
        }
    }
    x6 = *(void*)(x3 + 0x68);
    x6 -= 16;
    if (x6 <= 0x1f0 /* unsigned */) {
        sub_31de10(x3, *(void*)(x3 + 0x48));
        w1 = stack_110;
        x2 = stack_40;
        x3 = stack_48;
        x4 = stack_f0;
        w5 = stack_2c;
        w7 = stack_34;
        w9 = stack_27;
    }
    w6 = *(void*)(x3 + 0x30);
    x8 = x6;
    w10 = *(void*)(x3 + 0x32);
    if (w8 < w10 /* unsigned */) {
        x8 = x6;
        x10 = *(void*)(x3 + 0x40)[0]; x11 = *(void*)(x3 + 0x40)[1];
        x27 = *(void*)(x11);
        x27 = *(void*)(x10);
        x12 = x6 & 7;
        x11 += ((uint64_t)x8 >> 3);
        w11 = *(void*)(x11);
        x8 = x10 + ((uint64_t)x8 >> 3);
        w8 = *(void*)(x8);
        __asm("bic x8, x11, x8");
        __asm("ubfx x8, x8, #0x0, #0x8");
        __asm("lsr x8, x8, x12");
        __asm("ubfx x8, x8, #0x0, #0x8");
        if (w8 != 0) {
            sub_325040(x3, x1, x2, x3, x4, x5, w6);
            w1 = stack_110;
            x2 = stack_40;
            x3 = stack_48;
            x4 = stack_f0;
            w5 = stack_2c;
            w6 = stack_2a;
            w7 = stack_34;
            w9 = stack_27;
        }
        __asm("ubfx x6, x6, #0x3, #0xd");
        x6 += 1;
label_324b0c:
        w8 = *(void*)(x3 + 0x32);
        x8 += 7;
        if (x6 < ((uint64_t)x8 >> 3) /* unsigned */) {
            x8 = *(void*)(x3 + 0x40)[0]; x10 = *(void*)(x3 + 0x40)[1];
            x27 = *(void*)(x10);
            x27 = *(void*)(x8);
            w10 = *(void*)(x10 + x6);
            w8 = *(void*)(x8 + x6);
            __asm("bic x8, x10, x8");
            __asm("ubfx x8, x8, #0x0, #0x8");
            if (w8 != 0) {
                sub_325040(x3, x1, x2, x3, x4, x5, x6);
                w1 = stack_110;
                x2 = stack_40;
                x3 = stack_48;
                x4 = stack_f0;
                w5 = stack_2c;
                x6 = stack_50;
                w7 = stack_34;
                w9 = stack_27;
            }
label_324b08:
            x6 += 1;
            goto label_324b0c;
        }
    }
    w6 = *(void*)(x3 + 0x32);
    x6 += 7;
    x0 = xzr;
    x8 = xzr;
    while (true) {
        if (x0 < ((uint64_t)x6 >> 3) /* unsigned */) {
            x10 = *(void*)(x3 + 0x48);
            x27 = *(void*)(x10);
            x10 = *(void*)(x10 + x0);
            __asm("fmov d0, x10");
            __asm("cnt v0.8b, v0.8b");
            __asm("uaddlv h0, v0.8b");
            __asm("fmov x10, d0");
            x8 += x10;
            x0 += 8;
            continue;
        } else {
            break;
        }
        break;
    }
    w6 = *(void*)(x3 + 0x60);
    __asm("ubfx x10, x8, #0x0, #0x10");
    x11 = x6;
    x6 -= x8;
    if (w11 < w10 /* unsigned */) {
label_324af8:
        sub_365130("", 0x20);
        goto label_324b08;
    }
    stack_30 = w10;
    stack_28 = w6;
    *(void*)(x3 + 0x60) = w8;
    *(void*)(x3 + 0x30) = wzr;
    *(void*)(x3 + 0x34) = wzr;
    w8 = *(uint64_t*)0x6be530;
    if (((w8 >> 0) & 1) != 0) {
        x8 = *(void*)(x28 + 0x30);
        x8 = *(void*)(x8 + 0xd0);
        __asm("ubfx x11, x6, #0x0, #0x10");
        x12 = *(void*)(x3 + 0x68);
        x27 = *(void*)(x8);
        x13 = *(void*)(x8 + 0x1210);
        x11 *= x12;
        *(void*)(x8 + 0x1210) = x11;
    }
    x1 = *(void*)(x3 + 0x48);
    x0 = sub_32a310(*(void*)(x3 + 0x32), x1);
    x1 = stack_48;
    *(void*)(x1 + 0x48) = x0;
    x2 = *(void*)(x1 + 0x50);
    if (x2 != 0) {
        sub_335860(x1);
        x1 = stack_48;
    }
    sub_30f840(x1, xzr);
    x2 = stack_f0;
    w3 = *(void*)(x2);
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 1) {
label_324ae8:
        sub_365130("", 0x27);
        goto label_324af8;
    }
    x1 = stack_48;
    w3 = *(void*)(x1 + 0x58);
    w4 = stack_34;
    if (w3 != w4) {
        goto label_324ae8;
    }
    w4 = stack_2c;
    x5 = x4 + 1;
    if (w3 == w5) {
label_324ad8:
        sub_365130("", 0x11);
        goto label_324ae8;
    }
    x5 = x4 + 3;
    if (w3 == w5) {
        goto label_324ad8;
    }
    x3 = x1 + 0x58;
    *(void*)(x3) = w4;
    w3 = *(void*)(x1 + 0x65);
    if (((w3 >> 0) & 1) == 0) {
        w2 = stack_27;
        __asm("ubfx x3, x2, #0x1, #0x7");
        if (w3 == 0) {
            w0 = stack_110;
            if (((w0 >> 0) & 1) != 0) {
                x0 = xzr;
                return x0;
            } else {
                w3 = stack_28;
                if (w3 != 0) {
                    x0 += 0xdc0;
                    x0 = sub_3307c0();
                    x27 = *(void*)(x0);
                    x1 = x0 + 0x268;
                    w2 = *(uint64_t*)0x6e55b0;
                    if (((w2 >> 0) & 1) == 0) {
                        x2 = 1;
                        while (true) {
                            __asm("ldaxr x3, [x1]");
                            x3 += x2;
                            __asm("stlxr w27, x3, [x1]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x2 = 1;
                        __asm("ldaddal x2, x3, [x1]");
                        x3 += x2;
                    }
                    x1 = x0 + 0x260;
                    w2 = *(uint64_t*)0x6e55b0;
                    if (((w2 >> 0) & 1) == 0) {
                        x2 = stack_40;
                        while (true) {
                            __asm("ldaxr x3, [x1]");
                            x3 += x2;
                            __asm("stlxr w27, x3, [x1]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x2 = stack_40;
                        __asm("ldaddal x2, x3, [x1]");
                        x3 += x2;
                    }
                    x0 += 0xdc0;
                    sub_330890();
                    w1 = *(uint64_t*)0x6e55b0;
                    if (((w1 >> 0) & 1) == 0) {
                        x1 = stack_40;
                        x2 += 0xa90;
                        while (true) {
                            __asm("ldaxr x3, [x2]");
                            x3 += x1;
                            __asm("stlxr w27, x3, [x2]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x1 = stack_40;
                        x2 += 0xa90;
                        __asm("ldaddal x1, x3, [x2]");
                        x3 += x1;
                    }
                    x2 = *(uint64_t*)0x6e60b8;
                    if (w2 <= 0) {
                        x0 = &sub_324e50;
                        stack_78 = x0;
                        x0 = stack_48;
                        x1 += 0xd60;
                        stack_80[0] = x0; stack_80[1] = x1;
                        x0 = sp + 0x78;
                        sub_3699f0(x0);
                    } else {
                        x2 = stack_48;
                        *(void*)(x2 + 0x70) = xzr;
                        x0 = *(void*)(x2 + 0x18);
                        x2 = xzr - x1;
                        w3 = *(uint64_t*)0x6e55b0;
                        if (((w3 >> 0) & 1) == 0) {
                            x3 += 0xa98;
                            while (true) {
                                __asm("ldaxr x4, [x3]");
                                x4 += x2;
                                __asm("stlxr w27, x4, [x3]");
                                if (x27 == 0) break;
                            }
                        } else {
                            x3 += 0xa98;
                            __asm("ldaddal x2, x4, [x3]");
                            x4 += x2;
                        }
                        sub_313350();
                    }
                    x0 = 1;
                    return x0;
                } else {
                    if (x2 >= 0x88 /* unsigned */) {
                        sub_36bea0(0x88);
label_324aa8:
                        sub_36bea0(0x88);
label_324ab0:
                        sub_36bea0(0x88);
label_324ab8:
                        sub_36bea0(0x44);
label_324ac0:
                        sub_36bea0(0x88);
label_324ac8:
                        sub_365130("", 0x2a);
                        goto label_324ad8;
                    } else {
                        x3 += 0x40;
                        x2 = x3 + (x2 << 8);
                        x2 += 0x58;
                        __asm("ubfx x3, x4, #0x1, #0x1");
                        x3 = 0x28;
                        __asm("csel x3, x3, xzr, ne");
                        sub_3300e0(x2 + x3);
                        x0 = xzr;
                        return x0;
                    }
                }
            }
        } else {
            w3 = stack_28;
            x5 = x3;
            if (w5 == 0) {
label_324828:
                w0 = stack_110;
                if (((w0 >> 0) & 1) != 0) {
                    x0 = xzr;
                    return x0;
                } else {
                    w0 = stack_30;
                    if (w0 == 0) {
                        x0 = &sub_324ef0;
                        stack_78 = x0;
                        x0 += 0xd60;
                        stack_80[0] = x1; stack_80[1] = x0;
                        x0 = sp + 0x78;
                        sub_3699f0(x0);
                        x0 = 1;
                        return x0;
                    } else {
                        w3 = *(void*)(x1 + 0x32);
                        if (w0 != w3) {
                            if (x2 >= 0x88 /* unsigned */) {
                                goto label_324aa8;
                            } else {
                                x3 += 0x40;
                                x2 = x3 + (x2 << 8);
                                x2 += 8;
                                __asm("ubfx x3, x4, #0x1, #0x1");
                                x3 = 0x28;
                                __asm("csel x3, x3, xzr, ne");
                                sub_3300e0(x2 + x3);
                                x0 = xzr;
                                return x0;
                            }
                        } else {
                            if (x2 >= 0x88 /* unsigned */) {
                                goto label_324ab0;
                            } else {
                                x3 += 0x40;
                                x2 = x3 + (x2 << 8);
                                x2 += 0x58;
                                __asm("ubfx x3, x4, #0x1, #0x1");
                                x3 = 0x28;
                                __asm("csel x3, x3, xzr, ne");
                                sub_3300e0(x2 + x3);
                                x0 = xzr;
                                return x0;
                            }
                        }
                    }
                }
            } else {
                x2 = 1;
                x0 += 0xdc0;
                x0 = sub_3307c0(x0, x1, w2);
                x27 = *(void*)(x0);
                w1 = stack_27;
                __asm("ubfx x2, x1, #0x1, #0x7");
                __asm("sxtb x2, w2");
                if (x2 >= 0x44 /* unsigned */) {
                    goto label_324ab8;
                } else {
                    x3 = x0 + 0x270;
                    x2 = x3 + (x2 << 3);
                    w3 = stack_28;
                    stack_68 = x3;
                    w4 = *(uint64_t*)0x6e55b0;
                    if (((w4 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x4, [x2]");
                            x4 += x3;
                            __asm("stlxr w27, x4, [x2]");
                            if (x27 == 0) break;
                        }
                    } else {
                        __asm("ldaddal x3, x4, [x2]");
                        x4 += x3;
                    }
                    x0 += 0xdc0;
                    sub_330890();
                    x1 = stack_48;
                    x2 = *(void*)(x1 + 0x68);
                    x3 = stack_68;
                    x2 = x3 * x2;
                    w3 = *(uint64_t*)0x6e55b0;
                    if (((w3 >> 0) & 1) == 0) {
                        x3 += 0xa90;
                        while (true) {
                            __asm("ldaxr x4, [x3]");
                            x4 += x2;
                            __asm("stlxr w27, x4, [x3]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x3 += 0xa90;
                        __asm("ldaddal x2, x4, [x3]");
                        x4 += x2;
                    }
                    w2 = stack_27;
                    w4 = stack_2c;
                    goto label_324828;
                }
            }
        }
    } else {
        w0 = stack_110;
        if (((w0 >> 0) & 1) != 0) {
            goto label_324ac8;
        } else {
            w0 = stack_30;
            if (w0 == 0) {
                x0 = *(void*)(x1 + 0x20);
                x0 = xzr - x0;
                w3 = *(uint64_t*)0x6e55b0;
                if (((w3 >> 0) & 1) == 0) {
                    x3 += 0xec0;
                    while (true) {
                        __asm("ldaxr x4, [x3]");
                        x4 += x0;
                        __asm("stlxr w27, x4, [x3]");
                        if (x27 == 0) break;
                    }
                } else {
                    x3 += 0xec0;
                    __asm("ldaddal x0, x4, [x3]");
                    x4 += x0;
                }
                *(void*)(x2) = wzr;
                x0 = &sub_324f90;
                stack_90[0] = x0; stack_90[1] = x1;
                x0 = sp + 0x90;
                sub_3699f0(x0);
                x0 = xzr;
                return x0;
            } else {
                w2 = stack_27;
                if (x2 >= 0x88 /* unsigned */) {
                    goto label_324ac0;
                } else {
                    x3 += 0x40;
                    x2 = x3 + (x2 << 8);
                    x2 += 0x58;
                    __asm("ubfx x3, x4, #0x1, #0x1");
                    x3 = 0x28;
                    __asm("csel x3, x3, xzr, ne");
                    sub_3300e0(x2 + x3);
                    x0 = xzr;
                    return x0;
                }
            }
        }
    }
    x20 = sp - 0x100;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    if (w4 == 0) {
        x4 = *(void*)(x3 + 0xf0);
        if (w4 == 0) {
            x3 = *(void*)(x3);
            if (x28 != x3) {
label_324e18:
                sub_365130("", 0x1c);
                goto label_324e2c;
            }
        }
    }
    x3 = *(void*)(x0);
    if (((w1 >> 0) & 1) == 0) {
        *(void*)(x0) = xzr;
    }
    x27 = *(void*)(x3);
    x4 = x3 + 0x63;
    w5 = *(uint64_t*)0x6d9ea0;
    w6 = *(void*)(x4);
    __asm("ubfx x6, x6, #0x0, #0x8");
    if (w6 != 1) {
label_324e08:
        sub_365130("", 0x1b);
        goto label_324e18;
    }
    w6 = *(void*)(x3 + 0x58);
    x7 = x5 - 1;
    if (w6 != w7) {
        goto label_324e08;
    }
    stack_110 = w1;
    stack_48 = x3;
    stack_2c = w5;
    stack_f0 = x4;
    stack_34 = w7;
    w6 = *(uint64_t*)0x6be530;
    if (((w6 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = stack_48;
        x4 = stack_f0;
        w5 = stack_2c;
        w7 = stack_34;
        x2 = x0;
        x0 = x1;
        w1 = stack_110;
    } else {
        x0 = xzr;
        x2 = xzr;
    }
    if (x0 != 0) {
        stack_a8 = x2;
        x3 = *(void*)(x3 + 0x20);
        __asm("lsl x3, x3, #0xd");
        sub_359d60(x2, x0, x3);
        x3 = stack_a8;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x4 = x3 + 0x320;
            *(void*)(x4) = wzr;
        } else {
            x4 -= 1;
            *(void*)(x3 + 0x350) = w4;
        }
        x4 = *(void*)(x3 + 0x108);
        x5 = x4 - 1;
        *(void*)(x3 + 0x108) = w5;
        if (w4 == 1) {
            w3 = *(void*)(x28 + 0xb1);
            if (((w3 >> 0) & 1) != 0) {
                x3 = -0x522;
                *(void*)(x28 + 16) = x3;
            }
        }
        w1 = stack_110;
        x3 = stack_48;
        x4 = stack_f0;
        w5 = stack_2c;
        w7 = stack_34;
    }
    x6 = *(void*)(x3 + 0x20);
    w8 = *(uint64_t*)0x6e65b0;
    if (((w8 >> 0) & 1) == 0) {
        x8 += 0xec8;
        while (true) {
            __asm("ldaxr x9, [x8]");
            x9 += x6;
            __asm("stlxr w27, x9, [x8]");
            if (x27 == 0) break;
        }
    } else {
        x8 += 0xec8;
        __asm("ldaddal x6, x9, [x8]");
        x9 += x6;
    }
    x6 = *(void*)(x3 + 0x80);
    stack_70 = x6;
    x8 = x3 + 0x80;
    w9 = *(void*)(x3 + 0x62);
    stack_27 = w9;
    x2 = *(void*)(x3 + 0x68);
    stack_40 = x2;
    stack_b0[0] = x8; stack_b0[1] = x6;
    while (true) {
label_3241f0:
        x0 = stack_b8;
        if (x0 != 0) {
            if (x2 == 0) {
                goto label_324e04;
            } else {
                x8 = *(void*)(x0 + 8);
                __asm("udiv x8, x8, x2");
                x10 = x8 * x2;
                x11 = *(void*)(x3 + 0x18);
                x12 = *(void*)(x3 + 0x68);
                x12 -= 16;
                x13 = x10 + x11;
                if (x12 > 0x1f0 /* unsigned */) {
                    x12 = *(void*)(x3 + 0x48);
                    x27 = *(void*)(x12);
                    x11 = x12 + ((uint64_t)x8 >> 3);
label_324258:
                    x8 &= 7;
                    x12 = 1;
                    __asm("lsl x8, x12, x8");
                    w14 = *(void*)(x11);
                    x15 = x8 & x14;
                    __asm("ubfx x15, x15, #0x0, #0x8");
                    if (w15 == 0) {
                        x10 += x2;
                        while (true) {
                            if (x0 == 0) {
                                goto label_324324;
                            } else {
                                x13 = *(void*)(x0 + 8);
                                if (x13 >= x10 /* unsigned */) {
                                    goto label_32431c;
                                } else {
                                    w13 = *(void*)(x0 + 16);
                                    if (w13 != 2) {
                                        x0 = *(void*)(x0);
                                        continue;
                                    } else {
                                        goto label_324308;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
label_324328:
                        stack_60 = x10;
                        if (((w0 >> 0) & 1) != 0) {
                            while (true) {
label_324d70:
                                x0 = stack_b8;
                                if (x0 == 0) {
                                    break;
                                } else {
                                    x8 = *(void*)(x0 + 8);
                                    if (x8 >= x10 /* unsigned */) {
                                        break;
                                    } else {
                                        w11 = *(void*)(x0 + 16);
                                        x11 |= 1;
                                        __asm("ubfx x11, x11, #0x0, #0x8");
                                        x13 = *(void*)(x3 + 0x18);
                                        x8 = x13 + x8;
                                        if (w11 == 3) {
                                            x3 = *(void*)(x0);
                                            stack_b8 = x3;
                                            x4 = stack_b0;
                                            sub_329ee0(x0, x8, x2, x3);
                                            w1 = stack_110;
                                            x2 = stack_40;
                                            x3 = stack_48;
                                            x4 = stack_f0;
                                            w5 = stack_2c;
                                            x6 = stack_70;
                                            w7 = stack_34;
                                            w9 = stack_27;
                                            x10 = stack_60;
                                            x12 = 1;
                                            continue;
                                        } else {
                                            stack_b0 = x0;
                                            x8 = *(void*)(x0);
                                            stack_b8 = x8;
                                            continue;
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                        } else {
                            while (true) {
                                x0 = stack_b8;
                                if (x0 == 0) {
                                    break;
                                } else {
                                    x8 = *(void*)(x0 + 8);
                                    if (x8 < x10 /* unsigned */) {
                                        x3 = *(void*)(x3 + 0x18);
                                        x3 = *(void*)(x0);
                                        stack_b8 = x3;
                                        x4 = stack_b0;
                                        sub_329ee0(x0, x3 + x8, x2, x3);
                                        w1 = stack_110;
                                        x2 = stack_40;
                                        x3 = stack_48;
                                        x4 = stack_f0;
                                        w5 = stack_2c;
                                        x6 = stack_70;
                                        w7 = stack_34;
                                        w9 = stack_27;
                                        x10 = stack_60;
                                        x12 = 1;
                                        continue;
                                    } else {
                                        goto label_324390;
                                    }
                                    break;
                                }
                                break;
                            }
                        }
                    } else {
                        w8 = *(void*)(x0 + 16);
                        if (w8 == 5) {
                            x3 = *(void*)(x0);
                            stack_b8 = x3;
                            x4 = stack_b0;
                            *(void*)(x4) = x3;
                            x3 = 1;
                            sub_329ee0(x0, x13, x2, w3);
                            w1 = stack_110;
                            x2 = stack_40;
                            x3 = stack_48;
                            x4 = stack_f0;
                            w5 = stack_2c;
                            x6 = stack_70;
                            w7 = stack_34;
                            w9 = stack_27;
                            x12 = 1;
                            continue;
                        } else {
                            stack_b0 = x0;
                            x8 = *(void*)(x0);
                            stack_b8 = x8;
                            continue;
                        }
                    }
                } else {
                    __asm("lsr x12, x8, #0x3");
                    x14 = 0x1f80;
                    x11 = x14 + x11;
                    x27 = *(void*)(x11);
                    if (x12 >= 0x3f /* unsigned */) {
                        goto label_324dfc;
                    } else {
                        x11 += 0x40;
                        x11 += ((uint64_t)x8 >> 3);
                        goto label_324258;
                    }
                }
            }
        }
    }
    goto label_3243c8;
label_324308:
    x8 = x14 | x8;
    *(void*)(x11) = w8;
    x0 = 1;
    goto label_324328;
label_32431c:
    x0 = xzr;
    goto label_324328;
label_324324:
    x0 = xzr;
    goto label_324328;
label_324390:
    goto label_3241f0;
    if (x6 == 0) {
label_324420:
        x10 = 1;
    } else {
        x6 = *(void*)(x3 + 0x80);
        if (x6 != 0) {
            goto label_324420;
        } else {
            x6 = *(uint64_t*)0x6d9f78;
            x27 = *(void*)(x6);
            x8 = *(void*)(x3 + 0x18);
            __asm("lsr x10, x8, #0x1a");
            if (x10 >= 0x400000 /* unsigned */) {
                sub_36bea0(0x400000);
                goto label_324d70;
            } else {
                goto label_3243c8;
            }
        }
    }
    goto label_324424;
label_324dfc:
    sub_36bea0(0x3f);
label_324e04:
    sub_333200();
    goto label_324e08;
}

