// sub_3571d0 at 0x3571d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3571d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x100;
        if (x17 <= x16 /* unsigned */) {
label_357444:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
    x0 = x5;
    return x0;
    x20 = sp - 0x180;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_188 = x0;
    stack_1a0 = x3;
    stack_198 = x2;
    stack_1a8 = x4;
    x5 = sp + 0x40;
    x6 = 4;
    while (true) {
        *(void*)(x5)[0] = xzr; *(void*)(x5)[1] = xzr;
        *(void*)(x5)[0] = xzr; *(void*)(x5)[1] = xzr;
        *(void*)(x5)[0] = xzr; *(void*)(x5)[1] = xzr;
        *(void*)(x5)[0] = xzr; *(void*)(x5)[1] = xzr;
        x6 -= 1;
        if (x6 == 0) break;
    }
    x5 = xzr;
    while (true) {
label_35724c:
        if (x3 <= x5) {
            break;
        } else {
            x6 = *(void*)(x0 + 16);
            if (x6 == 0) {
                break;
            } else {
                stack_30 = x5;
                stack_158 = x1;
                x4 = *(void*)(x0)[0]; x5 = *(void*)(x0)[1];
                x2 = 0x20;
                x0 = sub_3570e0(x0, sp + 0x40, x2, x2, x4, x5);
                stack_38 = x0;
                x0 = sub_357050(stack_188);
                sub_367e50(stack_148, stack_150, x0);
                x5 = stack_1a0;
                x6 = stack_188;
                x7 = stack_30;
                x8 = stack_158;
                x9 = 1;
                while (true) {
label_3572c4:
                    stack_158 = x8;
                    stack_30 = x7;
                    stack_160 = x0;
                    stack_168[0] = x1; stack_168[1] = x2;
                    if (((w9 >> 0) & 1) == 0) {
                        x0 = sub_352d70(sp + 0x160, x3, x4);
                        x5 = stack_1a0;
                        x6 = stack_188;
                        x7 = stack_30;
                        x8 = stack_158;
                        x4 = x1;
                        x3 = x0;
                    }
                }
label_3573a4:
                if (x8 != 0) {
label_357228:
                    sub_356da0(x6, x1, x2, x3, x4, x5, x6, x7);
                    x0 = stack_188;
                    x2 = stack_198;
                    x3 = stack_1a0;
                    x4 = stack_1a8;
                    x5 = stack_30;
                    x1 = stack_158;
                    continue;
                } else {
                    if (/* Below */ flags) {
                        goto label_357430;
                    } else {
                        x3 = stack_1a8;
                        x4 = x7 - x3;
                        x4 = x7 & ((int64_t)x4 >> 63);
                        x9 = x5 - x7;
                        x10 = stack_198;
                        x0 = x10 + (x4 << 3);
                        x4 = stack_38;
                        if (x4 > 0x20 /* unsigned */) {
                            goto label_357428;
                        } else {
                            __asm("csel x4, x4, x9, lt");
                            x1 = sp + 0x40;
                            if (x1 != x0) {
                                stack_140 = x4;
                                __asm("lsl x2, x4, #0x3");
                                sub_36c0b0();
                                x1 = sp + 0x40;
                                x3 = stack_1a8;
                                x4 = stack_140;
                                x5 = stack_1a0;
                                x6 = stack_188;
                                x7 = stack_30;
                                x8 = stack_158;
                                x10 = stack_198;
                            }
                            x7 = x4 + x7;
                            goto label_357228;
                        }
                    }
                }
            }
            break;
        }
        break;
    }
    x0 = x5;
    return x0;
label_3572b4:
    *(void*)(x6 + 0x58) = w9;
    x0 = stack_160[0]; x1 = stack_160[1];
    x2 = stack_170;
    x9 = xzr;
    goto label_3572c4;
    if (x5 <= x7) {
        goto label_3573a4;
    } else {
        if (x3 == 0) {
            goto label_3573a4;
        } else {
            if (((w4 >> 31) & 1) == 0) {
                x9 = stack_170;
                x27 = *(void*)(x9);
                __asm("sxtw x10, w4");
                if (x10 >= 0x100000 /* unsigned */) {
label_357438:
                    sub_36bea0(0x100000);
                    goto label_357444;
                } else {
                    x10 = x9 + (x10 << 4);
                    w9 = *(void*)(x10);
label_357344:
                    __asm("ubfx x10, x9, #0x0, #0x8");
                    if (w10 != 0x17) {
label_357374:
                        if (x8 <= 0) {
                            if (x5 <= x7 /* unsigned */) {
label_357434:
                                sub_36bea0();
                                goto label_357438;
                            } else {
                                x10 = x3 + 1;
                                x11 = stack_198;
                                *(void*)(x11 + (x7 << 3)) = x10;
                                x7 += 1;
                                goto label_3572b4;
                            }
                        } else {
                            x8 -= 1;
                            x11 = stack_198;
                            goto label_3572b4;
                        }
                    } else {
                        w10 = *(void*)(x6 + 0x58);
                        if (w10 == 10) {
                            goto label_357374;
                        } else {
                            if (w10 == 0x14) {
                                goto label_357374;
                            } else {
                                if (w10 == 15) {
                                    goto label_357374;
                                } else {
                                    x11 = stack_198;
                                    goto label_3572b4;
                                }
                            }
                        }
                    }
                }
            } else {
                x9 = stack_160;
                if (x9 == 0) {
                    x9 = xzr;
                } else {
                    w9 = *(void*)(x9 + 0x28);
                }
                goto label_357344;
            }
        }
    }
    goto label_35724c;
label_357428:
    sub_36bea0(0x20);
label_357430:
    sub_36bea0();
    goto label_357434;
}

