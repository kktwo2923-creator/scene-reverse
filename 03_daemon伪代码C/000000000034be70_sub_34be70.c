// sub_34be70 at 0x34be70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34be70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34c518:
            stack_10[0] = x1; stack_10[1] = x2;
            stack_20 = x3;
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            x1 = stack_10[0]; x2 = stack_10[1];
            x3 = stack_20;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_70 = x30;
    stack_8 = x29;
    x4 = *(void*)(x28 + 0x30);
    stack_58[0] = x1; stack_58[1] = x2;
    x5 = *(uint64_t*)0x6a5878;
    x5 = *(void*)(x5);
    if (x5 == 0) {
label_34bed4:
        x5 = xzr;
    } else {
        if (x4 == 0) {
            goto label_34bed4;
        } else {
            x5 = *(void*)(x28);
            x6 = *(void*)(x4);
            x7 = *(void*)(x6);
            if (x7 != x5) {
                x5 = xzr;
            } else {
                x5 = *(void*)(x28 + 8);
                x6 = *(void*)(x6 + 8);
                __asm("cset x5, eq");
            }
        }
    }
    if (w0 == 0x1b) {
        if (((w5 >> 0) & 1) == 0) {
            x5 = *(void*)(x1 + 8);
            wzr = w5 + 2;
            if (w5 != 0x80) {
                wzr = w5 + 2;
                if (wzr != 0) {
                    x6 = 1;
                } else {
label_34c3d8:
                    __asm("cset x6, eq");
                    wzr = w5 + 2;
                    if (x4 != 0) {
                        x5 = x4 + 0x524;
                        w5 = *(void*)(x5);
                        __asm("ubfx x5, x5, #0x0, #0x8");
                        if (w5 != 0) {
                            __asm("cset x6, eq");
                        }
                    }
                }
            } else {
                goto label_34c3d8;
            }
            if (((w6 >> 0) & 1) != 0) {
                x5 = stack_60;
                x2 = *(void*)(x5 + 0x1a8)[0]; x1 = *(void*)(x5 + 0x1a8)[1];
                sub_341d80(*(void*)(x5 + 0x1b8));
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        stack_78 = w0;
        stack_90 = x3;
        stack_50 = x4;
        stack_3b = w5;
        if (w0 != 5) {
label_34bf3c:
            if (w0 != 10) {
label_34bf80:
                if (w0 == 0x21) {
                    sub_332e70();
                    x29 = stack_8;
                    x30 = stack_0;
                    return w0;
                } else {
                    if (w0 == 0x17) {
                        x2 = *(uint64_t*)0x6e60ec;
                        if (w2 == 0) {
                            if (((w5 >> 0) & 1) == 0) {
                                sub_34b6c0(x3, sp + 0x58);
                                w0 = stack_78;
                                x3 = stack_90;
                                x4 = stack_50;
                            }
                        }
                    }
                    if (w0 >= 0x41 /* unsigned */) {
                        x1 = 4;
                    } else {
                        __asm("ubfiz x1, x0, #0x3, #0x20");
                        x1 += (x1 << 1);
                        x2 += 0x4a0;
                        x1 = *(void*)(x2 + x1);
                    }
                    x2 = stack_58;
                    x2 = *(void*)(x2 + 8);
                    if (w2 != 0) {
                        wzr = w2 + 6;
                        if (wzr != 0) {
                            if (((w1 >> 3) & 1) != 0) {
                                w2 = *(void*)(x3 + 0xb7);
                                if (((w2 >> 0) & 1) != 0) {
label_34c00c:
                                    x1 = 4;
                                } else {
                                    x2 = *(void*)(x4 + 0xb8);
                                    if (x3 != x2) {
                                        goto label_34c00c;
                                    }
                                }
                            }
                        }
                    }
                    stack_4c = w1;
                    x1 = stack_60;
                    w0 = sub_334ef0(*(void*)(x1 + 0x1b8));
                    x1 = stack_58;
                    x2 = 4;
                    x3 = stack_4c;
                    __asm("csel x2, x2, x3, ne");
                    x1 = *(void*)(x1 + 8);
                    if (w1 == 0) {
label_34c054:
                        stack_4c = w2;
                        if (w1 == 0) {
label_34c068:
                            w0 = sub_34cf00(stack_78);
                            if (((w0 >> 0) & 1) != 0) {
                                x29 = stack_8;
                                x30 = stack_0;
                                return w0;
                            } else {
                                x2 = stack_4c;
label_34c078:
                                x4 = stack_58;
                                x4 = *(void*)(x4 + 8);
                                if (w4 == 0) {
label_34c090:
                                    w0 = stack_78;
                                    __asm("ubfx x4, x0, #0x5, #0x1b");
                                    if (x4 >= 3 /* unsigned */) {
                                        sub_36bea0();
                                        goto label_34c518;
                                    } else {
                                        x5 += 0xee0;
                                        x4 = x5 + (x4 << 2);
                                        w4 = *(void*)(x4);
                                        x5 = x0 & 0x1f;
                                        x6 = 1;
                                        __asm("lsl x5, x6, x5");
                                        if ((w5 & w4) == 0) {
label_34c0d4:
                                            if (w0 != 0x1f) {
label_34c10c:
                                                if (((w2 >> 1) & 1) != 0) {
                                                    sub_34c6a0();
                                                    w0 = stack_78;
                                                    x2 = stack_4c;
                                                }
                                                if ((w2 & 12) == 0) {
                                                    x29 = stack_8;
                                                    x30 = stack_0;
                                                    return w0;
                                                } else {
                                                    x4 = 2;
                                                    x3 = stack_50;
                                                    *(void*)(x3 + 0xf4) = w4;
                                                    x2 = stack_90;
                                                    x4 = x2;
                                                    *(void*)(x3 + 0xc0) = x4;
                                                    x4 += 0x644;
                                                    w4 = *(uint64_t*)0x6e6644;
                                                    if (w4 == 0) {
                                                        sub_334a20();
                                                        w0 = stack_78;
                                                        x2 = stack_90;
                                                        x3 = stack_50;
                                                    }
                                                    sub_34c540(x0, sp + 0x58);
                                                    x4 += 0x384;
                                                    w4 = *(uint64_t*)0x698384;
                                                    x5 = *(void*)(x28 + 0x30);
                                                    w6 = *(void*)(x5 + 0x122);
                                                    x7 = x6;
                                                    if (w7 == 0) {
                                                        w2 = *(void*)(x5 + 0xf4);
                                                        __asm("ubfx x3, x4, #0x2, #0x1e");
                                                        x2 = 2;
                                                        __asm("csel x1, x2, x3, hs");
                                                    } else {
                                                        x1 = x6;
                                                    }
                                                    if (w1 > 0) {
                                                        x1 = stack_60;
                                                        x27 = *(void*)(x1);
                                                        x1 += 0x644;
                                                        w2 = *(uint64_t*)0x6e6644;
                                                        if (w2 <= 0) {
                                                            x2 = xzr;
                                                        } else {
                                                            x2 = stack_50;
                                                            x2 = *(void*)(x2 + 0xb8);
                                                            if (x0 == x2) {
                                                                x2 = xzr;
                                                            } else {
                                                                if (x2 == 0) {
                                                                    x2 = xzr;
                                                                } else {
                                                                    x2 += 0x90;
                                                                    w2 = *(void*)(x2);
                                                                    x2 &= -0x1001;
                                                                    __asm("cset x2, eq");
                                                                }
                                                            }
                                                        }
                                                        stack_40 = w4;
                                                        if (((w2 >> 0) & 1) == 0) {
                                                            w1 = *(void*)(x1);
                                                        }
                                                        sub_34b070(sp + 0x58);
                                                        w4 = stack_40;
                                                    }
                                                    if (((w4 >> 0) & 1) != 0) {
                                                        w1 = *(uint64_t*)0x6e65b0;
                                                        if (((w1 >> 0) & 1) == 0) {
                                                            x1 = 1;
                                                            x2 += 0x644;
                                                            while (true) {
                                                                __asm("ldaxr w27, [x2]");
                                                                if (w27 != wzr) {
                                                                    break;
                                                                } else {
                                                                    __asm("stlxr w27, w1, [x2]");
                                                                    if (x27 == 0) break;
                                                                    continue;
                                                                }
                                                                break;
                                                            }
                                                            __asm("cset x3, eq");
                                                        } else {
                                                            x1 = 1;
                                                            x2 += 0x644;
                                                            w27 = wzr;
                                                            __asm("casal w27, w1, [x2]");
                                                            __asm("cset x3, eq");
                                                        }
                                                        if (((w3 >> 0) & 1) == 0) {
                                                            w4 = *(uint64_t*)0x6e65b0;
                                                            if (((w4 >> 0) & 1) == 0) {
                                                                while (true) {
                                                                    __asm("ldaxr w4, [x2]");
                                                                    x4 += x1;
                                                                    __asm("stlxr w27, w4, [x2]");
                                                                    if (x27 == 0) break;
                                                                }
                                                            } else {
                                                                __asm("ldaddal w1, w4, [x2]");
                                                                x4 += x1;
                                                            }
                                                        }
                                                        w1 = *(void*)(x2);
                                                        x4 = *(uint64_t*)0x6be5c8;
                                                        x5 = *(uint64_t*)0x6be5d8;
                                                        x6 += 0x620;
                                                        w7 = *(uint64_t*)0x6e6620;
                                                        x5 = x7 + x5;
                                                        x4 -= x5;
                                                        if (w1 < w4) {
                                                            x0 = 3;
                                                            sub_36c600(w0, x1, x2, w3);
                                                            x2 += 0x644;
                                                            w3 = stack_3a;
                                                            x6 += 0x620;
                                                        }
                                                        if (((w3 >> 0) & 1) == 0) {
                                                            w1 = *(void*)(x2);
                                                            x0 = xzr;
                                                            while (true) {
                                                                if (w0 < w1) {
                                                                    x0 = 0x989680;
                                                                    sub_36c560(w0, w1);
                                                                    x0 += 0x644;
                                                                    w1 = *(uint64_t*)0x6e6644;
                                                                    x0 = stack_44;
                                                                    continue;
                                                                } else {
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                        } else {
                                                            w1 = *(void*)(x2);
                                                            x0 = 0x989680;
                                                            while (true) {
label_34c4d4:
                                                                if (w0 == 0) {
                                                                    x3 = xzr;
                                                                } else {
                                                                    w3 = *(void*)(x2);
                                                                    x4 = *(uint64_t*)0x6be5c8;
                                                                    x5 = *(uint64_t*)0x6be5d8;
                                                                    w7 = *(void*)(x6);
                                                                    x5 = x7 + x5;
                                                                    x4 -= x5;
                                                                    __asm("cset x3, lt");
                                                                }
                                                            }
label_34c50c:
                                                        }
                                                        sub_34c6a0(6);
                                                    }
                                                    x0 = 2;
                                                    sub_36c4a0(w0);
                                                    x29 = stack_8;
                                                    x30 = stack_0;
                                                    return w0;
                                                }
                                            } else {
                                                x4 = stack_58;
                                                x4 = *(void*)(x4 + 8);
                                                if (w4 != 1) {
                                                    goto label_34c10c;
                                                } else {
                                                    x4 += 0x648;
                                                    w4 = *(uint64_t*)0x6e6648;
                                                    if (w4 == 0) {
                                                        goto label_34c10c;
                                                    } else {
                                                        x29 = stack_8;
                                                        x30 = stack_0;
                                                        return w0;
                                                    }
                                                }
                                            }
                                        } else {
                                            x29 = stack_8;
                                            x30 = stack_0;
                                            return w0;
                                        }
                                    }
                                } else {
                                    wzr = w4 + 6;
                                    if (wzr != 0) {
                                        w0 = stack_78;
                                        goto label_34c0d4;
                                    } else {
                                        goto label_34c090;
                                    }
                                }
                            }
                        } else {
                            wzr = w1 + 6;
                            if (wzr == 0) {
                                goto label_34c068;
                            } else {
                                if (((w2 >> 0) & 1) == 0) {
                                    goto label_34c078;
                                } else {
                                    goto label_34c068;
                                }
                            }
                        }
                    } else {
                        wzr = w1 + 6;
                        if (wzr == 0) {
                            goto label_34c054;
                        } else {
                            if (((w2 >> 3) & 1) != 0) {
                                w1 = stack_78;
                                x2 = stack_90;
                                x3 = stack_58;
                                x3 = *(void*)(x3 + 8);
                                *(void*)(x2 + 0x100) = x3;
                                x3 = stack_60;
                                x3 = *(void*)(x3 + 0xb0);
                                *(void*)(x2 + 0x108) = x3;
                                x3 = stack_60;
                                x3 = *(void*)(x3 + 0x1b8);
                                sub_34b2a0(sp + 0x58, w1, x2, x3);
                                x29 = stack_8;
                                x30 = stack_0;
                                return w0;
                            } else {
                                goto label_34c054;
                            }
                        }
                    }
                }
            } else {
                x26 = *(uint64_t*)0x6b8b88;
                if (x26 == 0) {
                    goto label_34bf80;
                } else {
                    w0 = (*x1)(x3, *(void*)(x26));
                    if (((w0 >> 0) & 1) != 0) {
                        x29 = stack_8;
                        x30 = stack_0;
                        return w0;
                    } else {
                        w0 = stack_78;
                        x3 = stack_90;
                        x4 = stack_50;
                        w5 = stack_3b;
                        goto label_34bf80;
                    }
                }
            }
        } else {
            x26 = *(uint64_t*)0x6b8b80;
            if (x26 == 0) {
                goto label_34bf3c;
            } else {
                w0 = (*x4)(x1, sp + 0x58, x3, x3, *(void*)(x26));
                if (((w0 >> 0) & 1) != 0) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return w0;
                } else {
                    w0 = stack_78;
                    x3 = stack_90;
                    x4 = stack_50;
                    w5 = stack_3b;
                    goto label_34bf3c;
                }
            }
        }
    }
label_34c488:
    stack_3c = w0;
    x0 = 0x1388;
    sub_36c560(w0, w1);
    w0 = stack_3c;
    x1 = 0x1388;
    x0 -= x1;
    x2 += 0x644;
    w1 = *(uint64_t*)0x6e6644;
    x3 = stack_48;
    __asm("csel x1, x1, x3, gt");
    x3 = 0x989680;
    __asm("csel x0, x3, x0, gt");
    x6 += 0x620;
    goto label_34c4d4;
    if (((w3 >> 0) & 1) != 0) {
        goto label_34c488;
    }
    goto label_34c50c;
}

