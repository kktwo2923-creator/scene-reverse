// sub_33c9f0 at 0x33c9f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c9f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x150;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0x1d0;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x0 = *(void*)(x28 + 0x30);
    stack_180 = x0;
    while (true) {
label_33ca18:
        sub_338b30();
        x1 = stack_180;
        x2 = *(void*)(x1 + 0xd0);
        x3 += 0x688;
        w3 = *(uint64_t*)0x6bd688;
        __asm("ubfx x3, x3, #0x0, #0x8");
        if (w3 != 0) {
            sub_33c680();
            x0 = stack_180;
            continue;
        }
    }
    x1 = xzr;
    x2 = xzr;
    return x0;
    stack_1c0 = x2;
    x27 = *(void*)(x2);
    w3 = *(void*)(x2 + 0x3560);
    if (w3 != 0) {
        sub_33a9d0();
        x2 = stack_1c0;
    }
    x3 = 0x3568;
    sub_354a30(x2 + x3, xzr, xzr);
    w3 = *(uint64_t*)0x6bd530;
    if (((w3 >> 0) & 1) == 0) {
        x3 += 0x548;
        w3 = *(uint64_t*)0x6bd548;
        __asm("ubfx x3, x3, #0x0, #0x8");
        __asm("cset x3, ne");
    } else {
        x3 = 1;
    }
    stack_d8 = x1;
    if (((w3 >> 0) & 1) == 0) {
label_33cab0:
        w3 = *(uint64_t*)0x6e5604;
        if (w3 == 0) {
label_33cadc:
            stack_128 = x0;
            x3 = stack_1c0;
            w4 = *(void*)(x3 + 16);
            x5 = -0x3ef368eb;
            w4 *= w5;
            x5 = 0x4325c53;
            if (w4 > w5 /* unsigned */) {
label_33cba0:
                x4 += 0x5fc;
                w5 = *(uint64_t*)0x6e55fc;
                x5 &= 12;
                if (w5 == 12) {
                    w5 = *(uint64_t*)0x6e55b0;
                    if (((w5 >> 0) & 1) == 0) {
                        x5 = 13;
                        x6 = 1;
                        while (true) {
                            __asm("ldaxr w27, [x4]");
                            if (w27 != w5) {
                                break;
                            } else {
                                __asm("stlxr w27, w6, [x4]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x7, eq");
                    } else {
                        x5 = 13;
                        x6 = 1;
                        __asm("sxtw x27, w5");
                        __asm("casal w27, w6, [x4]");
                        __asm("cset x7, eq");
                    }
                    if (((w7 >> 0) & 1) == 0) {
                        x4 = xzr;
                    } else {
                        x4 = *(uint64_t*)0x6b8b00;
                    }
                    if (x4 != 0) {
                        sub_338b90(x4, xzr, 1);
                        x0 = stack_128;
                        x1 = stack_d8;
                        x3 = stack_1c0;
                    }
                }
                x4 += 0x2a8;
                x4 = *(uint64_t*)0x6bb2a8;
                if (x4 != 0) {
                    x4 += 0x438;
                    w4 = *(uint64_t*)0x6bb438;
                    if (w4 == 0) {
                        x4 += 0x440;
                        w4 = *(uint64_t*)0x6bb440;
                        x5 = *(uint64_t*)0x6e5630;
                        __asm("sbfx x6, x5, #0x1f, #0x1");
                        x5 += ((uint64_t)x6 >> 30);
                        __asm("sbfx x5, x5, #0x2, #0x1e");
                        x6 = 1;
                        __asm("csel x5, x6, x5, le");
                        __asm("cset x4, lo");
                    } else {
                        x4 = 1;
                    }
                    if (((w4 >> 0) & 1) != 0) {
                        x0 += 0x2a0;
                        sub_3126b0();
                        x0 = stack_128;
                        x1 = stack_d8;
                        x3 = stack_1c0;
                    }
                }
                x4 = *(uint64_t*)0x6a5878;
                x4 = *(void*)(x4);
                if (x4 != 0) {
                    stack_8[0] = x4; stack_8[1] = xzr;
                    sub_36b920();
                    x0 = stack_128;
                    x1 = stack_d8;
                    x3 = stack_1c0;
                }
                x4 = *(void*)(x3 + 0x998);
                if (x4 == 0) {
                    x6 = xzr;
                } else {
                    x5 = x3 + 0x998;
                    w6 = *(uint64_t*)0x6e55b0;
                    if (((w6 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x27, [x5]");
                            if (x27 != x4) {
                                break;
                            } else {
                                __asm("stlxr w27, xzr, [x5]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x6, eq");
                    } else {
                        x27 = x4;
                        __asm("casal x27, xzr, [x5]");
                        __asm("cset x6, eq");
                    }
                }
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
label_33dcd0:
                        x4 = x3 + 0x190;
                        w5 = *(void*)(x4);
                        w6 = *(void*)(x3 + 0x194);
                        if (w5 == w6) {
                            goto label_33dd3c;
                        } else {
                            x6 = x3 + 0x198;
                            x7 = x5 & 0xff;
                            x6 = *(void*)(x6 + (x7 << 3));
                            x7 = x5 + 1;
                            w8 = *(uint64_t*)0x6e55b0;
                            if (((w8 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxr w27, [x4]");
                                    if (w27 != w5) {
                                        break;
                                    } else {
                                        __asm("stlxr w27, w7, [x4]");
                                        if (x27 == 0) break;
                                        continue;
                                    }
                                    break;
                                }
                                __asm("cset x8, eq");
                            } else {
                                __asm("sxtw x27, w5");
                                __asm("casal w27, w7, [x4]");
                                __asm("cset x8, eq");
                            }
                            if (((w8 >> 0) & 1) == 0) {
                                continue;
                            } else {
                                goto label_33dd30;
                            }
                            break;
                        }
                        break;
                    }
                } else {
                    x2 = 1;
                }
label_33cd3c:
                if (x4 != 0) {
                    x0 = x4;
                    x1 = x2;
                    x2 = xzr;
                    return x0;
                } else {
                    x2 = *(uint64_t*)0x6bd600;
                    if (x2 == 0) {
label_33cd9c:
                        x2 += 0x610;
                        w2 = *(uint64_t*)0x6e5610;
                        if (w2 == 0) {
                            x2 = xzr;
                        } else {
                            x2 += 0x668;
                            w2 = *(uint64_t*)0x6e5668;
                            __asm("cset x2, ne");
                        }
                        if (((w2 >> 0) & 1) == 0) {
                            x2 = 1;
                            x4 = xzr;
                        } else {
                            x2 += 0x588;
                            x2 = *(uint64_t*)0x6bd588;
                            if (x2 == 0) {
                                x2 = 1;
                                x4 = xzr;
                            } else {
                                w2 = *(uint64_t*)0x6e55b0;
                                if (((w2 >> 0) & 1) == 0) {
                                    x2 = 1;
                                    x4 += 0x598;
                                    while (true) {
                                        __asm("ldaxr w5, [x4]");
                                        __asm("stlxr w27, w2, [x4]");
                                        if (x27 == 0) break;
                                    }
                                } else {
                                    x2 = 1;
                                    x4 += 0x598;
                                    __asm("swpal w2, w5, [x4]");
                                }
                                __asm("cset x4, eq");
                            }
                        }
                        if (((w4 >> 0) & 1) == 0) {
label_33ce74:
                            x4 = stack_180;
                            w5 = *(void*)(x4 + 0x114);
                            if (((w5 >> 0) & 1) == 0) {
                                x5 += 0x5f4;
                                w5 = *(uint64_t*)0x6bd5f4;
                                x5 += x5;
                                x6 += 0x5f0;
                                w6 = *(uint64_t*)0x6bd5f0;
                                x7 = *(uint64_t*)0x6e5630;
                                x6 = x7 - x6;
                                __asm("cset x5, lt");
                            } else {
                                x5 = 1;
                            }
                            if (((w5 >> 0) & 1) == 0) {
label_33cf60:
                                stack_d8 = x1;
                                stack_128 = x0;
                                w2 = *(uint64_t*)0x6e5604;
                                if (w2 != 0) {
                                    x0 = sub_318ec0(x3);
                                    if (((w0 >> 0) & 1) != 0) {
                                        x0 += 0x960;
                                        x0 = sub_321310();
                                        x1 = stack_d8;
                                        x3 = stack_1c0;
                                        x4 = stack_180;
                                        x2 = x0;
                                        x0 = stack_128;
                                    } else {
                                        x0 = stack_128;
                                        x1 = stack_d8;
                                        x3 = stack_1c0;
                                        x4 = stack_180;
                                        x2 = xzr;
                                    }
                                } else {
                                    x2 = xzr;
                                }
                                if (((w2 >> 0) & 1) == 0) {
label_33cfe4:
                                    x0 = sub_338ac0(x4);
                                    stack_1b8 = x0;
                                    stack_118 = x1;
                                    stack_120 = x2;
                                    x27 += 0x6f0;
                                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                    stack_108 = x2;
                                    stack_188 = x1;
                                    x27 += 0x710;
                                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                    stack_160 = x1;
                                    x1 = *(uint64_t*)0x6ba700;
                                    stack_110 = x1;
                                    x1 = *(uint64_t*)0x6ba720;
                                    x0 += 0x5a0;
                                    sub_30b8d0(x0, x1, x2);
                                    x1 += 0x688;
                                    w1 = *(uint64_t*)0x6be688;
                                    __asm("ubfx x1, x1, #0x0, #0x8");
                                    if (w1 != 0) {
label_33d06c:
                                        x0 += 0x5a0;
                                        sub_30bda0();
                                        x0 = stack_180;
                                        goto label_33ca18;
                                    } else {
                                        x1 = stack_1c0;
                                        w2 = *(void*)(x1 + 0x3560);
                                        if (w2 == 0) {
                                            x2 = *(uint64_t*)0x6be600;
                                            if (x2 != 0) {
                                                x0 = sub_344ea0(0x80);
                                                stack_1a0 = x0;
                                                stack_a8[0] = x1; stack_a8[1] = x2;
                                                x0 += 0x5a0;
                                                sub_30bda0(x0, x1, x2, w3);
                                                x0 = stack_1a0;
                                                if (x0 == 0) {
label_33dc60:
                                                    sub_365130("", 0x28);
label_33dc70:
                                                    sub_365130("h no bubbletraceback did not unwind completelyrun", 0x23);
label_33dc80:
                                                    sub_365130("", 0x1c);
label_33dc90:
                                                    sub_365130("", 0x25);
label_33dca0:
                                                    sub_365130("", 0x28);
label_33dcb0:
                                                    sub_365130("", 0x21);
label_33dcc0:
                                                    sub_365130("", 0x15);
                                                    goto label_33dcd0;
                                                } else {
                                                    sub_345770(stack_1c0, sp + 0xa8);
                                                    x2 = stack_a8;
                                                    if (x2 != 0) {
label_33dc50:
                                                        sub_365130("", 0x25);
                                                        goto label_33dc60;
                                                    } else {
                                                        x0 = stack_1a0;
                                                        x1 = xzr;
                                                        x2 = xzr;
                                                        return x0;
                                                    }
                                                }
                                            } else {
                                                x2 = stack_180;
                                                w3 = *(void*)(x2 + 0x114);
                                                if (((w3 >> 0) & 1) == 0) {
                                                    x3 += 0x5f8;
                                                    w3 = *(uint64_t*)0x6be5f8;
                                                    __asm("cset x3, eq");
                                                } else {
                                                    x3 = xzr;
                                                }
                                                if (((w3 >> 0) & 1) == 0) {
                                                    x0 = sub_3435a0();
                                                    x1 = stack_1c0;
                                                    if (x0 != x1) {
                                                        goto label_33dcc0;
                                                    } else {
                                                        x0 = sub_345010(x1, stack_128);
                                                        stack_128 = x0;
                                                        x0 += 0x5a0;
                                                        sub_30bda0();
                                                        x2 = stack_180;
                                                        w3 = *(void*)(x2 + 0x114);
                                                        stack_4f = w3;
                                                        if (((w3 >> 0) & 1) == 0) {
                                                            x0 = stack_d8;
label_33d2cc:
                                                            x4 += 0x610;
                                                            w5 = *(uint64_t*)0x6e6610;
                                                            if (w5 == 0) {
                                                                x5 = xzr;
                                                            } else {
                                                                x5 += 0x668;
                                                                w5 = *(uint64_t*)0x6e6668;
                                                                if (w5 != 0) {
label_33d2f8:
                                                                    w5 = *(uint64_t*)0x6e65b0;
                                                                    if (((w5 >> 0) & 1) == 0) {
                                                                        x5 += 0x588;
                                                                        while (true) {
                                                                            __asm("ldaxr x6, [x5]");
                                                                            __asm("stlxr w27, xzr, [x5]");
                                                                            if (x27 == 0) break;
                                                                        }
                                                                    } else {
                                                                        x5 += 0x588;
                                                                        __asm("swpal xzr, x6, [x5]");
                                                                    }
                                                                    __asm("cset x5, ne");
                                                                } else {
                                                                    if (x0 == 0) {
                                                                        x5 = xzr;
                                                                    } else {
                                                                        goto label_33d2f8;
                                                                    }
                                                                }
                                                            }
                                                            if (((w5 >> 0) & 1) == 0) {
                                                                if (x0 != 0) {
                                                                    w1 = *(void*)(x4);
                                                                    if (w1 != 0) {
                                                                        x1 += 0x590;
                                                                        x1 = *(uint64_t*)0x6bd590;
                                                                        if (x1 == 0) {
label_33d974:
                                                                            sub_331d40();
                                                                            x2 = stack_180;
                                                                        } else {
                                                                            if (x1 > x0) {
                                                                                goto label_33d974;
                                                                            }
                                                                        }
                                                                    }
                                                                }
label_33d97c:
                                                                sub_33bcf0();
                                                                x0 = stack_180;
                                                                goto label_33ca18;
                                                            } else {
                                                                x4 += 0x590;
                                                                *(uint64_t*)0x6be590 = x0;
                                                                x4 = *(void*)(x2 + 0xd0);
                                                                if (x4 != 0) {
                                                                    goto label_33dc80;
                                                                } else {
                                                                    w4 = *(void*)(x2 + 0x114);
                                                                    if (((w4 >> 0) & 1) != 0) {
                                                                        goto label_33dc70;
                                                                    } else {
                                                                        if (x0 == 0) {
                                                                            x1 = -1;
                                                                        } else {
                                                                            x1 = stack_128;
                                                                            if (x1 == 0) {
                                                                                sub_36c7b0(x0);
                                                                                x0 = stack_8;
                                                                                x2 = stack_180;
                                                                                w3 = stack_4f;
                                                                                x1 = x0;
                                                                                x0 = stack_d8;
                                                                            }
                                                                            x1 = x0 - x1;
                                                                            __asm("csel x1, x1, xzr, ge");
                                                                        }
                                                                        x2 = *(uint64_t*)0x6e68a8;
                                                                        __asm("csel x0, x1, xzr, eq");
                                                                        x0 = sub_331e30();
                                                                        sub_36c7b0(x0, w1, w2);
                                                                        x1 = stack_8;
                                                                        stack_128 = x1;
                                                                        x2 += 0x590;
                                                                        *(uint64_t*)0x6be590 = xzr;
                                                                        x2 += 0x588;
                                                                        *(uint64_t*)0x6be588 = x1;
                                                                        x2 = *(uint64_t*)0x6e68a8;
                                                                        if (x2 == 0) {
label_33d414:
                                                                            x0 += 0x5a0;
                                                                            sub_30b8d0();
                                                                            x0 = sub_345240(stack_128);
                                                                            stack_168 = x0;
                                                                            x0 += 0x5a0;
                                                                            sub_30bda0();
                                                                            x0 = stack_168;
                                                                            if (x0 == 0) {
                                                                                sub_33e830(sp + 0xe8);
                                                                                x0 = stack_50;
                                                                                if (w0 != 0) {
                                                                                    w1 = *(uint64_t*)0x6e55b0;
                                                                                    if (((w1 >> 0) & 1) == 0) {
                                                                                        x1 += 0x668;
                                                                                        while (true) {
                                                                                            __asm("ldaxr w2, [x1]");
                                                                                            x2 += x0;
                                                                                            __asm("stlxr w27, w2, [x1]");
                                                                                            if (x27 == 0) break;
                                                                                        }
                                                                                    } else {
                                                                                        x1 += 0x668;
                                                                                        __asm("ldaddal w0, w2, [x1]");
                                                                                        x2 += x0;
                                                                                    }
                                                                                }
                                                                                goto label_33d97c;
                                                                            } else {
                                                                                sub_343390();
                                                                                x1 = stack_e8;
                                                                                if (x1 != 0) {
                                                                                    stack_1c0 = x1;
                                                                                    if (x1 != 0) {
                                                                                        x2 = *(void*)(x1 + 0xa0);
                                                                                        stack_e8 = x2;
                                                                                        x2 = stack_f0;
                                                                                        x2 -= 1;
                                                                                        stack_f0 = w2;
                                                                                    }
                                                                                    sub_33e830(sp + 0xe8);
                                                                                    x0 = stack_50;
                                                                                    if (w0 != 0) {
                                                                                        w3 = *(uint64_t*)0x6e55b0;
                                                                                        if (((w3 >> 0) & 1) == 0) {
                                                                                            x3 += 0x668;
                                                                                            while (true) {
                                                                                                __asm("ldaxr w4, [x3]");
                                                                                                x4 += x0;
                                                                                                __asm("stlxr w27, w4, [x3]");
                                                                                                if (x27 == 0) break;
                                                                                            }
                                                                                        } else {
                                                                                            x3 += 0x668;
                                                                                            __asm("ldaddal w0, w4, [x3]");
                                                                                            x4 += x0;
                                                                                        }
                                                                                    }
                                                                                    w3 = *(uint64_t*)0x6bd530;
                                                                                    if (((w3 >> 0) & 1) != 0) {
                                                                                        sub_3596d0();
                                                                                    } else {
                                                                                        x1 = xzr;
                                                                                        x0 = xzr;
                                                                                    }
                                                                                    stack_78 = x1;
                                                                                    stack_158 = x0;
                                                                                    sub_339050(stack_1c0, 4, 1);
                                                                                    x0 = stack_78;
                                                                                    if (x0 != 0) {
                                                                                        sub_35a4b0(stack_158, x0, stack_1c0, xzr);
                                                                                        x4 = stack_158;
                                                                                        w5 = *(void*)(x4 + 0x350);
                                                                                        if (w5 == 0) {
                                                                                            x3 = x4 + 0x320;
                                                                                            *(void*)(x3) = wzr;
                                                                                        } else {
                                                                                            x3 = x5 - 1;
                                                                                            *(void*)(x4 + 0x350) = w3;
                                                                                        }
                                                                                        x3 = *(void*)(x4 + 0x108);
                                                                                        x5 = x3 - 1;
                                                                                        *(void*)(x4 + 0x108) = w5;
                                                                                        if (w3 == 1) {
                                                                                            w3 = *(void*)(x28 + 0xb1);
                                                                                            if (((w3 >> 0) & 1) != 0) {
                                                                                                x3 = -0x522;
                                                                                                *(void*)(x28 + 16) = x3;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    x0 = stack_1c0;
                                                                                    x1 = xzr;
                                                                                    x2 = xzr;
                                                                                    return x0;
                                                                                } else {
                                                                                    w0 = stack_4f;
                                                                                    if (((w0 >> 0) & 1) == 0) {
                                                                                        x0 = stack_180;
                                                                                    } else {
                                                                                        x1 = 1;
                                                                                        x0 = stack_180;
                                                                                        *(void*)(x0 + 0x114) = w1;
                                                                                        w1 = *(uint64_t*)0x6e65b0;
                                                                                        if (((w1 >> 0) & 1) == 0) {
                                                                                            x1 = 1;
                                                                                            x2 += 0x5f4;
                                                                                            while (true) {
                                                                                                __asm("ldaxr w3, [x2]");
                                                                                                x3 += x1;
                                                                                                __asm("stlxr w27, w3, [x2]");
                                                                                                if (x27 == 0) break;
                                                                                            }
                                                                                        } else {
                                                                                            x1 = 1;
                                                                                            x2 += 0x5f4;
                                                                                            __asm("ldaddal w1, w3, [x2]");
                                                                                            x3 += x1;
                                                                                        }
                                                                                        x1 += 0x5f8;
                                                                                        *(uint64_t*)0x6be5f8 = wzr;
                                                                                    }
                                                                                    goto label_33ca18;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            x2 = stack_e8;
                                                                            if (x2 != 0) {
                                                                                goto label_33d414;
                                                                            } else {
                                                                                sub_33bcf0();
                                                                                x0 = stack_180;
                                                                                goto label_33ca18;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            *(void*)(x2 + 0x114) = wzr;
                                                            w4 = *(uint64_t*)0x6e65b0;
                                                            if (((w4 >> 0) & 1) == 0) {
                                                                x4 = -1;
                                                                x5 += 0x5f4;
                                                                while (true) {
                                                                    __asm("ldaxr w6, [x5]");
                                                                    x6 += x4;
                                                                    __asm("stlxr w27, w6, [x5]");
                                                                    if (x27 == 0) break;
                                                                }
                                                            } else {
                                                                x4 = -1;
                                                                x5 += 0x5f4;
                                                                __asm("ldaddal w4, w6, [x5]");
                                                                x6 += x4;
                                                            }
                                                            if (((w6 >> 31) & 1) != 0) {
                                                                goto label_33dcb0;
                                                            } else {
                                                                x0 += 0x5a0;
                                                                sub_30b8d0();
                                                                x1 = *(uint64_t*)0x6be600;
                                                                if (x1 == 0) {
label_33d1f4:
                                                                    x0 += 0x5a0;
                                                                    sub_30bda0();
                                                                    x0 = sub_33e300(stack_1b8, stack_118, stack_120, stack_188, stack_108, stack_110);
                                                                    if (x0 == 0) {
                                                                        x0 = sub_33e560();
                                                                        if (x0 != 0) {
                                                                            sub_343390(x0, x1);
                                                                            x1 = 1;
                                                                            x2 = stack_180;
                                                                            *(void*)(x2 + 0x114) = w1;
                                                                            w1 = *(uint64_t*)0x6e65b0;
                                                                            if (((w1 >> 0) & 1) == 0) {
                                                                                x3 = 1;
                                                                                x4 += 0x5f4;
                                                                                while (true) {
                                                                                    __asm("ldaxr w5, [x4]");
                                                                                    x5 += x3;
                                                                                    __asm("stlxr w27, w5, [x4]");
                                                                                    if (x27 == 0) break;
                                                                                }
                                                                            } else {
                                                                                x3 = 1;
                                                                                x4 += 0x5f4;
                                                                                __asm("ldaddal w3, w5, [x4]");
                                                                                x5 += x3;
                                                                            }
                                                                            x3 += 0x5f8;
                                                                            *(uint64_t*)0x6be5f8 = wzr;
                                                                            x3 = 3;
                                                                            x4 = stack_170;
                                                                            *(void*)(x4 + 0x1240) = x3;
                                                                            w3 = *(uint64_t*)0x6be530;
                                                                            if (((w3 >> 0) & 1) != 0) {
                                                                                sub_3596d0();
                                                                            } else {
                                                                                x1 = xzr;
                                                                                x0 = xzr;
                                                                            }
                                                                            stack_58 = x1;
                                                                            stack_130 = x0;
                                                                            sub_339050(stack_190, 4, 1);
                                                                            x0 = stack_58;
                                                                            if (x0 != 0) {
                                                                                sub_35a4b0(stack_130, x0, stack_190, xzr);
                                                                                x4 = stack_130;
                                                                                w5 = *(void*)(x4 + 0x350);
                                                                                if (w5 == 0) {
                                                                                    x3 = x4 + 0x320;
                                                                                    *(void*)(x3) = wzr;
                                                                                } else {
                                                                                    x3 = x5 - 1;
                                                                                    *(void*)(x4 + 0x350) = w3;
                                                                                }
                                                                                x3 = *(void*)(x4 + 0x108);
                                                                                x5 = x3 - 1;
                                                                                *(void*)(x4 + 0x108) = w5;
                                                                                if (w3 == 1) {
                                                                                    w3 = *(void*)(x28 + 0xb1);
                                                                                    if (((w3 >> 0) & 1) != 0) {
                                                                                        x3 = -0x522;
                                                                                        *(void*)(x28 + 16) = x3;
                                                                                    }
                                                                                }
                                                                            }
                                                                            x0 = stack_190;
                                                                            x1 = xzr;
                                                                            x2 = xzr;
                                                                            return x0;
                                                                        } else {
                                                                            sub_33e460(stack_1b8, stack_118, stack_120, stack_160, stack_80, stack_88, stack_d8);
                                                                            x2 = stack_180;
                                                                            w3 = stack_4f;
                                                                            goto label_33d2cc;
                                                                        }
                                                                    } else {
                                                                        sub_343390();
                                                                        x1 = 1;
                                                                        x0 = stack_180;
                                                                        *(void*)(x0 + 0x114) = w1;
                                                                        w1 = *(uint64_t*)0x6e65b0;
                                                                        if (((w1 >> 0) & 1) == 0) {
                                                                            x1 = 1;
                                                                            x2 += 0x5f4;
                                                                            while (true) {
                                                                                __asm("ldaxr w3, [x2]");
                                                                                x3 += x1;
                                                                                __asm("stlxr w27, w3, [x2]");
                                                                                if (x27 == 0) break;
                                                                            }
                                                                        } else {
                                                                            x1 = 1;
                                                                            x2 += 0x5f4;
                                                                            __asm("ldaddal w1, w3, [x2]");
                                                                            x3 += x1;
                                                                        }
                                                                        x1 += 0x5f8;
                                                                        *(uint64_t*)0x6be5f8 = wzr;
                                                                        goto label_33ca18;
                                                                    }
                                                                } else {
                                                                    x0 = sub_345400(xzr);
                                                                    if (x0 != 0) {
                                                                        stack_178 = x0;
                                                                        x0 = sub_344ea0(0x80);
                                                                        stack_198 = x0;
                                                                        stack_90[0] = x1; stack_90[1] = x2;
                                                                        x0 += 0x5a0;
                                                                        sub_30bda0(x0, x1, x2, w3);
                                                                        x0 = stack_198;
                                                                        if (x0 == 0) {
                                                                            goto label_33dca0;
                                                                        } else {
                                                                            sub_345770(stack_178, sp + 0x90);
                                                                            x2 = stack_90;
                                                                            if (x2 != 0) {
                                                                                goto label_33dc90;
                                                                            } else {
                                                                                sub_343390(stack_178);
                                                                                x1 = 1;
                                                                                x2 = stack_180;
                                                                                *(void*)(x2 + 0x114) = w1;
                                                                                w1 = *(uint64_t*)0x6e55b0;
                                                                                if (((w1 >> 0) & 1) == 0) {
                                                                                    x3 = 1;
                                                                                    x4 += 0x5f4;
                                                                                    while (true) {
                                                                                        __asm("ldaxr w5, [x4]");
                                                                                        x5 += x3;
                                                                                        __asm("stlxr w27, w5, [x4]");
                                                                                        if (x27 == 0) break;
                                                                                    }
                                                                                } else {
                                                                                    x3 = 1;
                                                                                    x4 += 0x5f4;
                                                                                    __asm("ldaddal w3, w5, [x4]");
                                                                                    x5 += x3;
                                                                                }
                                                                                x3 += 0x5f8;
                                                                                *(uint64_t*)0x6bd5f8 = wzr;
                                                                                x0 = stack_198;
                                                                                x1 = xzr;
                                                                                x2 = xzr;
                                                                                return x0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        goto label_33d1f4;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    x1 = 1;
                                                    *(void*)(x2 + 0x114) = w1;
                                                    w1 = *(uint64_t*)0x6e65b0;
                                                    if (((w1 >> 0) & 1) == 0) {
                                                        x1 = 1;
                                                        x3 += 0x5f4;
                                                        while (true) {
                                                            __asm("ldaxr w4, [x3]");
                                                            x4 += x1;
                                                            __asm("stlxr w27, w4, [x3]");
                                                            if (x27 == 0) break;
                                                        }
                                                    } else {
                                                        x1 = 1;
                                                        x3 += 0x5f4;
                                                        __asm("ldaddal w1, w4, [x3]");
                                                        x4 += x1;
                                                    }
                                                    x1 += 0x5f8;
                                                    *(uint64_t*)0x6be5f8 = wzr;
                                                    x0 += 0x5a0;
                                                    sub_30bda0();
                                                    x0 = stack_180;
                                                    goto label_33ca18;
                                                }
                                            }
                                        } else {
                                            goto label_33d06c;
                                        }
                                    }
                                } else {
                                    x0 += 0x880;
                                    x0 = sub_30afd0();
                                    if (x0 != 0) {
                                        x3 = 3;
                                        x4 = stack_1c0;
                                        *(void*)(x4 + 0x1240) = x3;
                                        x0 = *(void*)(x0 + 16);
                                        stack_1c0 = x0;
                                        w3 = *(uint64_t*)0x6bd530;
                                        if (((w3 >> 0) & 1) != 0) {
                                            x0 = sub_3596d0();
                                            x2 = x0;
                                            x0 = stack_1c0;
                                        } else {
                                            x1 = xzr;
                                            x2 = xzr;
                                        }
                                        stack_60 = x1;
                                        stack_138 = x2;
                                        sub_339050(x0, 4, 1);
                                        x0 = stack_60;
                                        if (x0 != 0) {
                                            sub_35a4b0(stack_138, x0, stack_1c0, xzr);
                                            x4 = stack_138;
                                            w5 = *(void*)(x4 + 0x350);
                                            if (w5 == 0) {
                                                x3 = x4 + 0x320;
                                                *(void*)(x3) = wzr;
                                            } else {
                                                x3 = x5 - 1;
                                                *(void*)(x4 + 0x350) = w3;
                                            }
                                            x3 = *(void*)(x4 + 0x108);
                                            x5 = x3 - 1;
                                            *(void*)(x4 + 0x108) = w5;
                                            if (w3 == 1) {
                                                w3 = *(void*)(x28 + 0xb1);
                                                if (((w3 >> 0) & 1) != 0) {
                                                    x3 = -0x522;
                                                    *(void*)(x28 + 16) = x3;
                                                }
                                            }
                                        }
                                        x0 = stack_1c0;
                                        x1 = xzr;
                                        x2 = xzr;
                                        return x0;
                                    } else {
                                        x0 += 0x960;
                                        sub_3213c0();
                                        x4 = stack_180;
                                        goto label_33cfe4;
                                    }
                                }
                            } else {
                                w5 = *(void*)(x4 + 0x114);
                                if (((w5 >> 0) & 1) == 0) {
                                    x5 = 1;
                                    *(void*)(x4 + 0x114) = w5;
                                    w5 = *(uint64_t*)0x6e55b0;
                                    if (((w5 >> 0) & 1) == 0) {
                                        x5 += 0x5f4;
                                        while (true) {
                                            __asm("ldaxr w6, [x5]");
                                            x6 += x2;
                                            __asm("stlxr w27, w6, [x5]");
                                            if (x27 == 0) break;
                                        }
                                    } else {
                                        x5 += 0x5f4;
                                        __asm("ldaddal w2, w6, [x5]");
                                        x6 += x2;
                                    }
                                    x2 += 0x5f8;
                                    *(uint64_t*)0x6bd5f8 = wzr;
                                }
                                x0 = sub_33ded0();
                                if (x0 != 0) {
                                    x2 = xzr;
                                    return x0;
                                } else {
                                    if (((w4 >> 0) & 1) == 0) {
                                        if (x3 == 0) {
                                            x0 = stack_d8;
label_33cf4c:
                                            x3 = x0;
                                        } else {
                                            x0 = stack_d8;
                                            if (x0 != 0) {
                                                if (x3 >= x0) {
                                                    goto label_33cf4c;
                                                }
                                            }
                                        }
                                        x4 = stack_180;
                                        x1 = x3;
                                        x0 = x2;
                                        x3 = stack_1c0;
                                        goto label_33cf60;
                                    } else {
                                        x0 = stack_180;
                                        goto label_33ca18;
                                    }
                                }
                            }
                        } else {
                            x0 = sub_331e30(xzr);
                            stack_f8 = x0;
                            stack_100 = w1;
                            x1 += 0x598;
                            *(uint64_t*)0x6bd598 = wzr;
                            x1 = stack_f8;
                            if (x1 != 0) {
                                stack_54 = w2;
                                stack_1c0 = x1;
                                if (x1 != 0) {
                                    x3 = *(void*)(x1 + 0xa0);
                                    stack_f8 = x3;
                                    x3 = stack_100;
                                    x3 -= 1;
                                    stack_100 = w3;
                                }
                                sub_33e830(sp + 0xf8);
                                x0 = stack_54;
                                if (w0 != 0) {
                                    w3 = *(uint64_t*)0x6e55b0;
                                    if (((w3 >> 0) & 1) == 0) {
                                        x3 += 0x668;
                                        while (true) {
                                            __asm("ldaxr w4, [x3]");
                                            x4 += x0;
                                            __asm("stlxr w27, w4, [x3]");
                                            if (x27 == 0) break;
                                        }
                                    } else {
                                        x3 += 0x668;
                                        __asm("ldaddal w0, w4, [x3]");
                                        x4 += x0;
                                    }
                                }
                                w3 = *(uint64_t*)0x6bd530;
                                if (((w3 >> 0) & 1) != 0) {
                                    sub_3596d0();
                                } else {
                                    x1 = xzr;
                                    x0 = xzr;
                                }
                                stack_68 = x1;
                                stack_140 = x0;
                                sub_339050(stack_1c0, 4, 1);
                                x0 = stack_68;
                                if (x0 != 0) {
                                    sub_35a4b0(stack_140, x0, stack_1c0, xzr);
                                    x4 = stack_140;
                                    w5 = *(void*)(x4 + 0x350);
                                    if (w5 == 0) {
                                        x3 = x4 + 0x320;
                                        *(void*)(x3) = wzr;
                                    } else {
                                        x3 = x5 - 1;
                                        *(void*)(x4 + 0x350) = w3;
                                    }
                                    x3 = *(void*)(x4 + 0x108);
                                    x5 = x3 - 1;
                                    *(void*)(x4 + 0x108) = w5;
                                    if (w3 == 1) {
                                        w3 = *(void*)(x28 + 0xb1);
                                        if (((w3 >> 0) & 1) != 0) {
                                            x3 = -0x522;
                                            *(void*)(x28 + 16) = x3;
                                        }
                                    }
                                }
                                x0 = stack_1c0;
                                x1 = xzr;
                                x2 = xzr;
                                return x0;
                            } else {
                                x0 = stack_128;
                                x1 = stack_d8;
                                x2 = 1;
                                x3 = stack_1c0;
                                goto label_33ce74;
                            }
                        }
                    } else {
                        x0 += 0x5a0;
                        sub_30b8d0();
                        x0 = sub_344ea0(0x80);
                        stack_1a8 = x0;
                        stack_c0[0] = x1; stack_c0[1] = x2;
                        x0 += 0x5a0;
                        sub_30bda0(x0, x1, x2, w3);
                        x0 = stack_1a8;
                        if (x0 != 0) {
                            sub_345770(stack_1c0, sp + 0xc0);
                            x2 = stack_c0;
                            if (x2 != 0) {
                                sub_365130("", 0x25);
                                goto label_33dc50;
                            } else {
                                x0 = stack_1a8;
                                x1 = xzr;
                                x2 = xzr;
                                return x0;
                            }
                        } else {
                            x0 = stack_128;
                            x1 = stack_d8;
                            x3 = stack_1c0;
                            goto label_33cd9c;
                        }
                    }
                }
            } else {
                x4 = *(uint64_t*)0x6bd600;
                if (x4 == 0) {
                    goto label_33cba0;
                } else {
                    x0 += 0x5a0;
                    sub_30b8d0();
                    x1 = *(uint64_t*)0x6bd610;
                    if (w1 != 0) {
                        x1 = *(uint64_t*)0x6bd600;
                        if (x1 != 0) {
                            x2 = *(void*)(x1 + 0xa0);
                            *(uint64_t*)0x6bd600 = x2;
                            if (x2 == 0) {
                                *(uint64_t*)0x6bd608 = xzr;
                            }
                            x2 = *(uint64_t*)0x6bd610;
                            x2 -= 1;
                            *(uint64_t*)0x6bd610 = w2;
                        }
                    } else {
                        x1 = xzr;
                    }
                    x0 += 0x5a0;
                    sub_30bda0(x0, x1);
                    x0 = stack_150;
                    if (x0 != 0) {
                        x1 = xzr;
                        x2 = xzr;
                        return x0;
                    } else {
                        x0 = stack_128;
                        x1 = stack_d8;
                        x3 = stack_1c0;
                        goto label_33cba0;
                    }
                }
            }
        } else {
            x0 += 0x960;
            x0 = sub_320760(x0, stack_1c0, x0);
            if (x0 != 0) {
                x1 = xzr;
                x2 = 1;
                return x0;
            } else {
                x0 = x1;
                x1 = stack_d8;
                goto label_33cadc;
            }
        }
    } else {
        x0 = sub_356230(x0);
        if (x0 != 0) {
            stack_1b0 = x0;
            w3 = *(uint64_t*)0x6be530;
            if (((w3 >> 0) & 1) != 0) {
                x0 = sub_3596d0();
                x2 = x0;
                x0 = stack_1b0;
            } else {
                x1 = xzr;
                x2 = xzr;
            }
            stack_148 = x2;
            stack_70 = x1;
            sub_339050(x0, 4, 1);
            x0 = stack_70;
            if (x0 != 0) {
                sub_35a4b0(stack_148, x0, stack_1b0, xzr);
                x4 = stack_148;
                w5 = *(void*)(x4 + 0x350);
                if (w5 == 0) {
                    x3 = x4 + 0x320;
                    *(void*)(x3) = wzr;
                } else {
                    x3 = x5 - 1;
                    *(void*)(x4 + 0x350) = w3;
                }
                x3 = *(void*)(x4 + 0x108);
                x5 = x3 - 1;
                *(void*)(x4 + 0x108) = w5;
                if (w3 == 1) {
                    w3 = *(void*)(x28 + 0xb1);
                    if (((w3 >> 0) & 1) != 0) {
                        x3 = -0x522;
                        *(void*)(x28 + 16) = x3;
                    }
                }
            }
            x0 = stack_1b0;
            x1 = xzr;
            x2 = 1;
            return x0;
        } else {
            x0 = stack_e0;
            x1 = stack_d8;
            goto label_33cab0;
        }
    }
label_33dd30:
    x4 = x6;
    x2 = xzr;
    goto label_33cd3c;
label_33dd3c:
    x4 = xzr;
    x2 = xzr;
    goto label_33cd3c;
}

