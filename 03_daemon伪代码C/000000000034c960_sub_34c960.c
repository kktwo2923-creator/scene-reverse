// sub_34c960 at 0x34c960, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34c960(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    if (w0 >= 0x41 /* unsigned */) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_58 = w0;
        w3 = w0;
        x4 += 0xf40;
        x4 += (x3 << 3);
        x4 = *(void*)(x4);
        __asm("ubfiz x5, x0, #0x3, #0x20");
        x5 += (x5 << 1);
        x6 += 0x240;
        x3 = x6 + (x3 << 2);
        x6 += 0x4a0;
        x5 = *(void*)(x6 + x5);
        w3 = *(void*)(x3);
        if (w3 == 0) {
label_34ca88:
            if (x4 == 1) {
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (x4 != 0) {
label_34cacc:
                    stack_18[0] = x1; stack_18[1] = x2;
                    sub_36c920(w0, x1, x2, x3, x4);
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    if (((w5 >> 8) & 1) == 0) {
                        if (x4 != 0) {
                            goto label_34cacc;
                        } else {
                            sub_332ac0(x0, xzr);
                            sub_34c6a0(stack_58);
                            x0 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        x0 = 1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        } else {
            w3 = *(uint64_t*)0x6e55c0;
            if (((w3 >> 0) & 1) == 0) {
                goto label_34ca88;
            } else {
                if (x4 == 0) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    stack_60 = x1;
                    stack_68 = x2;
                    stack_30 = x4;
                    stack_38[0] = x1; stack_38[1] = x2;
                    x3 = *(void*)(x1 + 8);
                    if (w3 == 0) {
label_34c9ec:
                        if (w0 == 13) {
label_34ca04:
                            x0 = sub_34b7d0(sp + 0x38);
                            if (x0 == 0) {
label_34ca40:
                                x1 = stack_30;
                                if (x1 != 1) {
                                    stack_8 = x1;
                                    w0 = stack_58;
                                    stack_10 = w0;
                                    x0 = stack_60;
                                    x1 = stack_68;
                                    stack_18[0] = x0; stack_18[1] = x1;
                                    sub_36c920();
                                }
                                x0 = 1;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x1 = *(void*)(x0 + 0x30);
                                if (x1 == 0) {
                                    goto label_34ca40;
                                } else {
                                    x2 = *(void*)(x1 + 0xb8);
                                    if (x2 == 0) {
                                        goto label_34ca40;
                                    } else {
                                        w2 = *(void*)(x1 + 0x11a);
                                        if (((w2 >> 0) & 1) != 0) {
                                            goto label_34ca40;
                                        } else {
                                            w1 = *(void*)(x1 + 0x118);
                                            if (((w1 >> 0) & 1) != 0) {
                                                goto label_34ca40;
                                            } else {
                                                x0 = xzr;
                                                x29 = stack_8;
                                                x30 = stack_0;
                                                return x0;
                                            }
                                        }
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
                        wzr = w3 + 6;
                        if (wzr == 0) {
                            goto label_34c9ec;
                        } else {
                            if (((w5 >> 3) & 1) != 0) {
                                goto label_34ca04;
                            } else {
                                goto label_34c9ec;
                            }
                        }
                    }
                }
            }
        }
    }
}

