// sub_35ee40 at 0x35ee40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ee40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35f1c4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    *(void*)(x0) = wzr;
    x2 = x1;
    *(void*)(x0 + 8) = x1;
    x3 = *(void*)(x2 + 0x20);
    x1 = x3 + x1;
    x3 = xzr;
    x4 = xzr;
    x5 = xzr;
    while (true) {
        __asm("ubfx x6, x3, #0x0, #0x10");
        w7 = *(void*)(x2 + 0x38);
        if (w7 <= w6 /* unsigned */) {
            break;
        } else {
            __asm("ubfx x6, x3, #0x0, #0x10");
            __asm("ubfiz x7, x3, #0x6, #0x10");
            x6 = x7 - (x6 << 3);
            w7 = *(void*)(x1 + x6);
            x6 = x1 + x6;
            if (w7 != 1) {
                if (w7 == 2) {
                    x7 = *(void*)(x0 + 8);
                    x6 = *(void*)(x6 + 8);
                    x5 = x6 + x7;
                }
            } else {
                if (((w4 >> 0) & 1) == 0) {
                    x4 = *(void*)(x0 + 8);
                    x7 = *(void*)(x6 + 8)[0]; x8 = *(void*)(x6 + 8)[1];
                    x7 -= x8;
                    x4 = x7 + x4;
                    *(void*)(x0 + 16) = x4;
                    *(uint64_t*)0x6e58b0 = x4;
                    x4 = *(void*)(x0 + 16);
                    x6 = *(void*)(x6 + 0x28);
                    x4 = x6 + x4;
                    *(uint64_t*)0x6e58b8 = x4;
                }
                x4 = 1;
            }
            x3 += 1;
            continue;
        }
        break;
    }
    if (((w4 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x5 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                x1 = *(void*)(x0 + 0x18)[0]; x2 = *(void*)(x0 + 0x18)[1];
                x3 = *(void*)(x0 + 0x60)[0]; x4 = *(void*)(x0 + 0x60)[1];
                sub_36bbf0();
                *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
                *(void*)(x25 + 16)[0] = x3; *(void*)(x25 + 16)[1] = x4;
            }
            *(void*)(x0 + 0x18)[0] = xzr; *(void*)(x0 + 0x18)[1] = xzr;
            *(void*)(x0 + 0x60)[0] = xzr; *(void*)(x0 + 0x60)[1] = xzr;
            x1 = xzr;
            x2 = xzr;
            x3 = xzr;
            while (true) {
                x4 = 0x3fffffffffff;
                if (x1 >= x4 /* unsigned */) {
                    goto label_35f1b8;
                } else {
                    x4 = x5 + (x1 << 4);
                    x6 = *(void*)(x4);
                    if (x6 == 0) {
                        break;
                    } else {
                        x6 = *(void*)(x0 + 16);
                        x4 = *(void*)(x4)[0]; x7 = *(void*)(x4)[1];
                        x6 = x7 + x6;
                        if (x4 > 6) {
                            x7 = 0x6ffffef5;
                            if (x4 != x7) {
                                x7 = 0x6ffffff0;
                                if (x4 != x7) {
                                    x7 = 0x6ffffffc;
                                    if (x4 == x7) {
                                        w4 = *(uint64_t*)0x6e6aa0;
                                        if (w4 != 0) {
                                            sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x68));
                                            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x4;
                                        }
                                        *(void*)(x0 + 0x68) = x6;
                                    }
                                } else {
                                    w4 = *(uint64_t*)0x6e6aa0;
                                    if (w4 != 0) {
                                        sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x60));
                                        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x4;
                                    }
                                    *(void*)(x0 + 0x60) = x6;
                                }
                            } else {
                                x2 = x6;
                            }
                        } else {
                            if (x4 != 4) {
                                if (x4 != 5) {
                                    if (x4 == 6) {
                                        w4 = *(uint64_t*)0x6e5aa0;
                                        if (w4 != 0) {
                                            sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x18));
                                            *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x4;
                                        }
                                        *(void*)(x0 + 0x18) = x6;
                                    }
                                } else {
                                    w4 = *(uint64_t*)0x6e5aa0;
                                    if (w4 != 0) {
                                        sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x20));
                                        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x4;
                                    }
                                    *(void*)(x0 + 0x20) = x6;
                                }
                            } else {
                                x3 = x6;
                            }
                        }
                        x1 += 1;
                        continue;
                    }
                }
            }
            x1 = *(void*)(x0 + 0x20);
            if (x1 == 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x1 = *(void*)(x0 + 0x18);
                if (x1 == 0) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    if (x3 != 0) {
label_35f06c:
                        x1 = *(void*)(x0 + 0x68);
                        if (x1 == 0) {
                            w1 = *(uint64_t*)0x6e6aa0;
                            if (w1 != 0) {
                                sub_36bbc0(x0, *(void*)(x0 + 0x60));
                                *(void*)(x25) = x1;
                            }
                            *(void*)(x0 + 0x60) = xzr;
                        }
                        if (x2 == 0) {
                            w1 = *(void*)(x3)[0]; w2 = *(void*)(x3)[1];
                            x4 = x1 + 2;
                            if (x4 < 2 /* unsigned */) {
label_35f1b4:
                                sub_36bea0();
label_35f1b8:
                                sub_36bea0(0x3fffffffffff);
                                goto label_35f1c4;
                            } else {
                                x5 = x4 - 2;
                                x6 = 0xfffffffffffd;
                                *(void*)(x0 + 0x48)[0] = x5; *(void*)(x0 + 0x48)[1] = x6;
                                x5 = x3 + 8;
                                x1 += x2;
                                w2 = *(uint64_t*)0x6e6aa0;
                                if (w2 != 0) {
                                    sub_36bbd0(x0, x1, *(void*)(x0 + 0x40));
                                    *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x2;
                                }
                                *(void*)(x0 + 0x40) = x5;
                                x1 += 2;
                                if (x1 < x4 /* unsigned */) {
                                    sub_36bea0();
                                    goto label_35f1b4;
                                } else {
                                    x1 -= x4;
                                    x2 = 0xffffffffffff;
                                    x2 -= x4;
                                    *(void*)(x0 + 0x30)[0] = x1; *(void*)(x0 + 0x30)[1] = x2;
                                    x1 = x3 + (x4 << 2);
                                    w2 = *(uint64_t*)0x6e6aa0;
                                    if (w2 != 0) {
                                        sub_36bbd0(x0, x1, *(void*)(x0 + 0x28));
                                        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
                                    }
                                    *(void*)(x0 + 0x28) = x1;
                                    x1 = 1;
                                    *(void*)(x0) = w1;
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                }
                            }
                        } else {
                            w1 = *(void*)(x2)[0]; w3 = *(void*)(x2)[1];
                            *(void*)(x0 + 0x58) = w3;
                            w3 = *(void*)(x2 + 8);
                            x4 = x3 + x3;
                            x4 += 4;
                            x5 = 0xffffffffffff;
                            x6 = x5 - x4;
                            x7 = x1;
                            *(void*)(x0 + 0x48)[0] = x7; *(void*)(x0 + 0x48)[1] = x6;
                            x1 += (x3 << 1);
                            x1 += 4;
                            x3 = x2 + (x4 << 2);
                            x4 = x5 - x1;
                            x1 = x2 + (x1 << 2);
                            w2 = *(uint64_t*)0x6e6aa0;
                            if (w2 != 0) {
                                sub_36bbf0(x0, x1, *(void*)(x0 + 0x40), x3, x4, *(void*)(x0 + 0x28));
                                *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x2;
                                *(void*)(x25 + 16)[0] = x1; *(void*)(x25 + 16)[1] = x5;
                            }
                            *(void*)(x0 + 0x38)[0] = x4; *(void*)(x0 + 0x38)[1] = x3;
                            *(void*)(x0 + 0x28)[0] = x1; *(void*)(x0 + 0x28)[1] = x4;
                            x1 = 1;
                            *(void*)(x0 + 0x5c) = w1;
                            *(void*)(x0) = w1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        if (x2 == 0) {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            goto label_35f06c;
                        }
                    }
                }
            }
        }
    }
}

