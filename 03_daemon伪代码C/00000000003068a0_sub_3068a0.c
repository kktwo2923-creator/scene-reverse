// sub_3068a0 at 0x3068a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3068a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        if (((w2 >> 0) & 1) != 0) {
            sub_3651c0(xzr, xzr, 15, 1, 2);
            sub_365130("", 11);
label_306a7c:
            x3 = *(void*)(x0);
            if (x3 == 0) {
                w1 = stack_98;
                if (((w1 >> 0) & 1) != 0) {
                    stack_60 = x28;
                    x0 = sub_3377c0();
                    *(void*)(x0 + 0x30) = xzr;
                    x1 = stack_40;
                    if (x1 != 0) {
                        x5 = -1;
                        *(void*)(x0 + 0x30) = x5;
                    }
                    w5 = *(uint64_t*)0x6e5aa0;
                    if (w5 != 0) {
                        sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x0 + 0x18));
                        x6 = stack_90;
                        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x5;
                    } else {
                        x6 = stack_90;
                    }
                    *(void*)(x0 + 0x18) = x6;
                    *(void*)(x0 + 0x20) = x6;
                    w5 = *(uint64_t*)0x6e5aa0;
                    if (w5 != 0) {
                        sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x0 + 0x48));
                        *(void*)(x25) = x5;
                    }
                    *(void*)(x0 + 0x48) = xzr;
                    x5 = stack_60;
                    x27 = *(void*)(x5);
                    w6 = *(uint64_t*)0x6e5aa0;
                    if (w6 != 0) {
                        x0 = sub_36bbf0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 0x140), *(void*)(x0));
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x6;
                        *(void*)(x25 + 16)[0] = x5; *(void*)(x25 + 16)[1] = x7;
                    }
                    *(void*)(x5 + 0x140) = x0;
                    *(void*)(x0) = x5;
                    *(void*)(x0 + 0x3c) = wzr;
                    w6 = *(uint64_t*)0x6e5aa0;
                    if (w6 != 0) {
                        sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x0 + 0x58));
                        x7 = stack_88;
                        *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x6;
                    } else {
                        x7 = stack_88;
                    }
                    *(void*)(x0 + 0x58) = x7;
                    x6 = x7;
                    *(void*)(x0 + 0x60) = x7;
                    w7 = *(uint64_t*)0x6e5aa0;
                    if (w7 != 0) {
                        sub_36bbc0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x5 + 0x88));
                        *(void*)(x25) = x7;
                    }
                    *(void*)(x5 + 0x88) = xzr;
                    w7 = *(uint64_t*)0x6e5aa0;
                    if (w7 != 0) {
                        sub_36bbc0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x0 + 8));
                        *(void*)(x25) = x7;
                    }
                    *(void*)(x0 + 8) = xzr;
                    x7 = *(void*)(x6 + 0x48);
                    if (x7 == 0) {
                        w7 = *(uint64_t*)0x6e5aa0;
                        if (w7 != 0) {
                            x8 = *(void*)(x6 + 0x40)[0]; x9 = *(void*)(x6 + 0x40)[1];
                            x0 = sub_36bbf0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x0 + 16));
                            *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x0;
                            *(void*)(x25 + 16)[0] = x8; *(void*)(x25 + 16)[1] = x9;
                        }
                        *(void*)(x0 + 16) = xzr;
                        *(void*)(x6 + 0x40)[0] = x0; *(void*)(x6 + 0x40)[1] = x0;
                    } else {
                        w8 = *(uint64_t*)0x6e5aa0;
                        if (w8 != 0) {
                            x8 = *(void*)(x0 + 16);
                            x9 = *(void*)(x7 + 8);
                            x10 = *(void*)(x6 + 0x48);
                            x0 = sub_36bc00();
                            *(void*)(x25) = x7;
                            *(void*)(x25 + 8)[0] = x8; *(void*)(x25 + 8)[1] = x0;
                            *(void*)(x25 + 0x18)[0] = x9; *(void*)(x25 + 0x18)[1] = x10;
                        }
                        *(void*)(x0 + 16) = x7;
                        *(void*)(x7 + 8) = x0;
                        *(void*)(x6 + 0x48) = x0;
                    }
                    stack_50 = x0;
                    x7 = *(void*)(x6 + 0x20);
                    if (x7 != 0) {
                        sub_355790(x6);
                        x5 = stack_60;
                        x6 = stack_88;
                    }
                    x5 += 0xb9;
                    x7 = 1;
                    x5 = *(void*)(x6 + 0x60);
                    x5 = 0x2a;
                    x6 = 0x13;
                    __asm("csel x2, x5, x6, ne");
                    x0 += 0xff8;
                    sub_3651c0(x0, stack_58, x2, 7, 2, x5, x6, w7);
                    x5 = stack_60;
                    x6 = *(void*)(x5 + 0x140);
                    x0 = stack_50;
                    if (x0 != x6) {
                        sub_365130("", 0x1b);
                        while (true) {
label_306dfc:
                            x5 = *(void*)(x0 + 0x50);
                            if (x5 == 0) {
                                goto label_306eb8;
                            } else {
                                x6 = *(void*)(x5 + 8);
                                if (x6 == 0) {
                                    w6 = *(uint64_t*)0x6e5aa0;
                                    if (w6 != 0) {
                                        x6 = *(void*)(x0 + 0x50)[0]; x7 = *(void*)(x0 + 0x50)[1];
                                        sub_36bbd0();
                                        *(void*)(x25)[0] = x6; *(void*)(x25)[1] = x7;
                                    }
                                    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
                                } else {
                                    w7 = *(uint64_t*)0x6e5aa0;
                                    if (w7 != 0) {
                                        x8 = *(void*)(x0 + 0x50);
                                        x9 = *(void*)(x5 + 8);
                                        sub_36bbf0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x6 + 16));
                                        *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x6;
                                        *(void*)(x25 + 16)[0] = x8; *(void*)(x25 + 16)[1] = x9;
                                    }
                                    *(void*)(x6 + 16) = xzr;
                                    *(void*)(x0 + 0x50) = x6;
                                    *(void*)(x5 + 8) = xzr;
                                }
                                w6 = *(void*)(x5 + 0x3c);
                                if (((w6 >> 0) & 1) == 0) {
                                    break;
                                } else {
                                    x6 = *(void*)(x5);
                                    x27 = *(void*)(x6);
                                    x6 += 0x178;
                                    w7 = *(uint64_t*)0x6e55b0;
                                    if (((w7 >> 0) & 1) == 0) {
                                        x7 = 1;
                                        while (true) {
                                            __asm("ldaxr w27, [x6]");
                                            if (w27 != wzr) {
                                                break;
                                            } else {
                                                __asm("stlxr w27, w7, [x6]");
                                                if (x27 == 0) break;
                                                continue;
                                            }
                                            break;
                                        }
                                        __asm("cset x8, eq");
                                    } else {
                                        x7 = 1;
                                        w27 = wzr;
                                        __asm("casal w27, w7, [x6]");
                                        __asm("cset x8, eq");
                                    }
                                    if (((w8 >> 0) & 1) == 0) {
                                        continue;
                                    } else {
                                        goto label_306eb4;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
label_306ebc:
                        if (x5 == 0) {
                            goto label_306a7c;
                        } else {
                            x6 = &sub_306f10;
                            stack_68[0] = x6; stack_68[1] = x0;
                            sub_306f60(x0, x5, stack_90, sp + 0x68, 3);
                            x0 = 1;
                            x1 = x0;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        x2 = stack_88;
                        x3 = *(void*)(x2 + 0x20);
                        if (x3 != 0) {
                            sub_355910(x2);
                            x0 = stack_50;
                            x5 = stack_60;
                        }
                        w2 = *(uint64_t*)0x6e5aa0;
                        if (w2 != 0) {
                            sub_36bbc0(x0, x1, *(void*)(x5 + 0x140));
                            *(void*)(x25) = x2;
                        }
                        *(void*)(x5 + 0x140) = xzr;
                        *(void*)(x5 + 0xb8) = wzr;
                        x2 = *(void*)(x0 + 0x30);
                        if (x2 > 0) {
                            x3 = stack_40;
                            sub_364020(x2 - x3, 2);
                            x0 = stack_50;
                            x5 = stack_60;
                        }
                        w1 = *(void*)(x0 + 0x3d);
                        w2 = *(uint64_t*)0x6e5aa0;
                        if (w2 != 0) {
                            sub_36bbc0(x0, x1, *(void*)(x5 + 0x88));
                            *(void*)(x25) = x2;
                        }
                        stack_3f = w1;
                        *(void*)(x5 + 0x88) = xzr;
                        w2 = *(uint64_t*)0x6e5aa0;
                        if (w2 != 0) {
                            sub_36bbc0(x0, x1, *(void*)(x0 + 0x58));
                            *(void*)(x25) = x2;
                        }
                        *(void*)(x0 + 0x58) = xzr;
                        x1 = xzr;
                        sub_337a50(x0, x1);
                        x0 = 1;
                        w1 = stack_3f;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    sub_30bda0(stack_58);
                    x0 = xzr;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                x3 = *(void*)(x0 + 0x38);
                x4 = *(void*)(x0 + 16);
                w5 = *(void*)(x0 + 0x18);
                x1 = x5 * x3;
                x2 = stack_90;
                if (x2 != 0) {
                    stack_48 = x1;
                    x3 = x1;
                    sub_363680(*(void*)(x0 + 0x28), x2, x3);
                    x0 = stack_88;
                    x1 = stack_48;
                }
                sub_30ea00(*(void*)(x0 + 0x28));
                x2 = stack_88;
                x3 = *(void*)(x2 + 0x38);
                x3 += 1;
                *(void*)(x2 + 0x38) = x3;
                x4 = *(void*)(x2 + 8);
                if (x4 == x3) {
                    *(void*)(x2 + 0x38) = xzr;
                }
                x1 = *(void*)(x2);
                x1 -= 1;
                sub_30bda0(stack_58, x1);
                x0 = 1;
                x1 = x0;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x0 = xzr;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        stack_88 = x0;
        stack_90 = x1;
        stack_98 = w2;
        x3 = *(void*)(x0 + 0x60);
        if (x3 != 0) {
            x4 = *(void*)(x28 + 0x188);
            if (x4 != x3) {
                sub_334430(" scavenger from another goroutineracy sudog adjustment due to parking on channelattempted to trace a bad status for a go...", 0x2f);
                x0 = stack_88;
                x1 = stack_90;
                w2 = stack_98;
            }
        }
        x3 = *(void*)(x0 + 0x20);
        if (x3 != 0) {
            sub_355630(x3, x0);
            x0 = stack_88;
            x1 = stack_90;
            w2 = stack_98;
        }
        if (((w2 >> 0) & 1) == 0) {
            x0 = sub_3067c0();
            x1 = stack_90;
            w2 = stack_98;
            x3 = x0;
            x0 = stack_88;
        } else {
            x3 = xzr;
        }
        if (((w3 >> 0) & 1) == 0) {
label_3069a4:
            x3 = *(uint64_t*)0x6e57c8;
            if (x3 != 0) {
                sub_36c7b0();
                x0 = stack_8;
                x3 = x0;
                x0 = stack_88;
            } else {
                x3 = xzr;
            }
            x0 += 0x68;
            sub_30b8d0(x0, x1, x2, x3);
            x0 = stack_88;
            w1 = *(void*)(x0 + 0x1c);
            if (w1 != 0) {
                x3 = *(void*)(x0);
                if (x3 != 0) {
                    goto label_306a7c;
                } else {
                    sub_30bda0(stack_58);
                    x0 = stack_90;
                    if (x0 != 0) {
                        x2 = stack_88;
                        x2 = *(void*)(x2 + 0x28);
                        sub_30ea00(x2, x0);
                    }
                    x0 = 1;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                goto label_306dfc;
            }
        } else {
            x3 = x0 + 0x1c;
            w3 = *(void*)(x3);
            if (w3 == 0) {
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = sub_3067c0();
                if (((w0 >> 0) & 1) == 0) {
                    x0 = stack_88;
                    x1 = stack_90;
                    w2 = stack_98;
                    goto label_3069a4;
                } else {
                    x0 = stack_90;
                    if (x0 != 0) {
                        x2 = stack_88;
                        x2 = *(void*)(x2 + 0x28);
                        sub_30ea00(x2, x0);
                    }
                    x0 = 1;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_306eb4:
    goto label_306ebc;
label_306eb8:
    x5 = xzr;
    goto label_306ebc;
}

