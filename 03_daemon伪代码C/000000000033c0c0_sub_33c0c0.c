// sub_33c0c0 at 0x33c0c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c0c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    while (true) {
        x27 = *(void*)(x0);
        x3 = x0 + 0x190;
        w3 = *(void*)(x3);
        x4 = x0 + 0x194;
        w5 = *(void*)(x4);
        x6 = x0 + 0x998;
        x6 = *(void*)(x6);
        w4 = *(void*)(x4);
        if (w4 == w5) break;
    }
    if (w5 != w3) {
        sub_33be00(x0, xzr, xzr);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x6 != 0) {
            sub_33be00(x0, xzr, xzr);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(uint64_t*)0x6be600;
            if (x3 != 0) {
                sub_33be00(x0, xzr, xzr);
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w3 = *(uint64_t*)0x6be530;
                if (((w3 >> 0) & 1) == 0) {
                    x3 += 0x548;
                    w3 = *(uint64_t*)0x6be548;
                    __asm("ubfx x3, x3, #0x0, #0x8");
                    __asm("cset x3, ne");
                } else {
                    x3 = 1;
                }
                if (((w3 >> 0) & 1) == 0) {
label_33c1b8:
                    stack_38 = x0;
                    w3 = *(uint64_t*)0x6e6604;
                    if (w3 == 0) {
label_33c1d4:
                        x3 += 0x5f4;
                        w4 = *(uint64_t*)0x6be5f4;
                        x5 += 0x5f0;
                        w5 = *(uint64_t*)0x6be5f0;
                        wzr = w4 + w5;
                        if (wzr != 0) {
label_33c260:
                            x0 += 0x5a0;
                            sub_30b8d0();
                            x1 += 0x688;
                            w1 = *(uint64_t*)0x6be688;
                            __asm("ubfx x1, x1, #0x0, #0x8");
                            if (w1 != 0) {
                                x0 = 3;
                                x1 = stack_38;
                                sub_36c7b0(w0);
                                x0 = stack_8;
                                x1 = stack_38;
                                *(void*)(x1 + 0x35d8) = x0;
                                x0 = *(uint64_t*)0x6be68c;
                                x1 = x0 - 1;
                                *(uint64_t*)0x6be68c = w1;
                                if (w0 == 1) {
                                    x0 += 0x690;
                                    sub_30b390();
                                }
                                x0 += 0x5a0;
                                sub_30bda0();
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                x0 = stack_38;
                                x2 = 0x3560;
                                x2 = x0 + x2;
                                w3 = *(void*)(x0 + 0x3560);
                                if (w3 != 0) {
                                    w3 = *(uint64_t*)0x6e65b0;
                                    if (((w3 >> 0) & 1) == 0) {
                                        x3 = 1;
                                        while (true) {
                                            __asm("ldaxr w27, [x2]");
                                            if (w27 != w3) {
                                                break;
                                            } else {
                                                __asm("stlxr w27, wzr, [x2]");
                                                if (x27 == 0) break;
                                                continue;
                                            }
                                            break;
                                        }
                                        __asm("cset x4, eq");
                                    } else {
                                        x3 = 1;
                                        __asm("sxtw x27, w3");
                                        __asm("casal w27, wzr, [x2]");
                                        __asm("cset x4, eq");
                                    }
                                    if (((w4 >> 0) & 1) != 0) {
                                        x26 = *(uint64_t*)0x6be6a8;
                                        (*x1)(x0, *(void*)(x26));
                                        x1 = *(uint64_t*)0x6be6b0;
                                        x2 = x1 - 1;
                                        *(uint64_t*)0x6be6b0 = w2;
                                        if (w1 == 1) {
                                            x0 += 0x6b8;
                                            sub_30b390();
                                        }
                                        x0 = stack_38;
                                    }
                                }
                                x2 = *(uint64_t*)0x6be600;
                                if (x2 != 0) {
                                    x0 += 0x5a0;
                                    sub_30bda0();
                                    sub_33be00(stack_38, xzr, xzr);
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    x2 += 0x5f0;
                                    w2 = *(uint64_t*)0x6be5f0;
                                    x3 = *(uint64_t*)0x6e6630;
                                    x3 -= 1;
                                    if (w2 != w3) {
label_33c388:
                                        x2 = 0x35a0;
                                        x2 += x0;
                                        x3 = 0x3598;
                                        x3 += x0;
                                        x2 = *(void*)(x2);
                                        x3 = *(void*)(x3);
                                        if (x3 != 0) {
                                            if (x2 == 0) {
label_33c3b8:
                                                x2 = x3;
                                            } else {
                                                if (x3 <= x2) {
                                                    goto label_33c3b8;
                                                }
                                            }
                                        }
                                        sub_345010(x0, xzr, x2);
                                        x0 += 0x5a0;
                                        sub_30bda0();
                                        x0 = stack_20;
                                        if (x0 != 0) {
                                            sub_33e710();
                                        }
                                        x29 = stack_8;
                                        x30 = stack_0;
                                        return x0;
                                    } else {
                                        x2 += 0x588;
                                        x2 = *(uint64_t*)0x6be588;
                                        if (x2 == 0) {
                                            goto label_33c388;
                                        } else {
                                            x0 += 0x5a0;
                                            sub_30bda0();
                                            sub_33be00(stack_38, xzr, xzr);
                                            x29 = stack_8;
                                            x30 = stack_0;
                                            return x0;
                                        }
                                    }
                                }
                            }
                        } else {
                            w4 = *(uint64_t*)0x6e65b0;
                            if (((w4 >> 0) & 1) == 0) {
                                x4 = 1;
                                while (true) {
                                    __asm("ldaxr w27, [x3]");
                                    if (w27 != wzr) {
                                        break;
                                    } else {
                                        __asm("stlxr w27, w4, [x3]");
                                        if (x27 == 0) break;
                                        continue;
                                    }
                                    break;
                                }
                                __asm("cset x5, eq");
                            } else {
                                x4 = 1;
                                w27 = wzr;
                                __asm("casal w27, w4, [x3]");
                                __asm("cset x5, eq");
                            }
                            if (((w5 >> 0) & 1) == 0) {
                                goto label_33c260;
                            } else {
                                x3 += 0x5f8;
                                *(uint64_t*)0x6be5f8 = wzr;
                                sub_33be00(x0, 1, xzr);
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    } else {
                        x0 = sub_318ec0();
                        if (((w0 >> 0) & 1) != 0) {
                            sub_33be00(stack_38, xzr, xzr);
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x0 = stack_38;
                            goto label_33c1d4;
                        }
                    }
                } else {
                    x3 += 0xc08;
                    x3 = *(uint64_t*)0x6bdc08;
                    x4 += 0xc00;
                    x4 = *(uint64_t*)0x6bdc00;
                    if (x4 == x3) {
label_33c180:
                        x3 += 0x3a8;
                        x3 = *(uint64_t*)0x6be3a8;
                    } else {
                        x3 += 0xbf8;
                        w3 = *(uint64_t*)0x6bdbf8;
                        __asm("ubfx x3, x3, #0x0, #0x8");
                        if (w3 == 0) {
                            x3 = xzr;
                        } else {
                            goto label_33c180;
                        }
                    }
                    if (x3 == 0) {
                        goto label_33c1b8;
                    } else {
                        sub_33be00(x0, xzr, xzr);
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        }
    }
}

