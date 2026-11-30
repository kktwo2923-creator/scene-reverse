// sub_32fc60 at 0x32fc60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32fc60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32fff4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32fdb4:
    *(void*)(x3 + 8) = x0;
label_32ff78:
    if (/* AboveEq */ flags) {
        x0 = xzr;
    } else {
        x0 = x9 - x5;
    }
    x1 = *(void*)(x3 + 0x18);
    x0 = x1 + x0;
    *(void*)(x3 + 0x18) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    if (x1 >= x2 /* unsigned */) {
        x3 = xzr;
    } else {
        x3 = x2 - x1;
    }
    if (x3 == 0) {
label_32ffe0:
        sub_365130("", 0x29);
        goto label_32fff4;
    }
    x0 = sub_32fa90(x0, x1, x2);
    if (x0 <= 0) {
        x3 = stack_68;
        x5 = stack_40;
        x4 = xzr;
    } else {
        x3 = stack_68;
        x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
        x6 = x0 - 1;
        if (x5 <= x6 /* unsigned */) {
label_32ffdc:
            sub_36bea0();
            goto label_32ffe0;
        } else {
            x4 += (x6 << 4);
            x4 = *(void*)(x4 + 8);
            x5 = stack_40;
            __asm("cset x4, eq");
        }
    }
    x6 = *(void*)(x3)[0]; x7 = *(void*)(x3)[1];
    if (x0 >= x7) {
        x9 = stack_48;
        x8 = xzr;
    } else {
        if (/* AboveEq */ flags) {
label_32ffd8:
            sub_36bea0();
            goto label_32ffdc;
        } else {
            x8 = x6 + (x0 << 4);
            x8 = *(void*)(x8);
            x9 = stack_48;
            __asm("cset x8, eq");
        }
    }
    if (((w8 >> 0) & 1) == 0) {
        if (((w4 >> 0) & 1) == 0) {
label_32fde0:
            if (((w8 >> 0) & 1) == 0) {
                stack_28 = x0;
                x4 = *(void*)(x3 + 16);
                x8 = x7 + 1;
                if (x4 < x8) {
                    stack_38 = x4;
                    x5 = x4 + x4;
                    *(void*)(x3 + 8)[0] = x8; *(void*)(x3 + 8)[1] = x5;
                    __asm("lsl x0, x4, #0x5");
                    x0 = sub_30e2d0(x0, 8, *(void*)(x3 + 0x20), x3, x4, x5, x6, x7);
                    x3 = stack_68;
                    *(void*)(x3) = x0;
                    x4 = *(void*)(x3 + 16);
                    x5 = stack_28;
                    if (x5 > x4 /* unsigned */) {
label_32ffb0:
                        sub_36bea0();
label_32ffb4:
                        sub_36bea0();
label_32ffb8:
                        sub_36bea0();
label_32ffbc:
                        sub_36bea0();
label_32ffc0:
                        sub_36bea0();
label_32ffc4:
                        sub_36bea0();
label_32ffc8:
                        sub_36bea0();
label_32ffcc:
                        sub_36bea0();
label_32ffd0:
                        sub_36bea0();
label_32ffd4:
                        sub_36bea0();
                        goto label_32ffd8;
                    } else {
                        x4 = stack_38;
                        if (x5 > x4 /* unsigned */) {
label_32ffac:
                            sub_36bea0();
                            goto label_32ffb0;
                        } else {
                            x1 = stack_50;
                            if (x0 != x1) {
                                __asm("lsl x2, x5, #0x4");
                                sub_36c0b0();
                                x1 = stack_50;
                                x3 = stack_68;
                                x4 = stack_38;
                                x5 = stack_28;
                            }
                            x6 = *(void*)(x3)[0]; x7 = *(void*)(x3)[1];
                            x8 = x5 + 1;
                            if (x7 < x8 /* unsigned */) {
label_32ffa8:
                                sub_36bea0();
                                goto label_32ffac;
                            } else {
                                x9 = *(void*)(x3 + 16);
                                x9 -= x5;
                                x7 -= x5;
                                x7 -= 1;
                                x9 -= 1;
                                x9 = xzr - x9;
                                x8 &= ((int64_t)x9 >> 63);
                                x0 = x6 + (x8 << 4);
                                x6 = stack_30;
                                x6 -= x5;
                                x4 = x5 - x4;
                                x4 = x5 & ((int64_t)x4 >> 63);
                                x1 += (x4 << 4);
                                __asm("csel x4, x6, x7, gt");
                                if (x1 != x0) {
                                    __asm("lsl x2, x4, #0x4");
                                    sub_36c0b0();
                                    x3 = stack_68;
                                    x5 = stack_28;
                                }
                                x0 = x5;
                                x5 = stack_40;
                                x9 = stack_48;
label_32ff60:
                                x1 = *(void*)(x3)[0]; x2 = *(void*)(x3)[1];
                                if (x0 >= x2 /* unsigned */) {
                                    sub_36bea0();
                                    goto label_32ffa8;
                                } else {
                                    x0 = x1 + (x0 << 4);
                                    *(void*)(x0)[0] = x5; *(void*)(x0)[1] = x9;
                                }
                            }
                        }
                    }
                } else {
                    *(void*)(x3 + 8) = x8;
                    x4 = x0 + 1;
                    if (x4 > x8 /* unsigned */) {
                        goto label_32ffb8;
                    } else {
                        x6 = *(void*)(x3);
                        x10 = *(void*)(x3 + 16);
                        x11 = x10 - x0;
                        x11 -= 1;
                        x11 = xzr - x11;
                        x4 &= ((int64_t)x11 >> 63);
                        x7 -= x0;
                        x4 = x6 + (x4 << 4);
                        if (x0 > x8 /* unsigned */) {
                            goto label_32ffb4;
                        } else {
                            x8 = x0 - x10;
                            x8 = x0 & ((int64_t)x8 >> 63);
                            x1 = x6 + (x8 << 4);
                            if (x1 != x4) {
                                x3 = x7 + 1;
                                __asm("cinc x3, x7, gt");
                                __asm("lsl x2, x3, #0x4");
                                sub_36c0b0(x4);
                                x0 = stack_28;
                                x3 = stack_68;
                                x5 = stack_40;
                                x9 = stack_48;
                            }
                            goto label_32ff60;
                        }
                    }
                }
            } else {
                if (/* AboveEq */ flags) {
                    goto label_32ffbc;
                } else {
                    x0 = x6 + (x0 << 4);
                    *(void*)(x0) = x5;
                }
            }
        } else {
            x0 -= 1;
            if (x7 <= x0 /* unsigned */) {
                goto label_32ffc0;
            } else {
                x0 = x6 + (x0 << 4);
                *(void*)(x0 + 8) = x9;
            }
        }
    } else {
        if (((w4 >> 0) & 1) == 0) {
            goto label_32fde0;
        } else {
            if (/* AboveEq */ flags) {
                goto label_32ffd4;
            } else {
                x4 = x0 - 1;
                x8 = x6 + (x0 << 4);
                if (x7 <= x4 /* unsigned */) {
                    goto label_32ffd0;
                } else {
                    x4 = x6 + (x4 << 4);
                    x6 = *(void*)(x8 + 8);
                    *(void*)(x4 + 8) = x6;
                    x4 = *(void*)(x3)[0]; x6 = *(void*)(x3)[1];
                    if (x0 > x6 /* unsigned */) {
                        goto label_32ffcc;
                    } else {
                        x7 = *(void*)(x3 + 16);
                        x8 = x0 - x7;
                        x8 = x0 & ((int64_t)x8 >> 63);
                        x10 = x0 + 1;
                        x8 = x4 + (x8 << 4);
                        x11 = x6 - x0;
                        x7 -= x0;
                        if (x6 < x10 /* unsigned */) {
                            goto label_32ffc8;
                        } else {
                            x6 = x7 - 1;
                            x6 = xzr - x6;
                            x6 = x10 & ((int64_t)x6 >> 63);
                            x1 = x4 + (x6 << 4);
                            if (x1 != x8) {
                                x3 = x11 - 1;
                                __asm("lsl x2, x3, #0x4");
                                sub_36c0b0(x8);
                                x3 = stack_68;
                                x5 = stack_40;
                                x9 = stack_48;
                            }
                            x0 = *(void*)(x3 + 8)[0]; x1 = *(void*)(x3 + 8)[1];
                            x0 -= 1;
                            if (x1 < x0 /* unsigned */) {
                                goto label_32ffc4;
                            } else {
                                goto label_32fdb4;
                            }
                        }
                    }
                }
            }
        }
    }
    goto label_32ff78;
}

