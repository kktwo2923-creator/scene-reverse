// sub_341d80 at 0x341d80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341d80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x230;
        if (x17 <= x16 /* unsigned */) {
label_342120:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
    return x0;
    x20 = sp - 0x2b0;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x6 += 0x854;
    w6 = *(uint64_t*)0x6e5854;
    if (w6 == 0) {
        return x0;
    } else {
        if (x4 == 0) {
label_341dc8:
            stack_2b8 = x0;
            stack_2d0 = x3;
            stack_2d8 = x4;
            x6 = *(void*)(x28 + 0x30);
            x7 = *(void*)(x6 + 0xf0);
            x7 += 1;
            *(void*)(x6 + 0xf0) = w7;
            x6 = sp + 0x38;
            *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
            *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
            *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
            *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
            *(void*)(x6 + 0x40)[0] = xzr; *(void*)(x6 + 0x40)[1] = xzr;
            *(void*)(x6 + 0x50)[0] = xzr; *(void*)(x6 + 0x50)[1] = xzr;
            x7 = sp + 0x98;
            x8 = 8;
            while (true) {
                *(void*)(x7)[0] = xzr; *(void*)(x7)[1] = xzr;
                *(void*)(x7)[0] = xzr; *(void*)(x7)[1] = xzr;
                *(void*)(x7)[0] = xzr; *(void*)(x7)[1] = xzr;
                *(void*)(x7)[0] = xzr; *(void*)(x7)[1] = xzr;
                x8 -= 1;
                if (x8 == 0) break;
            }
            x7 = *(void*)(x4 + 0x148);
            if (w7 <= 0) {
label_341e80:
                if (x4 == 0) {
label_341eac:
                    sub_356850(x6, x0, x1, x2, x3, 14);
                } else {
                    x7 = *(void*)(x4 + 0x380);
                    if (x7 == 0) {
                        goto label_341eac;
                    } else {
                        sub_356850(x6, *(void*)(x4 + 0x388), x7, xzr, x3, 10);
                    }
                }
                x0 = xzr;
label_341edc:
                if (x0 > 0x40 /* unsigned */) {
label_342090:
                    sub_36bea0(x0, 0x40);
label_342098:
                    stack_298 = x1;
                    x4 = *(void*)(x4 + 0xb8);
                    x2 = *(void*)(x4 + 0x68)[0]; x1 = *(void*)(x4 + 0x68)[1];
                    sub_356850(x6, x1, x2, xzr, x4, 2);
                    x0 = stack_298;
                    goto label_341edc;
                }
                stack_298 = x0;
                x5 = 0x40;
                x4 = x5 - x0;
                x5 = x0 - 0x40;
                x5 = x0 & ((int64_t)x5 >> 63);
                x6 = sp + 0x98;
                x0 = sub_3571d0(sp + 0x38, xzr, x6 + (x5 << 3), x4);
                x5 = stack_298;
                x5 = x0 + x5;
                if (x5 <= 0) {
                    x5 = *(uint64_t*)0x6e58b0;
                    x6 = stack_2b8;
                    if (x6 < x5 /* unsigned */) {
label_341f58:
                        x5 = *(uint64_t*)0x697198;
                        if (x6 <= x5 /* unsigned */) {
                            x0 = x6;
                        } else {
                            x5 = &sub_341c00;
                            x0 = x5 + 4;
                        }
                    } else {
                        x5 = *(uint64_t*)0x6e58b8;
                        if (x6 >= x5 /* unsigned */) {
                            goto label_341f58;
                        } else {
                            x5 = &sub_341d40;
                            x5 += 4;
                            x0 = x5;
                        }
                    }
                    stack_98 = x0;
                    x5 = stack_2d8;
                    x5 = *(void*)(x5 + 0x100);
                    if (x5 == 0) {
                        x5 = &sub_341bc0;
                        x5 += 4;
                        stack_a0 = x5;
                    } else {
                        x5 = &sub_341c80;
                        x5 += 4;
                        stack_a0 = x5;
                    }
                    x5 = 2;
                }
                x6 += 0x854;
                w6 = *(uint64_t*)0x6e5854;
                if (w6 != 0) {
                    x0 = stack_2d0;
                    if (x0 == 0) {
label_341fe4:
                        x6 = xzr;
                    } else {
                        x6 = *(void*)(x0 + 0x30);
                        if (x6 == 0) {
                            goto label_341fe4;
                        } else {
                            x6 = *(void*)(x6 + 0xb8);
                            if (x6 == 0) {
                                goto label_341fe4;
                            } else {
                                x6 += 0x160;
                            }
                        }
                    }
                    if (x5 > 0x40 /* unsigned */) {
                        sub_36bea0(0x40);
                        goto label_342090;
                    } else {
                        stack_298 = x5;
                        x0 += 0x60;
                        sub_307380(x0, x6, sp + 0x98, x5, 0x40);
                        x0 = stack_2d0;
                        if (x0 == 0) {
                            x3 = x0;
                            x6 = xzr;
                            x8 = xzr;
                        } else {
                            x6 = *(void*)(x0 + 0x30);
                            if (x6 == 0) {
                                x3 = x0;
                                x6 = xzr;
                                x8 = xzr;
                            } else {
                                x7 = *(void*)(x6 + 0xb8);
                                x8 = *(void*)(x6 + 0xd0);
                                __asm("csel x3, x7, x0, ne");
                            }
                        }
                        sub_3589a0(x3, x6, x8, sp + 0x98, stack_298, 0x40);
                    }
                }
                x0 = *(void*)(x28 + 0x30);
                x1 = *(void*)(x0 + 0xf0);
                x1 -= 1;
                *(void*)(x0 + 0xf0) = w1;
                return x0;
            } else {
                x7 = *(void*)(x4 + 0xb8);
                if (x7 == 0) {
                    goto label_341e80;
                } else {
                    x8 = *(void*)(x7 + 0x70);
                    if (x8 == 0) {
                        goto label_341e80;
                    } else {
                        x7 = *(void*)(x7 + 0x68);
                        if (x7 == 0) {
                            goto label_341e80;
                        } else {
                            x7 = x4 + 0x14c;
                            w7 = *(void*)(x7);
                            if (w7 != 0) {
                                x1 = xzr;
                                goto label_342098;
                            } else {
                                x1 = *(void*)(x4 + 0x150);
                                if (x1 == 0) {
                                    x1 = xzr;
                                    goto label_342098;
                                } else {
                                    x7 = *(void*)(x1);
                                    if (x7 == 0) {
                                        x1 = xzr;
                                        goto label_342098;
                                    } else {
                                        x2 = xzr;
                                        while (true) {
                                            if (x2 >= 0x20) {
                                                break;
                                            } else {
                                                x7 = *(void*)(x1 + (x2 << 3));
                                                if (x7 != 0) {
                                                    x2 += 1;
                                                    continue;
                                                } else {
                                                    break;
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        if (/* Above */ flags) {
                                            sub_36bea0(0x20);
                                            goto label_342120;
                                        } else {
                                            x7 = sp + 0x98;
                                            if (x1 != x7) {
                                                stack_2a0 = x2;
                                                __asm("lsl x2, x2, #0x3");
                                                sub_36c0b0(x7);
                                                x0 = stack_2b8;
                                                x2 = stack_2a0;
                                                x3 = stack_2d0;
                                                x4 = stack_2d8;
                                                x6 = sp + 0x38;
                                            }
                                            x7 = *(void*)(x4 + 0x150);
                                            *(void*)(x7) = xzr;
                                            x1 = x2;
                                            goto label_342098;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            x6 = *(void*)(x4 + 0x110);
            if (w6 != 0) {
                goto label_341dc8;
            } else {
                return x0;
            }
        }
    }
}

