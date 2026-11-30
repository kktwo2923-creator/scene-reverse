// sub_30ff10 at 0x30ff10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ff10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_10 = x30;
    stack_8 = x29;
    x2 = x1;
    x3 = xzr;
    x4 = xzr;
    while (true) {
label_30ff5c:
        if (x4 >= 8 /* unsigned */) {
            *(void*)(x1) = w3;
            x4 -= 8;
            __asm("lsr x3, x3, #0x8");
            x1 += 1;
            continue;
        }
    }
label_3100b8:
    x5 = x1;
    x2 = x5 - x2;
    x5 = xzr - x4;
    x5 &= 7;
    x0 = x4 + (x2 << 3);
    x2 = x5 + x4;
    while (true) {
        if (x2 != 0) {
            *(void*)(x1) = w3;
            x2 -= 8;
            __asm("lsr x3, x3, #0x8");
            x1 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30ff38:
    x0 = x7;
    x4 = x5;
    x1 = x9;
    goto label_30ff5c;
    w5 = *(void*)(x0);
    x6 = x5 & 0x7f;
    x7 = x0 + 1;
    x8 = x5;
    if (((w8 >> 7) & 1) != 0) {
        if (x6 == 0) {
            x0 = xzr;
            x5 = xzr;
label_310238:
            w6 = *(void*)(x7);
            x8 = x6 & 0x7f;
            __asm("lsl x8, x8, x0");
            x7 += 1;
            __asm("csel x8, x8, xzr, lo");
            x5 |= x8;
            if (((w6 >> 7) & 1) != 0) {
label_310234:
                x0 += 7;
                goto label_310238;
            }
            x6 = x5;
        }
        x0 = xzr;
        x5 = xzr;
        while (true) {
            w8 = *(void*)(x7);
            x9 = x8 & 0x7f;
            __asm("lsl x9, x9, x0");
            x7 += 1;
            __asm("csel x9, x9, xzr, lo");
            x5 |= x9;
            if (((w8 >> 7) & 1) != 0) {
                x0 += 7;
                continue;
            } else {
                break;
            }
            break;
        }
        x5 = x6 * x5;
        if (x6 > 0x39 /* unsigned */) {
            x6 -= x4;
            x8 = x6 + 7;
            x9 = x1;
            x1 -= ((uint64_t)x8 >> 3);
            x8 = x1;
            x6 &= 7;
            if (x6 == 0) {
                x11 = 8;
            } else {
                w10 = *(void*)(x1);
                x11 = 8;
                x12 = x11 - x6;
                __asm("lsr x10, x10, x12");
                __asm("lsl x10, x10, x4");
                x1 = x8 + 1;
                x3 |= x10;
                x4 = x6 + x4;
                x5 -= x6;
            }
            __asm("lsr x6, x5, #0x3");
            while (true) {
                if (x6 != 0) {
                    w8 = *(void*)(x1);
                    __asm("lsl x8, x8, x4");
                    x6 -= 1;
                    x1 += 1;
                    x10 = x9 + 1;
                    __asm("csel x8, x8, xzr, lo");
                    x8 = x3 | x8;
                    *(void*)(x9) = w8;
                    __asm("lsr x3, x8, #0x8");
                    x9 = x10;
                    continue;
                } else {
                    break;
                }
                break;
            }
            x5 &= 7;
            if (x5 == 0) {
                x6 = 1;
                x5 = x4;
            } else {
                w1 = *(void*)(x1);
                x6 = 1;
                __asm("lsl x8, x6, x5");
                x8 -= 1;
                x1 = x8 & x1;
                __asm("lsl x1, x1, x4");
                x5 += x4;
                __asm("csel x1, x1, xzr, lo");
                x3 |= x1;
            }
        } else {
            x8 = x1 - 1;
            x0 = x4;
            x9 = x3;
            while (true) {
                if (x4 < x6 /* unsigned */) {
                    w10 = *(void*)(x8);
                    x3 = x10 | (x3 << 8);
                    x4 += 8;
                    x8 -= 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            if (/* BelowEq */ flags) {
                x6 = x4;
            } else {
                x8 = x4 - x6;
                __asm("lsr x10, x3, x8");
                __asm("csel x3, x10, xzr, lo");
            }
            if (x6 != 1) {
                x4 = x6 + x6;
                if (x4 > 0x39 /* unsigned */) {
label_310144:
                    x4 = x6;
                    while (true) {
label_310158:
                        if (x4 > x5 /* unsigned */) {
                            break;
                        } else {
                            __asm("lsl x6, x3, x0");
                            x8 = x4 + x0;
                            __asm("csel x6, x6, xzr, lo");
                            x6 = x9 | x6;
                            while (true) {
                                if (x8 >= 8 /* unsigned */) {
                                    *(void*)(x1) = w6;
                                    __asm("lsr x6, x6, #0x8");
                                    x8 -= 8;
                                    x1 += 1;
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                            x5 -= x4;
                            x0 = x8;
                            x9 = x6;
                            continue;
                        }
                        break;
                    }
                    if (x5 == 0) {
                        x4 = 1;
                        x8 = x0;
                    } else {
                        x4 = 1;
                        __asm("lsl x6, x4, x5");
                        x8 = x0 + x5;
                        __asm("csel x5, x6, xzr, lo");
                        x5 -= 1;
                        x3 &= x5;
                        __asm("lsl x3, x3, x0");
                        __asm("csel x3, x3, xzr, lo");
                        x9 |= x3;
                    }
                    x6 = 1;
                    x11 = 8;
                    x5 = x8;
                    x3 = x9;
                    x9 = x1;
                } else {
                    x4 = x6;
                    while (true) {
                        if (x6 <= 0x40 /* unsigned */) {
                            __asm("lsl x8, x3, x6");
                            __asm("csel x8, x8, xzr, lo");
                            x3 |= x8;
                            x6 += x6;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    if (x4 == 0) {
                        sub_333200();
                        goto label_310234;
                    } else {
                        x8 = 0x39;
                        __asm("udiv x10, x8, x4");
                        x6 = x10 * x4;
                        x4 = 1;
                        __asm("lsl x10, x4, x6");
                        __asm("csel x10, x10, xzr, lo");
                        x10 -= 1;
                        x3 &= x10;
                        goto label_310144;
                    }
                }
            } else {
                if (x3 != 1) {
                    x4 = x5;
                } else {
                    x3 = 0x1ffffffffffffff;
                    x4 = 0x39;
                }
                goto label_310158;
            }
        }
        goto label_30ff38;
    }
    if (x6 != 0) {
        x0 = xzr;
        while (true) {
            if (x0 < ((uint64_t)x6 >> 3) /* unsigned */) {
                w8 = *(void*)(x7);
                __asm("lsl x8, x8, x4");
                x8 = x3 | x8;
                *(void*)(x1) = w8;
                __asm("lsr x3, x8, #0x8");
                x0 += 1;
                x7 += 1;
                x1 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
        x5 &= 7;
        if (x5 != 0) {
            w6 = *(void*)(x7);
            __asm("lsl x6, x6, x4");
            x3 |= x6;
            x4 = x5 + x4;
            x7 += 1;
        }
        x6 = 1;
        x11 = 8;
        x5 = x4;
        x9 = x1;
        goto label_30ff38;
    }
    goto label_3100b8;
}

