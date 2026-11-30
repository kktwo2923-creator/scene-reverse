// sub_35ded0 at 0x35ded0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ded0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xa0;
        if (x17 <= x16 /* unsigned */) {
label_35e8e8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x1 += 0x80;
    x27 = *(void*)(x1 + (x3 << 3));
    goto *x27; /* computed jump */
    x20 = sp - 0x120;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_128 = x0;
    stack_130 = x1;
    stack_138 = x2;
    stack_108[0] = x0; stack_108[1] = x1;
    x0 += 0x7a0;
    sub_2ff9b0(x0, x2, sp + 0x108);
    if (((w1 >> 0) & 1) != 0) {
        x0 = 1;
        return x0;
    } else {
        x3 = stack_128;
        x4 = stack_130;
        stack_108[0] = x3; stack_108[1] = x4;
        x0 += 0x7a0;
        x0 = sub_2ffc70(x0, stack_138, sp + 0x108);
        x27 = *(void*)(x0);
        x3 = stack_130;
        x0 = stack_128;
        if (x3 == x0) {
            x0 = 1;
            return x0;
        } else {
            w1 = *(void*)(x0 + 0x17);
            x2 = x1;
            w4 = *(void*)(x3 + 0x17);
            if (w2 != w4) {
                x0 = xzr;
                return x0;
            } else {
                x0 = sub_35cf60(x0, w1, w2);
                stack_100 = x0;
                sub_35cf60(stack_130, x1);
                x2 = stack_80;
                if (x2 != x1) {
                    x0 = xzr;
                    return x0;
                } else {
                    x0 = sub_2f3790(stack_100, x0);
                    if (((w0 >> 0) & 1) == 0) {
                        x0 = xzr;
                        return x0;
                    } else {
                        x0 = stack_128;
                        w3 = *(void*)(x0 + 0x14);
                        if (((w3 >> 0) & 1) != 0) {
                            w3 = *(void*)(x0 + 0x17);
                            x3 -= 0x11;
                            if (x3 > 8 /* unsigned */) {
                                x3 = x0 + 0x30;
label_35e014:
                                x4 = stack_130;
                                w5 = *(void*)(x4 + 0x14);
                                if (((w5 >> 0) & 1) != 0) {
                                    w5 = *(void*)(x4 + 0x17);
                                    x5 -= 0x11;
                                    if (x5 > 8 /* unsigned */) {
                                        x5 = x4 + 0x30;
label_35e08c:
                                        if (x3 != 0) {
label_35e098:
                                            if (x5 != 0) {
                                                sub_35d4e0(x0, *(void*)(x3), x2, x3, x4, x5);
                                                x0 = sub_2f2130();
                                                stack_48 = x1;
                                                stack_d8 = x0;
                                                x2 = stack_a8;
                                                sub_35d4e0(stack_130, *(void*)(x2));
                                                sub_2f2130();
                                                x2 = stack_48;
                                                if (x1 != x2) {
                                                    x0 = xzr;
                                                    return x0;
                                                } else {
                                                    x0 = sub_2f3790(stack_d8, x0);
                                                    if (((w0 >> 0) & 1) == 0) {
                                                        x0 = xzr;
                                                        return x0;
                                                    } else {
                                                        x0 = stack_128;
                                                        x4 = stack_130;
label_35e0fc:
                                                        w1 = stack_24;
                                                        if (w1 == 0) {
label_35e11c:
                                                            w3 = stack_23;
                                                            x3 -= 0x11;
                                                            if (x3 > 9 /* unsigned */) {
                                                                sub_365130("", 0x1d);
                                                                goto label_35e8e8;
                                                            } else {
                                                                x1 += 0x9c0;
                                                                x27 = *(void*)(x1 + (x3 << 3));
                                                                goto *x27; /* computed jump */
                                                            }
                                                        } else {
                                                            if (w1 > 16 /* unsigned */) {
                                                                goto label_35e11c;
                                                            } else {
                                                                x0 = 1;
                                                                return x0;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                x0 = xzr;
                                                return x0;
                                            }
                                        } else {
                                            if (x5 == 0) {
                                                goto label_35e0fc;
                                            } else {
                                                if (x3 == 0) {
                                                    x0 = xzr;
                                                    return x0;
                                                } else {
                                                    goto label_35e098;
                                                }
                                            }
                                        }
                                    } else {
                                        x1 += 0xe0;
                                        x27 = *(void*)(x1 + (x5 << 3));
                                        goto *x27; /* computed jump */
                                    }
                                } else {
                                    x5 = xzr;
                                    goto label_35e08c;
                                }
                            } else {
                                x1 += 0x80;
                                x27 = *(void*)(x1 + (x3 << 3));
                                goto *x27; /* computed jump */
                            }
                        } else {
                            x3 = xzr;
                            goto label_35e014;
                        }
                    }
                }
            }
        }
    }
}

