// sub_30b8d0 at 0x30b8d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b8d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30bd4c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30b970:
    if (((w3 >> 1) & 1) != 0) {
        w1 = *(uint64_t*)0x6e55b0;
        if (((w1 >> 0) & 1) == 0) {
            x1 = 2;
            while (true) {
                __asm("ldaxrb w3, [x0]");
                x2 = x3 | x1;
                __asm("stlxrb w27, w2, [x0]");
                if (x27 == 0) break;
            }
        } else {
            x1 = 2;
            __asm("ldsetalb w1, w2, [x0]");
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    if (((w3 >> 31) & 1) != 0) {
label_30bd38:
        sub_365130("", 0x19);
        goto label_30bd4c;
    }
    stack_48 = x28;
    x3 += 1;
    *(void*)(x2 + 0x108) = w3;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxrb w3, [x0]");
            __asm("stlxrb w27, w2, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        __asm("swpalb w2, w3, [x0]");
    }
    if (((w3 >> 0) & 1) == 0) {
        goto label_30b970;
    } else {
        stack_68 = x0;
        x2 = stack_48;
        x27 = *(void*)(x2);
        x3 = *(uint64_t*)0x6e5634;
        x4 = *(void*)(x0);
        x3 = 4;
        __asm("csel x3, x3, xzr, gt");
        stack_30 = x3;
        x1 = xzr;
        x5 = xzr;
        x6 = xzr;
        x7 = xzr;
        x8 = xzr;
        while (true) {
            stack_28 = x1;
            if (((w4 >> 0) & 1) != 0) {
                if (((w6 >> 0) & 1) == 0) {
                    if (((w4 >> 8) & 1) == 0) {
                        x9 = x4 | 0x100;
                        w10 = *(uint64_t*)0x6e55b0;
                        if (((w10 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr x27, [x0]");
                                if (x27 != x4) {
                                    break;
                                } else {
                                    __asm("stlxr w27, x9, [x0]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x10, eq");
                        } else {
                            x27 = x4;
                            __asm("casal x27, x9, [x0]");
                            __asm("cset x10, eq");
                        }
                        if (((w10 >> 0) & 1) != 0) {
                            x4 = x9;
                            x6 = 1;
                        }
                    }
                }
                stack_1d = w6;
                stack_38 = x5;
                stack_1f = w7;
                if (((w6 >> 0) & 1) != 0) {
label_30babc:
                    stack_1e = w8;
                    if (x5 < x3) {
                        x0 = 0x1e;
                        sub_36b8d0(w0);
                        x0 = stack_68;
                        x4 = *(void*)(x0);
                        x2 = stack_48;
                        x3 = stack_30;
                        x5 = stack_38;
                        x1 = stack_28;
                        w8 = stack_1e;
                        w7 = stack_1f;
                        w6 = stack_1d;
label_30b9ac:
                        x5 += 1;
                        continue;
                    } else {
                        x9 = x3 + 1;
                        if (x5 >= x9) {
label_30bb38:
                            if (((w4 >> 0) & 1) == 0) {
                                goto label_30bd28;
                            } else {
                                if (((w8 >> 0) & 1) == 0) {
                                    sub_36c7b0(x0, x1, x2, x3, x4);
                                    x0 = stack_48;
                                    x1 = *(void*)(x0 + 0x30);
                                    x2 = stack_8;
                                    x0 = *(void*)(x0 + 0x30);
                                    x27 = *(void*)(x0);
                                    x0 += 0x2a8;
                                    sub_32ead0(x0, x1, x2);
                                    x2 = stack_48;
                                    x3 = stack_30;
                                    x4 = stack_20;
                                    x5 = stack_38;
                                    w6 = stack_1d;
                                    w7 = stack_1f;
                                    x1 = x0;
                                    x0 = stack_68;
                                }
                                x8 = x4 & -0x400;
                                if (x8 != 0) {
                                    x9 += 0xc60;
                                    x10 = x9 & -0x400;
                                    if (x10 != x8) {
                                        x8 += 8;
                                        x9 = x8;
                                    }
                                } else {
                                    x9 = xzr;
                                }
                                x8 = *(void*)(x2 + 0x30);
                                *(void*)(x8 + 0x290) = x9;
                                x8 = *(void*)(x2 + 0x30);
                                x8 &= -0x400;
                                x9 = x4 & 0x3ff;
                                x8 = x9 | x8;
                                x8 |= 2;
                                x9 = x8 & -0x101;
                                __asm("csel x8, x9, x8, ne");
                                w9 = *(uint64_t*)0x6e55b0;
                                if (((w9 >> 0) & 1) == 0) {
                                    while (true) {
                                        __asm("ldaxr x27, [x0]");
                                        if (x27 != x4) {
                                            break;
                                        } else {
                                            __asm("stlxr w27, x8, [x0]");
                                            if (x27 == 0) break;
                                            continue;
                                        }
                                        break;
                                    }
                                    __asm("cset x9, eq");
                                } else {
                                    x27 = x4;
                                    __asm("casal x27, x8, [x0]");
                                    __asm("cset x9, eq");
                                }
                                if (((w9 >> 0) & 1) != 0) {
                                    sub_30b770(-1, x1);
                                    x1 = stack_48;
                                    x2 = *(void*)(x1 + 0x30);
                                    x2 = *(void*)(x2 + 0x290);
                                    __asm("cset x7, eq");
                                    x0 = stack_68;
                                    x1 = stack_40;
                                    x2 = stack_48;
                                    x3 = stack_30;
                                    x5 = xzr;
                                    x6 = xzr;
                                }
                                x9 = *(void*)(x2 + 0x30);
                                *(void*)(x9 + 0x290) = xzr;
                                x4 = *(void*)(x0);
                                x8 = 1;
                                goto label_30b9ac;
                            }
                        } else {
                            sub_36ccf0();
                            x0 = stack_68;
                            x4 = *(void*)(x0);
                            x2 = stack_48;
                            x3 = stack_30;
                            x5 = stack_38;
                            x1 = stack_28;
                            w8 = stack_1e;
                            w7 = stack_1f;
                            w6 = stack_1d;
                            goto label_30b9ac;
                        }
                    }
                } else {
                    if (((w7 >> 0) & 1) != 0) {
                        goto label_30babc;
                    } else {
                        x9 += 0x5a0;
                        if (x0 != x9) {
                            goto label_30bb38;
                        } else {
                            goto label_30babc;
                        }
                    }
                }
            } else {
                if (((w6 >> 0) & 1) == 0) {
                    w4 = *(uint64_t*)0x6e55b0;
                    if (((w4 >> 0) & 1) == 0) {
                        x4 = 3;
                        while (true) {
                            __asm("ldaxrb w9, [x0]");
                            __asm("stlxrb w27, w4, [x0]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x4 = 3;
                        __asm("swpalb w4, w9, [x0]");
                    }
                    if (((w9 >> 0) & 1) == 0) {
                        goto label_30bcc8;
                    } else {
label_30ba40:
                        x4 = *(void*)(x0);
                        goto label_30b9ac;
                    }
                } else {
                    x9 = x4 & -0x101;
                    x9 |= 3;
                    x10 = x9 & -0x400;
                    x11 = x9 & -3;
                    __asm("csel x9, x11, x9, eq");
                    w10 = *(uint64_t*)0x6e55b0;
                    if (((w10 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x27, [x0]");
                            if (x27 != x4) {
                                break;
                            } else {
                                __asm("stlxr w27, x9, [x0]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x10, eq");
                    } else {
                        x27 = x4;
                        __asm("casal x27, x9, [x0]");
                        __asm("cset x10, eq");
                    }
                    if (((w10 >> 0) & 1) == 0) {
                        goto label_30ba40;
                    } else {
                        break;
                    }
                }
            }
        }
        x0 = *(void*)(x2 + 0x30);
        x27 = *(void*)(x0);
        if (x1 != 0) {
            sub_36c7b0(x0);
            x0 = stack_8;
            x1 = stack_28;
            x0 -= x1;
            __asm("lsl x0, x0, #0x3");
            x1 = stack_50;
            x1 += 0x2a8;
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x2, [x1]");
                    x2 += x0;
                    __asm("stlxr w27, x2, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x0, x2, [x1]");
                x2 += x0;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_30bcc8:
    x0 = *(void*)(x2 + 0x30);
    x27 = *(void*)(x0);
    if (x1 != 0) {
        sub_36c7b0(x0);
        x0 = stack_8;
        x1 = stack_28;
        x0 -= x1;
        __asm("lsl x0, x0, #0x3");
        x1 = stack_50;
        x1 += 0x2a8;
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x2, [x1]");
                x2 += x0;
                __asm("stlxr w27, x2, [x1]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal x0, x2, [x1]");
            x2 += x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30bd28:
    sub_365130("ustment due to parking on channelattempted to trace a bad status for a goroutineattempting", 0x2f);
    goto label_30bd38;
}

