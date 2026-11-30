// sub_31b4b0 at 0x31b4b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31b4b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    stack_80 = xzr;
    stack_1f = wzr;
    x2 = *(void*)(x0 + 0x30);
    x2 = *(void*)(x2);
    if (x28 == x2) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x28 + 0x30);
        x3 = *(void*)(x2 + 0x108);
        if (w3 > 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = *(void*)(x2 + 0x100);
            if (x2 != 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x2 = *(void*)(x28 + 0x188);
                if (x2 != 0) {
                    stack_78 = x28;
                    w3 = *(uint64_t*)0x6e6aa0;
                    if (w3 != 0) {
                        sub_36bbc0(x0, x1, x2, *(void*)(x28 + 0x188));
                        *(void*)(x25) = x3;
                    }
                    x3 = stack_78;
                    *(void*)(x3 + 0x188) = xzr;
                    x4 = &sub_31baa0;
                    stack_48 = x4;
                    stack_50[0] = x3; stack_50[1] = x2;
                    x3 = sp + 0x48;
                    stack_80 = x3;
                    x3 = 1;
                    stack_1f = w3;
                }
                stack_98 = x0;
                __asm("cset x2, ne");
                stack_1e = w2;
                x1 = xzr;
                while (true) {
                    x3 += 0xe04;
                    w3 = *(uint64_t*)0x6e6e04;
                    __asm("ubfx x3, x3, #0x0, #0x8");
                    if (w3 != 0) {
                        goto label_31b96c;
                    } else {
                        x3 += 0xa58;
                        x3 = *(uint64_t*)0x6e7a58;
                        __asm("fmov d0, x3");
                        x3 += 0xa60;
                        x3 = *(uint64_t*)0x6e7a60;
                        x4 = *(void*)(x0 + 0x1b8);
                        x5 = xzr - x4;
                        __asm("scvtf d1, x5");
                        __asm("fmul d0, d1, d0");
                        __asm("fcvtzs x5, d0");
                        __asm("fmov d0, x3");
                        0 = *(uint64_t*)0xf14c0;
                        __asm("fmul d2, d1, d0");
                        __asm("fcvtzs x3, d2");
                        x6 += 0xa18;
                        x7 = *(uint64_t*)0x6e7a18;
                        __asm("csneg x3, x3, x4, lt");
                        x4 = 0x10000;
                        __asm("csel x5, x4, x5, lt");
                        if (x7 <= 0) {
                            x3 = x5;
label_31b688:
                            if (((w1 >> 0) & 1) == 0) {
                                stack_20 = x3;
                                w5 = *(uint64_t*)0x6bd530;
                                if (((w5 >> 0) & 1) != 0) {
                                    x0 = sub_3596d0();
                                    w2 = stack_1e;
                                    x3 = stack_20;
                                    x4 = 0x10000;
                                    0 = *(uint64_t*)0xf04c0;
                                    x5 = x0;
                                    x0 = stack_98;
                                } else {
                                    x1 = xzr;
                                    x5 = xzr;
                                }
                                if (x1 != 0) {
                                    stack_30 = x5;
                                    sub_359f10(x5);
                                    x2 = 1;
                                    x3 = stack_98;
                                    *(void*)(x3 + 0xba) = w2;
                                    x4 = stack_30;
                                    w5 = *(void*)(x4 + 0x350);
                                    if (w5 == 0) {
                                        x0 = x4 + 0x320;
                                        *(void*)(x0) = wzr;
                                    } else {
                                        x0 = x5 - 1;
                                        *(void*)(x4 + 0x350) = w0;
                                    }
                                    x0 = *(void*)(x4 + 0x108);
                                    x1 = x0 - 1;
                                    *(void*)(x4 + 0x108) = w1;
                                    if (w0 == 1) {
                                        w0 = *(void*)(x28 + 0xb1);
                                        if (((w0 >> 0) & 1) != 0) {
                                            x0 = -0x522;
                                            *(void*)(x28 + 16) = x0;
                                        }
                                    }
                                    x0 = x3;
                                    x1 = 1;
                                    w2 = stack_1e;
                                    x3 = stack_20;
                                    x4 = 0x10000;
                                    0 = *(uint64_t*)0xf04c0;
                                } else {
                                    x1 = 1;
                                    *(void*)(x0 + 0xba) = w1;
                                }
                            }
                            x1 = &sub_31ba60;
                            stack_68[0] = x0; stack_68[1] = x3;
                            x0 = sp + 0x60;
                            sub_3699f0(x0, x1);
                            x0 = stack_98;
                            x1 = *(void*)(x0 + 0x88);
                            w2 = *(uint64_t*)0x6e5aa0;
                            if (w2 != 0) {
                                sub_36bbc0(x0, x1, *(void*)(x0 + 0x88));
                                *(void*)(x25) = x2;
                            }
                            *(void*)(x0 + 0x88) = xzr;
                            if (x1 != 0) {
                                sub_3171b0();
                                x0 = stack_98;
                            }
                            x2 = *(void*)(x0 + 0x1b8);
                            if (((x2 >> 63) & 1) == 0) {
                                goto label_31b8b0;
                            } else {
                                w1 = *(void*)(x0 + 0xb1);
                                if (((w1 >> 0) & 1) == 0) {
                                    x0 = sub_31bdd0();
                                    if (((w0 >> 0) & 1) == 0) {
                                        x0 = stack_98;
                                        w2 = stack_1e;
                                        x1 = 1;
                                        continue;
                                    } else {
                                        goto label_31b7e4;
                                    }
                                } else {
                                    x0 += 0xc0;
                                    sub_369970();
                                    x0 = stack_98;
                                    w2 = stack_1e;
                                    x1 = 1;
                                    continue;
                                }
                            }
                        } else {
                            if (x7 >= x5) {
                                x8 = *(void*)(x0 + 0x1b8);
                                x3 += x8;
                                *(void*)(x0 + 0x1b8) = x3;
                                x7 = x5;
                            } else {
                                x3 = *(void*)(x0 + 0x1b8);
                                __asm("scvtf d2, x7");
                                __asm("fmul d0, d2, d0");
                                __asm("fcvtzs x8, d0");
                                x3 += x8;
                                x3 += 1;
                                *(void*)(x0 + 0x1b8) = x3;
                            }
                            x3 = xzr - x7;
                            w8 = *(uint64_t*)0x6e65b0;
                            if (((w8 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxr x8, [x6]");
                                    x8 += x3;
                                    __asm("stlxr w27, x8, [x6]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                __asm("ldaddal x3, x8, [x6]");
                                x8 += x3;
                            }
                            x3 = x5 - x7;
                            if (x3 != 0) {
                                goto label_31b688;
                            } else {
                                break;
                            }
                        }
                    }
                }
                if (((w1 >> 0) & 1) != 0) {
                    w3 = *(uint64_t*)0x6bd530;
                    if (((w3 >> 0) & 1) != 0) {
                        x0 = sub_3596d0();
                        w2 = stack_1e;
                        x3 = x0;
                        x0 = stack_98;
                    } else {
                        x1 = xzr;
                        x3 = xzr;
                    }
                    if (x1 != 0) {
                        stack_38 = x3;
                        sub_359fb0(x3);
                        x2 = stack_98;
                        *(void*)(x2 + 0xba) = wzr;
                        x2 = stack_38;
                        w3 = *(void*)(x2 + 0x350);
                        if (w3 == 0) {
                            x0 = x2 + 0x320;
                            *(void*)(x0) = wzr;
                        } else {
                            x0 = x3 - 1;
                            *(void*)(x2 + 0x350) = w0;
                        }
                        x0 = *(void*)(x2 + 0x108);
                        x1 = x0 - 1;
                        *(void*)(x2 + 0x108) = w1;
                        if (w0 == 1) {
                            w0 = *(void*)(x28 + 0xb1);
                            if (((w0 >> 0) & 1) != 0) {
                                x0 = -0x522;
                                *(void*)(x28 + 16) = x0;
                            }
                        }
                        w2 = stack_1e;
                    } else {
                        *(void*)(x0 + 0xba) = wzr;
                    }
                }
                if (((w2 >> 0) & 1) != 0) {
                    stack_1f = wzr;
                    x26 = stack_80;
                    (*x0)(*(void*)(x26));
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
    x0 = stack_98;
label_31b8b0:
    w2 = *(uint64_t*)0x6bd530;
    if (((w2 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x2 = x0;
        x0 = stack_98;
    } else {
        x1 = xzr;
        x2 = xzr;
    }
    if (x1 != 0) {
        stack_28 = x2;
        sub_359fb0(x2);
        x2 = stack_98;
        *(void*)(x2 + 0xba) = wzr;
        x2 = stack_28;
        w3 = *(void*)(x2 + 0x350);
        if (w3 == 0) {
            x0 = x2 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x3 - 1;
            *(void*)(x2 + 0x350) = w0;
        }
        x0 = *(void*)(x2 + 0x108);
        x1 = x0 - 1;
        *(void*)(x2 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    } else {
        *(void*)(x0 + 0xba) = wzr;
    }
    w0 = stack_1e;
    if (((w0 >> 0) & 1) != 0) {
        stack_1f = wzr;
        x26 = stack_80;
        (*x0)(*(void*)(x26));
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_31b96c:
    if (((w1 >> 0) & 1) != 0) {
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            w2 = stack_1e;
            x3 = x0;
            x0 = stack_98;
        } else {
            x1 = xzr;
            x3 = xzr;
        }
        if (x1 != 0) {
            stack_40 = x3;
            sub_359fb0(x3);
            x2 = stack_98;
            *(void*)(x2 + 0xba) = wzr;
            x2 = stack_40;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x0 = x2 + 0x320;
                *(void*)(x0) = wzr;
            } else {
                x0 = x3 - 1;
                *(void*)(x2 + 0x350) = w0;
            }
            x0 = *(void*)(x2 + 0x108);
            x1 = x0 - 1;
            *(void*)(x2 + 0x108) = w1;
            if (w0 == 1) {
                w0 = *(void*)(x28 + 0xb1);
                if (((w0 >> 0) & 1) != 0) {
                    x0 = -0x522;
                    *(void*)(x28 + 16) = x0;
                }
            }
            w2 = stack_1e;
        } else {
            *(void*)(x0 + 0xba) = wzr;
        }
    }
    if (((w2 >> 0) & 1) != 0) {
        stack_1f = wzr;
        x26 = stack_80;
        (*x0)(*(void*)(x26));
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

