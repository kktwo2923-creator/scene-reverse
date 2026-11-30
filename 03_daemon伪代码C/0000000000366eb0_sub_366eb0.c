// sub_366eb0 at 0x366eb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_366eb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_36743c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_366ed0:
    x5 = *(void*)(x4);
    if (x5 == 0) {
        x0 += 0x580;
        x2 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x6 = x2 + x2;
        if (x1 > x6) {
            x6 = x1;
        } else {
            if (x2 >= 0x100) {
label_367404:
                x6 = x2 + 0x300;
                x6 = x2 + ((int64_t)x6 >> 2);
                if (x1 > x6 /* unsigned */) {
label_367400:
                    x2 = x6;
                    goto label_367404;
                }
                if (x6 <= 0) {
                    x6 = x1;
                }
            } else {
            }
        }
        x7 = *(void*)(x4 + 8);
        if (x5 != 1) {
            if (x5 != 8) {
                x8 = x5 - 1;
                if ((x8 & x5) != 0) {
                    x8 = x6 * x5;
                    x3 = x5 * x3;
                    x9 = x5 * x1;
                    __asm("umulh x6, x5, x6");
                    x10 = 0x7ff8;
                    if (x8 > x10 /* unsigned */) {
                        x10 = 0x1fff;
                        x10 = x8 + x10;
                        if (x8 <= x10 /* unsigned */) {
                            x8 = x10 & -0x2000;
                        }
label_367290:
                        __asm("udiv x8, x8, x5");
                        x5 = x8 * x5;
                        __asm("cset x6, ne");
                        x2 = x1;
                        x1 = x9;
                        x9 = x8;
                    } else {
                        if (x7 == 0) {
label_3671fc:
                            x10 = x8;
                        } else {
                            if (x8 <= 0x200 /* unsigned */) {
                                goto label_3671fc;
                            } else {
                                x10 = x8 + 8;
                            }
                        }
                        if (x10 > 0x3f8 /* unsigned */) {
                            x11 = x10 - 0x381;
                            __asm("lsr x12, x11, #0x7");
                            if (x12 >= 0xf9 /* unsigned */) {
label_3673a8:
                                sub_36bea0(0xf9);
label_3673b0:
                                sub_36bea0(0x44);
label_3673b8:
                                sub_36bea0(0x44);
label_3673c0:
                                sub_36bea0(0xf9);
label_3673c8:
                                sub_36bea0(0x44);
label_3673d0:
                                sub_36bea0(0x44);
label_3673d8:
                                sub_36bea0(0xf9);
label_3673e0:
                                sub_36bea0(0x44);
label_3673e8:
                                sub_36bea0(0x44);
label_3673f0:
                                sub_36bea0(0xf9);
label_3673f8:
                                sub_36bea0(0x44);
                                goto label_367400;
                            } else {
                                x12 += 0xe60;
                                x11 = x12 + ((uint64_t)x11 >> 7);
                                w11 = *(void*)(x11);
                                if (x11 >= 0x44 /* unsigned */) {
label_3673a0:
                                    sub_36bea0(0x44);
                                    goto label_3673a8;
                                } else {
                                    x12 += 0xa00;
                                    w11 = *(void*)(x12 + (x11 << 1));
                                    x11 = x8 + x11;
                                    x8 = x11 - x10;
                                    goto label_367290;
                                }
                            }
                        } else {
                            x11 = x10 + 7;
                            x12 += 0x960;
                            x11 = x12 + ((uint64_t)x11 >> 3);
                            w11 = *(void*)(x11);
                            if (x11 >= 0x44 /* unsigned */) {
                                goto label_3673b0;
                            } else {
                                x12 += 0xa00;
                                w11 = *(void*)(x12 + (x11 << 1));
                                x11 += x8;
                                x8 = x11 - x10;
                                goto label_367290;
                            }
                        }
                    }
                } else {
                    __asm("rbit x5, x5");
                    __asm("clz x5, x5");
                    __asm("lsl x8, x6, x5");
                    __asm("lsl x3, x3, x5");
                    __asm("lsl x9, x1, x5");
                    x10 = 0x7ff8;
                    if (x8 > x10 /* unsigned */) {
                        x10 = 0x1fff;
                        x10 = x8 + x10;
                        if (x8 <= x10 /* unsigned */) {
                            x8 = x10 & -0x2000;
                        }
label_3671a4:
                        x10 = 0x1000000000000;
                        __asm("lsr x10, x10, x5");
                        __asm("lsr x8, x8, x5");
                        __asm("lsl x5, x8, x5");
                        __asm("cset x6, hi");
                        x2 = x1;
                        x1 = x9;
                        x9 = x8;
                    } else {
                        if (x7 == 0) {
label_367110:
                            x10 = x8;
                        } else {
                            if (x8 <= 0x200 /* unsigned */) {
                                goto label_367110;
                            } else {
                                x10 = x8 + 8;
                            }
                        }
                        if (x10 > 0x3f8 /* unsigned */) {
                            x11 = x10 - 0x381;
                            __asm("lsr x12, x11, #0x7");
                            if (x12 >= 0xf9 /* unsigned */) {
                                goto label_3673c0;
                            } else {
                                x12 += 0xe60;
                                x11 = x12 + ((uint64_t)x11 >> 7);
                                w11 = *(void*)(x11);
                                if (x11 >= 0x44 /* unsigned */) {
                                    goto label_3673b8;
                                } else {
                                    x12 += 0xa00;
                                    w11 = *(void*)(x12 + (x11 << 1));
                                    x11 = x8 + x11;
                                    x8 = x11 - x10;
                                    goto label_3671a4;
                                }
                            }
                        } else {
                            x11 = x10 + 7;
                            x12 += 0x960;
                            x11 = x12 + ((uint64_t)x11 >> 3);
                            w11 = *(void*)(x11);
                            if (x11 >= 0x44 /* unsigned */) {
                                goto label_3673c8;
                            } else {
                                x12 += 0xa00;
                                w11 = *(void*)(x12 + (x11 << 1));
                                x11 = x8 + x11;
                                x8 = x11 - x10;
                                goto label_3671a4;
                            }
                        }
                    }
                }
            } else {
                __asm("lsl x5, x6, #0x3");
                x8 = 0x7ff8;
                if (x5 > x8 /* unsigned */) {
                    x8 = 0x1fff;
                    x8 = x5 + x8;
                    if (x8 >= (x6 << 3) /* unsigned */) {
                        x5 = x8 & -0x2000;
                    }
label_3670ac:
                    __asm("lsl x3, x3, #0x3");
                    __asm("lsl x8, x1, #0x3");
                    __asm("lsr x9, x5, #0x3");
                    x10 = 0x200000000000;
                    __asm("cset x6, hi");
                    x2 = x1;
                    x1 = x8;
                } else {
                    if (x7 != 0) {
                        if (x5 > 0x200 /* unsigned */) {
                            x5 += 8;
                        }
                    }
                    if (x5 > 0x3f8 /* unsigned */) {
                        x8 = x5 - 0x381;
                        __asm("lsr x9, x8, #0x7");
                        if (x9 >= 0xf9 /* unsigned */) {
                            goto label_3673d8;
                        } else {
                            x9 += 0xe60;
                            x8 = x9 + ((uint64_t)x8 >> 7);
                            w8 = *(void*)(x8);
                            if (x8 >= 0x44 /* unsigned */) {
                                goto label_3673d0;
                            } else {
                                x9 += 0xa00;
                                w8 = *(void*)(x9 + (x8 << 1));
                                x9 = x5 - (x6 << 3);
                                x5 = x8 - x9;
                                goto label_3670ac;
                            }
                        }
                    } else {
                        x8 = x5 + 7;
                        x9 += 0x960;
                        x8 = x9 + ((uint64_t)x8 >> 3);
                        w8 = *(void*)(x8);
                        if (x8 >= 0x44 /* unsigned */) {
                            goto label_3673e0;
                        } else {
                            x9 += 0xa00;
                            w8 = *(void*)(x9 + (x8 << 1));
                            x9 = x5 - (x6 << 3);
                            x5 = x8 - x9;
                            goto label_3670ac;
                        }
                    }
                }
            }
        } else {
            x5 = 0x7ff8;
            if (x6 > x5 /* unsigned */) {
                x5 = 0x1fff;
                x5 = x6 + x5;
                if (x6 <= x5 /* unsigned */) {
                    x5 &= -0x2000;
                } else {
                    x5 = x6;
                }
label_366fdc:
                x8 = 0x1000000000000;
                __asm("cset x6, hi");
                x2 = x1;
                x9 = x5;
            } else {
                if (x7 == 0) {
label_366f40:
                    x5 = x6;
                } else {
                    if (x6 <= 0x200 /* unsigned */) {
                        goto label_366f40;
                    } else {
                        x5 = x6 + 8;
                    }
                }
                if (x5 > 0x3f8 /* unsigned */) {
                    x8 = x5 - 0x381;
                    __asm("lsr x9, x8, #0x7");
                    if (x9 >= 0xf9 /* unsigned */) {
                        goto label_3673f0;
                    } else {
                        x9 += 0xe60;
                        x8 = x9 + ((uint64_t)x8 >> 7);
                        w8 = *(void*)(x8);
                        if (x8 >= 0x44 /* unsigned */) {
                            goto label_3673e8;
                        } else {
                            x9 += 0xa00;
                            w8 = *(void*)(x9 + (x8 << 1));
                            x8 += x6;
                            x5 = x8 - x5;
                            goto label_366fdc;
                        }
                    }
                } else {
                    x8 = x5 + 7;
                    x9 += 0x960;
                    x8 = x9 + ((uint64_t)x8 >> 3);
                    w8 = *(void*)(x8);
                    if (x8 >= 0x44 /* unsigned */) {
                        goto label_3673f8;
                    } else {
                        x9 += 0xa00;
                        w8 = *(void*)(x9 + (x8 << 1));
                        x8 += x6;
                        x5 = x8 - x5;
                        goto label_366fdc;
                    }
                }
            }
        }
        if (((w6 >> 0) & 1) != 0) {
label_36738c:
            x0 += 0xec0;
            x1 += 0x520;
            sub_364d90();
            goto label_3673a0;
        }
        x6 = 0x1000000000000;
        if (x5 > x6 /* unsigned */) {
            goto label_36738c;
        }
        stack_68 = x0;
        stack_48 = x2;
        stack_38 = x3;
        stack_30 = x9;
        if (x7 == 0) {
            stack_40 = x5;
            stack_28 = x1;
            x0 = sub_362fc0(x5, xzr, xzr);
            stack_50 = x0;
            x3 = stack_40;
            x4 = stack_28;
            x0 += x4;
            sub_36bf00(x0, x3 - x4);
            x1 = stack_38;
            x0 = stack_50;
        } else {
            stack_88 = x4;
            sub_362fc0(x5, x4, 1);
            x1 = stack_38;
            if (x1 != 0) {
                w4 = *(uint64_t*)0x6e6aa0;
                if (((w4 >> 0) & 1) != 0) {
                    stack_50 = x0;
                    x4 = x0;
                    x5 = stack_68;
                    x3 = stack_88;
                    x6 = *(void*)(x3)[0]; x7 = *(void*)(x3)[1];
                    x6 = x1 - x6;
                    sub_30f310(x4, x5, x7 + x6);
                    x0 = stack_50;
                    x1 = stack_38;
                }
            }
        }
        sub_36c0b0(x0, stack_68, x1);
        x0 = stack_50;
        x1 = stack_48;
        x2 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_60 = x30;
    stack_8 = x29;
    x3 = x1 - x3;
    if (((x1 >> 63) & 1) != 0) {
        x0 += 0xec0;
        x1 += 0x520;
        sub_364d90();
        goto label_36743c;
    }
    goto label_366ed0;
}

