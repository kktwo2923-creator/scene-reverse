// sub_3059a0 at 0x3059a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3059a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_305f40:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = x3;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            x3 = stack_20;
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        if (((w2 >> 0) & 1) != 0) {
            sub_3651c0(xzr, xzr, 16, 1, 2);
            sub_365130("", 11);
            while (true) {
label_305acc:
                x5 = *(void*)(x0 + 0x40);
                if (x5 == 0) {
                    goto label_305b88;
                } else {
                    x6 = *(void*)(x5 + 8);
                    if (x6 == 0) {
                        w6 = *(uint64_t*)0x6e5aa0;
                        if (w6 != 0) {
                            x6 = *(void*)(x0 + 0x40)[0]; x7 = *(void*)(x0 + 0x40)[1];
                            sub_36bbd0();
                            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x7;
                        }
                        *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
                    } else {
                        w7 = *(uint64_t*)0x6e5aa0;
                        if (w7 != 0) {
                            x8 = *(void*)(x0 + 0x40);
                            x9 = *(void*)(x5 + 8);
                            sub_36bbf0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x6 + 16));
                            *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x6;
                            *(void*)(x25 + 16)[0] = x8; *(void*)(x25 + 16)[1] = x9;
                        }
                        *(void*)(x6 + 16) = xzr;
                        *(void*)(x0 + 0x40) = x6;
                        *(void*)(x5 + 8) = xzr;
                    }
                    w6 = *(void*)(x5 + 0x3c);
                    if (((w6 >> 0) & 1) == 0) {
                        break;
                    } else {
                        x6 = *(void*)(x5);
                        x27 = *(void*)(x6);
                        x6 += 0x178;
                        w7 = *(uint64_t*)0x6e55b0;
                        if (((w7 >> 0) & 1) == 0) {
                            x7 = 1;
                            while (true) {
                                __asm("ldaxr w27, [x6]");
                                if (w27 != wzr) {
                                    break;
                                } else {
                                    __asm("stlxr w27, w7, [x6]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x8, eq");
                        } else {
                            x7 = 1;
                            w27 = wzr;
                            __asm("casal w27, w7, [x6]");
                            __asm("cset x8, eq");
                        }
                        if (((w8 >> 0) & 1) == 0) {
                            continue;
                        } else {
                            goto label_305b84;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
label_305b8c:
            if (x5 != 0) {
                x6 = &sub_305f70;
                stack_58[0] = x6; stack_58[1] = x0;
                sub_305fc0(x0, x5, stack_80, sp + 0x58, 3);
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
                if (x4 > x3 /* unsigned */) {
                    x3 = *(void*)(x0 + 0x28)[0]; x4 = *(void*)(x0 + 0x28)[1];
                    x5 = *(void*)(x0 + 16);
                    w6 = *(void*)(x0 + 0x18);
                    sub_363680(x3, x6 * x4, stack_80);
                    x3 = stack_78;
                    x4 = *(void*)(x3 + 0x30);
                    x4 += 1;
                    *(void*)(x3 + 0x30) = x4;
                    x5 = *(void*)(x3 + 8);
                    if (x5 == x4) {
                        *(void*)(x3 + 0x30) = xzr;
                    }
                    x1 = *(void*)(x3);
                    x1 += 1;
                    sub_30bda0(stack_48, x1);
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    w1 = stack_88;
                    if (((w1 >> 0) & 1) != 0) {
                        stack_50 = x28;
                        x0 = sub_3377c0();
                        *(void*)(x0 + 0x30) = xzr;
                        x1 = stack_38;
                        if (x1 != 0) {
                            x5 = -1;
                            *(void*)(x0 + 0x30) = x5;
                        }
                        w5 = *(uint64_t*)0x6e5aa0;
                        if (w5 != 0) {
                            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x0 + 0x18));
                            x6 = stack_80;
                            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x5;
                        } else {
                            x6 = stack_80;
                        }
                        *(void*)(x0 + 0x18) = x6;
                        x5 = x6;
                        *(void*)(x0 + 0x20) = x6;
                        w6 = *(uint64_t*)0x6e5aa0;
                        if (w6 != 0) {
                            sub_36bbe0(x0, x1, x2, x3, x4, x5, *(void*)(x0 + 0x48), *(void*)(x0));
                            *(void*)(x25) = x6;
                            x6 = stack_50;
                            *(void*)(x25 + 8)[0] = x6; *(void*)(x25 + 8)[1] = x7;
                        } else {
                            x6 = stack_50;
                        }
                        *(void*)(x0 + 0x48) = xzr;
                        *(void*)(x0) = x6;
                        *(void*)(x0 + 0x3c) = wzr;
                        w7 = *(uint64_t*)0x6e5aa0;
                        if (w7 != 0) {
                            sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x0 + 0x58));
                            x8 = stack_78;
                            *(void*)(x25)[0] = x8; *(void*)(x25)[1] = x7;
                        } else {
                            x8 = stack_78;
                        }
                        *(void*)(x0 + 0x58) = x8;
                        x7 = x8;
                        *(void*)(x0 + 0x60) = x8;
                        x27 = *(void*)(x6);
                        w8 = *(uint64_t*)0x6e5aa0;
                        if (w8 != 0) {
                            x8 = *(void*)(x6 + 0x140);
                            x9 = *(void*)(x6 + 0x88);
                            x0 = sub_36bbe0();
                            *(void*)(x25) = x0;
                            *(void*)(x25 + 8)[0] = x8; *(void*)(x25 + 8)[1] = x9;
                        }
                        *(void*)(x6 + 0x140) = x0;
                        *(void*)(x6 + 0x88) = xzr;
                        w8 = *(uint64_t*)0x6e5aa0;
                        if (w8 != 0) {
                            x8 = *(void*)(x0 + 8);
                            sub_36bbc0();
                            *(void*)(x25) = x8;
                        }
                        stack_40 = x0;
                        *(void*)(x0 + 8) = xzr;
                        x8 = *(void*)(x7 + 0x58);
                        if (x8 == 0) {
                            w8 = *(uint64_t*)0x6e5aa0;
                            if (w8 != 0) {
                                x8 = *(void*)(x0 + 16);
                                x9 = *(void*)(x7 + 0x50)[0]; x10 = *(void*)(x7 + 0x50)[1];
                                x0 = sub_36bbf0();
                                *(void*)(x25)[0] = x8; *(void*)(x25)[1] = x0;
                                *(void*)(x25 + 16)[0] = x9; *(void*)(x25 + 16)[1] = x10;
                            }
                            *(void*)(x0 + 16) = xzr;
                            *(void*)(x7 + 0x50)[0] = x0; *(void*)(x7 + 0x50)[1] = x0;
                        } else {
                            w9 = *(uint64_t*)0x6e5aa0;
                            if (w9 != 0) {
                                x9 = *(void*)(x0 + 16);
                                x10 = *(void*)(x8 + 8);
                                x11 = *(void*)(x7 + 0x58);
                                x0 = sub_36bc00();
                                *(void*)(x25) = x8;
                                *(void*)(x25 + 8)[0] = x9; *(void*)(x25 + 8)[1] = x0;
                                *(void*)(x25 + 0x18)[0] = x10; *(void*)(x25 + 0x18)[1] = x11;
                            }
                            *(void*)(x0 + 16) = x8;
                            *(void*)(x8 + 8) = x0;
                            *(void*)(x7 + 0x58) = x0;
                        }
                        x5 = x6 + 0xb9;
                        x6 = 1;
                        *(void*)(x5) = w6;
                        x5 = *(void*)(x7 + 0x60);
                        x5 = 0x2b;
                        x6 = 0x14;
                        __asm("csel x2, x5, x6, ne");
                        x0 += 0xff8;
                        sub_3651c0(x0, stack_48, x2, 6, 2);
                        x5 = stack_50;
                        x6 = *(void*)(x5 + 0x140);
                        x0 = stack_40;
                        if (x0 != x6) {
label_305f08:
                            sub_365130("", 0x1b);
label_305f18:
                            sub_30bda0(stack_48);
                            x0 += 0xf20;
                            x1 += 0x440;
                            sub_364d90();
                            goto label_305f40;
                        } else {
                            w2 = *(uint64_t*)0x6e5aa0;
                            if (w2 != 0) {
                                sub_36bbc0(x0, x1, *(void*)(x5 + 0x140));
                                *(void*)(x25) = x2;
                            }
                            *(void*)(x5 + 0x140) = xzr;
                            *(void*)(x5 + 0xb8) = wzr;
                            w2 = *(void*)(x0 + 0x3d);
                            w3 = *(uint64_t*)0x6e5aa0;
                            if (w3 != 0) {
                                sub_36bbc0(x0, x1, x2, *(void*)(x5 + 0x88));
                                *(void*)(x25) = x3;
                            }
                            stack_37 = w2;
                            *(void*)(x5 + 0x88) = xzr;
                            x3 = *(void*)(x0 + 0x30);
                            if (x3 > 0) {
                                x2 = stack_38;
                                sub_364020(x3 - x2, 2);
                                x0 = stack_40;
                                w2 = stack_37;
                            }
                            w1 = *(uint64_t*)0x6e5aa0;
                            if (w1 != 0) {
                                sub_36bbc0(x0, *(void*)(x0 + 0x58));
                                *(void*)(x25) = x1;
                            }
                            *(void*)(x0 + 0x58) = xzr;
                            x1 = xzr;
                            sub_337a50(x0, x1);
                            w0 = stack_37;
                            if (((w0 >> 0) & 1) == 0) {
                                x2 = stack_78;
                                w2 = *(void*)(x2 + 0x1c);
                                if (w2 == 0) {
                                    sub_365130("", 0x19);
                                }
                                x0 += 0xf20;
                                x1 += 0x440;
                                sub_364d90();
                                goto label_305f08;
                            } else {
                                x0 = 1;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    } else {
                        sub_30bda0(stack_48);
                        x0 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        } else {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        stack_78 = x0;
        stack_80 = x1;
        stack_88 = w2;
        x3 = *(void*)(x0 + 0x60);
        if (x3 != 0) {
            x4 = *(void*)(x28 + 0x188);
            if (x4 != x3) {
                sub_334430("", 0x2c);
                x0 = stack_78;
                x1 = stack_80;
                w2 = stack_88;
            }
        }
        if (((w2 >> 0) & 1) != 0) {
label_305a40:
            x3 = *(uint64_t*)0x6e57c8;
            if (x3 != 0) {
                sub_36c7b0();
                x0 = stack_8;
                x3 = x0;
                x0 = stack_78;
            } else {
                x3 = xzr;
            }
            x0 += 0x68;
            sub_30b8d0(x0, x1, x2, x3);
            x0 = stack_78;
            w1 = *(void*)(x0 + 0x1c);
            if (w1 != 0) {
                goto label_305f18;
            } else {
                goto label_305acc;
            }
        } else {
            w3 = *(void*)(x0 + 0x1c);
            if (w3 != 0) {
                goto label_305a40;
            } else {
                x3 = *(void*)(x0 + 8);
                if (x3 != 0) {
                    x4 = *(void*)(x0);
                    __asm("cset x3, eq");
                } else {
                    x3 = *(void*)(x0 + 0x40);
                    __asm("cset x3, ne");
                    x3 ^= 1;
                }
                if (((w3 >> 0) & 1) == 0) {
                    goto label_305a40;
                } else {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_305b84:
    goto label_305b8c;
label_305b88:
    x5 = xzr;
    goto label_305b8c;
}

