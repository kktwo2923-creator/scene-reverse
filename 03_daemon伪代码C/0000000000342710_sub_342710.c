// sub_342710 at 0x342710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_342710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xc0;
        if (x17 <= x16 /* unsigned */) {
label_343374:
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    while (true) {
label_343108:
        if (x3 == 0) {
            break;
        } else {
            stack_e8 = x3;
            stack_120 = x1;
            x1 = *(void*)(x3 + 8);
            x0 += 0x5a8;
            x0 = sub_30b1f0(x0, x1);
            if (x0 != 0) {
                x5 = *(uint64_t*)0x6be5c0;
                x5 -= 1;
                *(uint64_t*)0x6be5c0 = w5;
            }
            x1 = stack_e8;
            *(void*)(x1 + 0x30) = x0;
            x6 = stack_120;
            *(void*)(x1 + 8) = x6;
            x0 = stack_f8;
            x2 = stack_148;
            x5 = stack_58;
            x3 = stack_130;
            continue;
        }
        break;
    }
    w6 = *(uint64_t*)0x6e6604;
    if (w6 != 0) {
        while (true) {
            if (x0 == 0) {
                break;
            } else {
                stack_118 = x0;
                stack_110 = x1;
                x0 += 0x960;
                x0 = sub_320510(x0, x0, stack_b0);
                if (((w0 >> 0) & 1) == 0) {
                    goto label_343318;
                } else {
                    x1 = stack_118;
                    x1 = *(void*)(x1 + 8);
                    x0 += 0x5a8;
                    x0 = sub_30b1f0(x0, x1);
                    if (x0 != 0) {
                        x5 = *(uint64_t*)0x6be5c0;
                        x5 -= 1;
                        *(uint64_t*)0x6be5c0 = w5;
                    }
                    x1 = stack_118;
                    *(void*)(x1 + 0x30) = x0;
                    x6 = stack_110;
                    *(void*)(x1 + 8) = x6;
                    x2 = stack_148;
                    x5 = stack_58;
                    x0 = stack_130;
                    continue;
                }
                break;
            }
            break;
        }
    }
label_343154:
    stack_e8 = x1;
    while (true) {
        if (x0 != 0) {
            x2 = *(void*)(x0 + 8);
            sub_345010(x0, stack_b0, x2);
            x1 = stack_e8;
            x2 = stack_148;
            x5 = stack_58;
            x0 = stack_130;
            continue;
        } else {
            break;
        }
        break;
    }
    *(uint64_t*)0x6babc0 = w2;
    *(uint64_t*)0x6babd0 = xzr;
    x0 = 1;
    while (true) {
        if (w2 < w0 /* unsigned */) {
            break;
        } else {
            x3 = x2;
            x4 = x0;
            while (true) {
                if (w2 != 0) {
                    __asm("udiv w6, w0, w2");
                    w6 *= w2;
                    x0 = x2;
                    x2 = x6;
                    continue;
                } else {
                    break;
                }
                break;
            }
            if (w0 == 1) {
                x27 += 0xbc8;
                x0 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
                x2 = *(uint64_t*)0x6babd8;
                x6 += 1;
                if (x2 < x6 /* unsigned */) {
                    stack_70 = w4;
                    x4 += 0x1e0;
                    sub_366eb0(x0, x6, x2, 1);
                    *(uint64_t*)0x6babd8 = x2;
                    w5 = *(uint64_t*)0x6e6aa0;
                    if (w5 != 0) {
                        x0 = sub_36bbd0(x0, x1, x2, x3, x4, *(uint64_t*)0x6babc8);
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x5;
                    }
                    *(uint64_t*)0x6babc8 = x0;
                    x3 = stack_148;
                    w4 = stack_70;
                    x5 = stack_58;
                    x6 = x1;
                    x1 = stack_e8;
                }
                *(uint64_t*)0x6babd0 = x6;
                x6 -= 1;
                *(void*)(x0 + (x6 << 2)) = w4;
            }
            x0 = x4 + 1;
            x2 = x3;
            continue;
        }
        break;
    }
    x3 += 0x630;
    *(uint64_t*)0x6e6630 = w2;
    if (w2 != w5) {
        x0 += 0xe00;
        sub_31a140(x0, stack_b0);
        x1 = stack_e8;
    }
    x0 = x1;
    return x0;
    x20 = sp - 0x140;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x3 = *(uint64_t*)0x6e5630;
    if (((w3 >> 31) & 1) != 0) {
label_343360:
        sub_365130("", 0x17);
        goto label_343374;
    }
    if (w0 <= 0) {
        goto label_343360;
    }
    stack_148 = w0;
    stack_58 = w3;
    w4 = *(uint64_t*)0x6bd530;
    if (((w4 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = stack_58;
        x2 = x0;
        x0 = stack_148;
    } else {
        x1 = xzr;
        x2 = xzr;
    }
    if (x1 != 0) {
        stack_d8 = x2;
        x3 = x0;
        sub_3597f0(x2, x1, x3);
        x3 = stack_d8;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x0 = x3 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x4 - 1;
            *(void*)(x3 + 0x350) = w0;
        }
        x0 = *(void*)(x3 + 0x108);
        x1 = x0 - 1;
        *(void*)(x3 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    }
    sub_36c7b0();
    x0 = stack_8;
    x1 = *(uint64_t*)0x6bd6c8;
    if (x1 == 0) {
        x4 = stack_58;
    } else {
        x3 = *(uint64_t*)0x6bd6d0;
        x4 = stack_58;
        x5 = x4;
        x6 = x0 - x1;
        x3 = x6 * x5;
        *(uint64_t*)0x6bd6d0 = x3;
    }
    stack_b0 = x0;
    *(uint64_t*)0x6bd6c8 = x0;
    x3 = *(uint64_t*)0x6b96d8;
    x5 = stack_148;
    if (w5 > w3) {
        x0 += 0x878;
        sub_30b8d0();
        x1 = *(uint64_t*)0x6b96e0;
        x2 = stack_148;
        if (w2 > w1) {
            stack_b8 = x2;
            x0 += 0xc60;
            x0 = sub_366de0(x0, x2);
            stack_130 = x0;
            x0 += 0xc60;
            sub_3637f0(x0, x0, stack_b8, *(uint64_t*)0x6b96d0, *(uint64_t*)0x6b96e0);
            x3 = stack_b8;
            x27 += 0x6d8;
            *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                sub_36bbd0(x0, x1, x2, x3, *(uint64_t*)0x6b96d0);
                x5 = stack_130;
                *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x4;
            } else {
                x5 = stack_130;
            }
            *(uint64_t*)0x6b96d0 = x5;
            x2 = stack_148;
label_342900:
            x4 = *(uint64_t*)0x6b9700;
            x27 += 0x6f0;
            x3 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
            x6 = x2 + 0x1f;
            __asm("sbfx x6, x6, #0x1f, #0x1");
            x6 = x2 + ((uint64_t)x6 >> 27);
            x6 += 0x1f;
            stack_74 = w6;
            __asm("sbfx x7, x6, #0x5, #0x1b");
            stack_60 = w7;
            if (w4 < w7) {
                __asm("sbfx x1, x6, #0x5, #0x1b");
                x0 += 0x1e0;
                x0 = sub_34d240(x0, x1, x5);
                x2 = stack_148;
                x6 = stack_74;
                x7 = stack_60;
                x4 = stack_a8;
                x5 = x4;
                x3 = x0;
label_34297c:
                x27 += 0x6f8;
                *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x4;
                w4 = *(uint64_t*)0x6e5aa0;
                if (w4 != 0) {
                    sub_36bbd0(x0, x1, x2, x3, *(uint64_t*)0x6b96f0);
                    *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
                }
                *(uint64_t*)0x6b96f0 = x3;
                x4 = *(uint64_t*)0x6b9720;
                x27 += 0x710;
                x3 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                if (w4 < w7) {
                    __asm("sbfx x1, x6, #0x5, #0x1b");
                    x0 += 0x1e0;
                    x0 = sub_34d240(x0, x1, x5);
                    x2 = stack_148;
                    x6 = stack_74;
                    x7 = stack_60;
                    x4 = stack_a0;
                    x5 = x4;
                    x3 = x0;
label_342a08:
                    x27 += 0x718;
                    *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x4;
                    w4 = *(uint64_t*)0x6e5aa0;
                    if (w4 != 0) {
                        sub_36bbd0(x0, x1, x2, x3, *(uint64_t*)0x6b9710);
                        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
                    }
                    *(uint64_t*)0x6b9710 = x3;
                    x4 = *(uint64_t*)0x6bb9e8;
                    x27 += 0x9d8;
                    x3 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                    if (w4 < w7) {
                        __asm("sbfx x1, x6, #0x5, #0x1b");
                        x0 += 0x1e0;
                        x0 = sub_34d240(x0, x1, x5);
                        x2 = stack_148;
                        x4 = stack_98;
                        x1 = x4;
                        x3 = x0;
label_342a8c:
                        x27 += 0x9e0;
                        *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x4;
                        w1 = *(uint64_t*)0x6e5aa0;
                        if (w1 != 0) {
                            sub_36bbd0(x0, *(uint64_t*)0x6bb9d8);
                            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x1;
                        }
                        x0 += 0x878;
                        sub_30bda0(x0, x1, x2, x3);
                        x0 = stack_b0;
                        x4 = stack_58;
                        x5 = stack_148;
                    } else {
                        __asm("sbfx x1, x6, #0x5, #0x1b");
                        if (x4 >= x1 /* unsigned */) {
                            goto label_342a8c;
                        } else {
label_343350:
                            sub_36bea0();
label_343354:
                            sub_36bea0();
label_343358:
                            sub_36bea0();
label_34335c:
                            sub_36bea0();
                            goto label_343360;
                        }
                    }
                } else {
                    __asm("sbfx x5, x6, #0x5, #0x1b");
                    if (x4 >= x5 /* unsigned */) {
                        goto label_342a08;
                    } else {
                        goto label_343354;
                    }
                }
            } else {
                __asm("sbfx x5, x6, #0x5, #0x1b");
                if (x4 >= x5 /* unsigned */) {
                    goto label_34297c;
                } else {
                    goto label_343358;
                }
            }
        } else {
            x4 = x2;
            if (x4 > x1 /* unsigned */) {
                goto label_34335c;
            } else {
                *(uint64_t*)0x6b96d8 = x4;
                goto label_342900;
            }
        }
    }
    x1 = x4;
    while (true) {
        if (w5 <= w4) {
            break;
        } else {
            x27 += 0x6d0;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            __asm("sxtw x6, w4");
            if (x6 >= x3 /* unsigned */) {
                goto label_34334c;
            } else {
                stack_6c = w4;
                stack_c0 = x6;
                x2 = *(void*)(x2 + (x6 << 3));
                if (x2 == 0) {
                    x0 += 0x40;
                    x0 = sub_30e0a0();
                    x4 = stack_6c;
                    x2 = x0;
                }
                stack_f0 = x2;
                sub_342150(x2, x4);
                x27 += 0x6d0;
                x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                x4 = stack_c0;
                if (x4 >= x3 /* unsigned */) {
                    goto label_343348;
                } else {
                    x0 = x2 + (x4 << 3);
                    w3 = *(uint64_t*)0x6e5aa0;
                    if (((w3 >> 0) & 1) != 0) {
                        sub_362490(x0, stack_f0);
                        x0 = stack_128;
                    }
                    x3 = stack_f0;
                    *(void*)(x0) = x3;
                    x3 = stack_6c;
                    x4 = x3 + 1;
                    x0 = stack_b0;
                    x1 = stack_58;
                    x5 = stack_148;
                    continue;
                }
            }
        }
        break;
    }
    stack_100 = x28;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xd0);
    if (x3 == 0) {
label_342cac:
        x2 = stack_100;
label_342cb0:
        x3 = *(void*)(x2 + 0x30);
        *(void*)(x3 + 0xd0) = xzr;
        x27 += 0x6d0;
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        if (x4 == 0) {
label_343344:
            sub_36bea0();
label_343348:
            sub_36bea0();
label_34334c:
            sub_36bea0();
            goto label_343350;
        } else {
            x0 = *(void*)(x3);
            *(void*)(x0 + 0x30) = xzr;
            *(void*)(x0 + 4) = wzr;
            sub_343390();
            w1 = *(uint64_t*)0x6bd530;
            if (((w1 >> 0) & 1) != 0) {
                sub_3596d0();
            } else {
                x1 = xzr;
                x0 = xzr;
            }
            if (x1 != 0) {
                sub_35a150(x0);
                x2 = stack_c8;
                w3 = *(void*)(x2 + 0x350);
                if (w3 == 0) {
                    x5 = x2 + 0x320;
                    *(void*)(x5) = wzr;
                } else {
                    x5 = x3 - 1;
                    *(void*)(x2 + 0x350) = w5;
                }
                x5 = *(void*)(x2 + 0x108);
                x6 = x5 - 1;
                *(void*)(x2 + 0x108) = w6;
                if (w5 == 1) {
                    w5 = *(void*)(x28 + 0xb1);
                    if (((w5 >> 0) & 1) != 0) {
                        x5 = -0x522;
                        *(void*)(x28 + 16) = x5;
                    }
                }
            }
        }
    } else {
        x4 = x3;
        x6 = *(void*)(x3);
        if (w5 > w6) {
            x1 = 1;
            *(void*)(x3 + 4) = w1;
            x1 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x1 + 0xd0);
            sub_310b90(*(void*)(x1 + 0x38));
        } else {
            if (x4 == 0) {
                goto label_342cac;
            } else {
                w3 = *(uint64_t*)0x6bd530;
                if (((w3 >> 0) & 1) != 0) {
                    x0 = sub_3596d0();
                    x5 = stack_148;
                    x2 = x1;
                    x3 = x0;
                    x0 = stack_b0;
                    x1 = stack_58;
                } else {
                    x2 = xzr;
                    x3 = xzr;
                }
                if (x2 != 0) {
                    stack_78 = x2;
                    stack_d0 = x3;
                    sub_35a2c0(x3, x2, 1);
                    x3 = stack_100;
                    x3 = *(void*)(x3 + 0x30);
                    sub_359950(stack_d0, stack_78, *(void*)(x3 + 0xd0));
                    x3 = stack_d0;
                    w4 = *(void*)(x3 + 0x350);
                    if (w4 == 0) {
                        x1 = x3 + 0x320;
                        *(void*)(x1) = wzr;
                    } else {
                        x1 = x4 - 1;
                        *(void*)(x3 + 0x350) = w1;
                    }
                    x1 = *(void*)(x3 + 0x108);
                    x2 = x1 - 1;
                    *(void*)(x3 + 0x108) = w2;
                    if (w1 == 1) {
                        w1 = *(void*)(x28 + 0xb1);
                        if (((w1 >> 0) & 1) != 0) {
                            x1 = -0x522;
                            *(void*)(x28 + 16) = x1;
                        }
                    }
                    x0 = stack_b0;
                    x1 = stack_58;
                    x5 = stack_148;
                }
                x2 = stack_100;
                x3 = *(void*)(x2 + 0x30);
                x3 = *(void*)(x3 + 0xd0);
                *(void*)(x3 + 0x30) = xzr;
            }
            goto label_342cb0;
        }
    }
    *(uint64_t*)0x6e5820 = xzr;
    x0 = stack_148;
    while (true) {
        x5 = stack_58;
        if (w0 >= w5) {
            break;
        } else {
            x27 += 0x6d0;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            __asm("sxtw x3, w0");
            if (x3 < x2 /* unsigned */) {
                stack_68 = w0;
                sub_342300(*(void*)(x1 + (x3 << 3)));
                x1 = stack_68;
                x0 = x1 + 1;
                continue;
            } else {
                goto label_342d9c;
            }
        }
        break;
    }
    x6 = *(uint64_t*)0x6b96d8;
    x2 = stack_148;
    if (w2 != w6) {
        x1 = x2;
        x0 += 0x878;
        sub_30b8d0(x0, x1);
        x1 = *(uint64_t*)0x6b96e0;
        x2 = stack_c0;
        if (x2 > x1 /* unsigned */) {
label_34333c:
            sub_36bea0();
label_343340:
            sub_36bea0();
            goto label_343344;
        } else {
            *(uint64_t*)0x6b96d8 = x2;
            x4 = *(uint64_t*)0x6b9700;
            x27 += 0x6f0;
            x3 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            x5 = stack_148;
            x6 = x5 + 0x1f;
            __asm("sbfx x6, x6, #0x1f, #0x1");
            x6 = x5 + ((uint64_t)x6 >> 27);
            x6 += 0x1f;
            stack_74 = w6;
            __asm("sbfx x7, x6, #0x5, #0x1b");
            stack_5c = w7;
            if (w4 < w7) {
                __asm("sbfx x1, x6, #0x5, #0x1b");
                x0 += 0x1e0;
                x0 = sub_34d240(x0, x1);
                x5 = stack_148;
                x6 = stack_74;
                x7 = stack_5c;
                x4 = stack_90;
                x8 = x4;
                x3 = x0;
label_342e68:
                x27 += 0x6f8;
                *(void*)(x27)[0] = x8; *(void*)(x27)[1] = x4;
                w4 = *(uint64_t*)0x6e5aa0;
                if (w4 != 0) {
                    sub_36bbd0(x0, x1, x2, x3, *(uint64_t*)0x6b96f0);
                    *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
                }
                *(uint64_t*)0x6b96f0 = x3;
                x4 = *(uint64_t*)0x6b9720;
                x27 += 0x710;
                x3 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                if (w4 < w7) {
                    __asm("sbfx x1, x6, #0x5, #0x1b");
                    x0 += 0x1e0;
                    x0 = sub_34d240(x0, x1);
                    x5 = stack_148;
                    x6 = stack_74;
                    x7 = stack_5c;
                    x4 = stack_88;
                    x8 = x4;
                    x3 = x0;
label_342ef0:
                    x27 += 0x718;
                    *(void*)(x27)[0] = x8; *(void*)(x27)[1] = x4;
                    w4 = *(uint64_t*)0x6e5aa0;
                    if (w4 != 0) {
                        sub_36bbd0(x0, x1, x2, x3, *(uint64_t*)0x6b9710);
                        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
                    }
                    *(uint64_t*)0x6b9710 = x3;
                    x4 = *(uint64_t*)0x6bb9e8;
                    x27 += 0x9d8;
                    x3 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                    if (w4 < w7) {
                        __asm("sbfx x1, x6, #0x5, #0x1b");
                        x0 += 0x1e0;
                        x0 = sub_34d240(x0, x1);
                        x5 = stack_148;
                        x1 = stack_80;
                        x4 = x1;
                        x3 = x0;
label_342f70:
                        x27 += 0x9e0;
                        *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x4;
                        w1 = *(uint64_t*)0x6e5aa0;
                        if (w1 != 0) {
                            sub_36bbd0(x0, *(uint64_t*)0x6bb9d8);
                            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x1;
                        }
                        x0 += 0x878;
                        sub_30bda0(x0, x1, x2, x3);
                        x2 = stack_148;
                        x5 = stack_58;
                    } else {
                        __asm("sbfx x1, x6, #0x5, #0x1b");
                        if (x4 >= x1 /* unsigned */) {
                            goto label_342f70;
                        } else {
label_343330:
                            sub_36bea0();
label_343334:
                            sub_36bea0();
label_343338:
                            sub_36bea0();
                            goto label_34333c;
                        }
                    }
                } else {
                    __asm("sbfx x8, x6, #0x5, #0x1b");
                    if (x4 >= x8 /* unsigned */) {
                        goto label_342ef0;
                    } else {
                        goto label_343334;
                    }
                }
            } else {
                __asm("sbfx x8, x6, #0x5, #0x1b");
                if (x4 >= x8 /* unsigned */) {
                    goto label_342e68;
                } else {
                    goto label_343338;
                }
            }
        }
    }
    x6 = x2 - 1;
    x7 = stack_100;
    x0 = xzr;
    x1 = xzr;
    x3 = xzr;
    while (true) {
        stack_f8 = x0;
        if (((w6 >> 31) & 1) != 0) {
            break;
        } else {
            x27 += 0x6d0;
            x8 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
            __asm("sxtw x10, w6");
            if (x10 >= x9 /* unsigned */) {
                goto label_34332c;
            } else {
                x8 = *(void*)(x8 + (x10 << 3));
                x9 = *(void*)(x7 + 0x30);
                x9 = *(void*)(x9 + 0xd0);
                if (x9 != x8) {
                    *(void*)(x8 + 4) = wzr;
                    while (true) {
                        x9 = x8 + 0x190;
                        w9 = *(void*)(x9);
                        x10 = x8 + 0x194;
                        w11 = *(void*)(x10);
                        x12 = x8 + 0x998;
                        x12 = *(void*)(x12);
                        w10 = *(void*)(x10);
                        if (w10 == w11) break;
                    }
                    if (w11 != w9) {
label_343050:
                        x9 = *(void*)(x8 + 0x60);
                        if (x9 == 0) {
                            x9 = xzr;
                        } else {
                            x9 = *(void*)(x9);
                        }
                        if (x9 != 0) {
                            stack_e8 = x8;
                            sub_344e10(x9, x1, x2, x3, x4, x5, w6);
                            x1 = stack_108;
                            x2 = stack_148;
                            x3 = stack_e0;
                            x5 = stack_58;
                            x6 = stack_64;
                            x7 = stack_100;
                            x8 = stack_e8;
                            x4 = x0;
                            x0 = stack_f8;
                        } else {
                            x4 = xzr;
                        }
                        if (x4 == 0) {
                            *(void*)(x8 + 8) = x3;
                            x3 = x8;
                        } else {
                            *(void*)(x8 + 0x30) = x4;
                            *(void*)(x8 + 8) = x1;
                            x1 = x8;
                        }
                    } else {
                        if (x12 != 0) {
                            goto label_343050;
                        } else {
                            *(void*)(x8 + 8) = x0;
                            x0 = x8;
                        }
                    }
                }
                x6 -= 1;
                continue;
            }
        }
        break;
    }
    goto label_343108;
label_342d9c:
    goto label_343340;
label_343318:
    x0 = stack_118;
    x1 = stack_110;
    x2 = stack_148;
    x5 = stack_58;
    goto label_343154;
label_34332c:
    sub_36bea0();
    goto label_343330;
}

