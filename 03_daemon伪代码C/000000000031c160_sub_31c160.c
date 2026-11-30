// sub_31c160 at 0x31c160, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31c160()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 0x90;
        if (x17 <= x16 /* unsigned */) {
label_31c610:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31c350:
    sub_365130("GpuMaxFreq Fail!SetGpuMinFreq Fail!Input Reader Sta", 0x11, *(void*)(x6));
label_31c36c:
    sub_31c630(sp + 0x40, sp + 0xa0, stack_120);
    sub_356da0(sp + 0x40);
label_31c384:
    x5 = stack_50;
    if (x5 != 0) {
        goto label_31c36c;
    }
    x5 = stack_118;
    x6 = *(void*)(x5 + 0x28);
    x0 = 1;
    while (true) {
label_31c3a4:
        stack_f8 = x6;
        if (((w0 >> 0) & 1) == 0) {
            x6 = *(void*)(x6 + 0x20);
            stack_f8 = x6;
        }
    }
label_31c440:
    x1 = *(void*)(x5 + 0x20);
    if (x1 != 0) {
        sub_323130(sp + 0xa0, x1, xzr);
    }
    x0 = sub_3234b0(stack_d0, xzr, stack_e0);
    stack_e8 = x0;
    while (true) {
        x0 = sub_323240(sp + 0xa0);
        if (x0 != 0) {
            x5 = stack_a0;
            x5 = x0 - x5;
            x6 = stack_e8;
            while (true) {
                if (x6 == 0) {
                    goto label_31c4b4;
                } else {
                    w7 = *(void*)(x6);
                    if (w7 <= w5 /* unsigned */) {
                        w8 = *(void*)(x6 + 4);
                        x7 += x8;
                        if (w5 < w7 /* unsigned */) {
                            break;
                        } else {
                            x6 = *(void*)(x6 + 0x18);
                            continue;
                        }
                        break;
                    } else {
                        x6 = *(void*)(x6 + 16);
                        continue;
                    }
                    break;
                }
                break;
            }
label_31c4b8:
            if (x6 == 0) {
                continue;
            } else {
                x5 = *(void*)(x6 + 8);
                if (x5 == 0) {
                    continue;
                } else {
                    x7 = xzr;
                    *(void*)(x6 + 8) = x7;
                    x7 = x5;
                    x0 += 0xe0;
label_31c538:
                    if (x0 == 0) {
                        x0 = xzr;
                    } else {
                        x8 = *(void*)(x0 + 0x140);
                        if (x5 < x8 /* unsigned */) {
label_31c554:
                            x8 = *(void*)(x0 + 0xf0);
                            if (x5 < x8 /* unsigned */) {
label_31c534:
                                x0 = *(void*)(x0 + 0x248);
                                goto label_31c538;
                            } else {
                                x8 = *(void*)(x0 + 0xf8);
                                if (x5 >= x8 /* unsigned */) {
                                    goto label_31c534;
                                } else {
                                }
                            }
                        } else {
                            x8 = *(void*)(x0 + 0x148);
                            if (x5 >= x8 /* unsigned */) {
                                goto label_31c554;
                            }
                        }
                    }
                    x5 = stack_a0;
                    w6 = *(void*)(x6);
                    x8 = *(void*)(x0 + 0x138);
                    w9 = *(void*)(x7 + 12);
                    x2 = x8 + x9;
                    x7 = *(void*)(x7 + 8);
                    x0 = x5 + x6;
                    if (((w1 >> 0) & 1) == 0) {
                        sub_31d1f0(x0, x7, x2, stack_120, sp + 0xa0);
                        continue;
                    } else {
                        sub_31d340(x0, x7, x2, stack_120, sp + 0xa0);
                        continue;
                    }
                }
            }
        }
    }
    x0 = stack_f0;
    return x0;
    x20 = sp - 0x110;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x27 = *(void*)(x0);
    x6 = x0 + 0x90;
    w7 = *(void*)(x6);
    if (((w7 >> 12) & 1) == 0) {
label_31c5f0:
        sub_365130("", 0x16, *(void*)(x6));
        goto label_31c610;
    }
    w7 = *(void*)(x6);
    x7 &= -0x1001;
    if (w7 > 4 /* unsigned */) {
        if (w7 == 6) {
            x0 = xzr;
            return x0;
        } else {
            if (w7 != 10) {
                if (w7 != 11) {
                    goto label_31c350;
                } else {
                    x0 = xzr;
                    return x0;
                }
            } else {
label_31c1d0:
                if (x28 == x0) {
label_31c5c4:
                    sub_365130("", 0x18);
label_31c5d4:
                    sub_365130("s high bit set illegally/dev/cpuset/system-background/cpus/proc/sys/walt/sched_asymcap_boost/dev/stune/top-app/schedtune...", 0x20, *(void*)(x6));
                    goto label_31c5f0;
                } else {
                    stack_100 = x28;
                    x7 = *(void*)(x0 + 0x68);
                    if (x7 == 0) {
                        x7 = *(void*)(x0 + 0x38);
                    }
                    x8 = *(void*)(x0 + 8);
                    x7 = x8 - x7;
                    x8 = stack_100;
                    x8 = *(void*)(x8 + 0x30);
                    x8 = *(void*)(x8 + 0xd0);
                    x27 = *(void*)(x8);
                    x9 = *(void*)(x8 + 0x35c0);
                    x9 = x7 + x9;
                    *(void*)(x8 + 0x35c0) = x9;
                    x9 = *(void*)(x8 + 0x35c8);
                    x9 += 1;
                    *(void*)(x8 + 0x35c8) = x9;
                    x8 = *(void*)(x0 + 0x68);
                    if (x8 == 0) {
                        w8 = *(void*)(x0 + 0xb4);
                        if (((w8 >> 0) & 1) == 0) {
                            x8 = x0 + 0xb9;
                            w8 = *(void*)(x8);
                            __asm("ubfx x8, x8, #0x0, #0x8");
                            if (w8 == 0) {
                                w6 = *(void*)(x6);
                                x6 &= -0x1001;
                                if (w6 != 4) {
label_31c288:
                                    x2 = 1;
label_31c28c:
                                    stack_118 = x0;
                                    stack_120 = x1;
                                    stack_f0 = x7;
                                    if (((w2 >> 0) & 1) != 0) {
                                        sub_34f600();
                                        x0 = stack_118;
                                        x1 = stack_120;
                                        x7 = stack_f0;
                                    } else {
                                        x6 = 1;
                                        *(void*)(x0 + 0xb3) = w6;
                                    }
                                    x4 = sp + 0xa0;
                                    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
                                    *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
                                    *(void*)(x4 + 0x20)[0] = xzr; *(void*)(x4 + 0x20)[1] = xzr;
                                    *(void*)(x4 + 0x30)[0] = xzr; *(void*)(x4 + 0x30)[1] = xzr;
                                    *(void*)(x4 + 0x40)[0] = xzr; *(void*)(x4 + 0x40)[1] = xzr;
                                    x6 = *(void*)(x0)[0]; x8 = *(void*)(x0)[1];
                                    stack_a0[0] = x6; stack_a0[1] = x8;
                                    x6 = *(void*)(x0 + 0x50);
                                    if (x6 != 0) {
                                        x0 += 0x50;
                                        x2 += 0x342;
                                        sub_31d1f0(x0, 8, x2, x1);
                                        x0 = stack_118;
                                    }
                                    x6 = sp + 0x40;
                                    *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
                                    *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
                                    *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
                                    *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
                                    *(void*)(x6 + 0x40)[0] = xzr; *(void*)(x6 + 0x40)[1] = xzr;
                                    *(void*)(x6 + 0x50)[0] = xzr; *(void*)(x6 + 0x50)[1] = xzr;
                                    x1 = -1;
                                    sub_356850(x6, x1, x1, x1, x0, xzr);
                                    goto label_31c384;
                                } else {
                                    w6 = *(void*)(x0 + 0xb0);
                                    if (x6 >= 0x2f /* unsigned */) {
                                        sub_36bea0(0x2f);
                                        goto label_31c5c4;
                                    } else {
                                        x8 += 0xec0;
                                        w6 = *(void*)(x8 + x6);
                                        if (((w6 >> 0) & 1) == 0) {
                                            goto label_31c288;
                                        } else {
                                            x2 = xzr;
                                        }
                                        goto label_31c28c;
                                    }
                                }
                            } else {
                                x2 = xzr;
                                goto label_31c28c;
                            }
                        } else {
                            x2 = xzr;
                            goto label_31c28c;
                        }
                    } else {
                        x2 = xzr;
                        goto label_31c28c;
                    }
                }
            }
        }
    } else {
        if (w7 == 1) {
            goto label_31c1d0;
        } else {
            if (w7 == 2) {
                goto label_31c5d4;
            } else {
                if (w7 >= 3 /* unsigned */) {
                    goto label_31c1d0;
                } else {
                    goto label_31c1bc;
                }
            }
        }
    }
label_31c39c:
    x6 = stack_f8;
    x0 = xzr;
    goto label_31c3a4;
    x6 = stack_f8;
    if (x6 != 0) {
        x7 = *(void*)(x6 + 0x18);
        if (x7 != 0) {
            x2 += 0x342;
            sub_31d1f0(x6 + 0x18, 8, x2, stack_120, sp + 0xa0);
            x5 = stack_118;
        }
        x6 = stack_f8;
        x7 = *(void*)(x6 + 0x20);
        if (x7 != 0) {
            x2 += 0x342;
            sub_31d1f0(x6 + 0x20, 8, x2, stack_120, sp + 0xa0);
            x5 = stack_118;
        }
        x6 = stack_f8;
        w6 = *(void*)(x6);
        if (((w6 >> 0) & 1) != 0) {
            x2 += 0x342;
            sub_31d1f0(sp + 0xf8, 8, x2, stack_120, sp + 0xa0);
            x5 = stack_118;
        }
        goto label_31c39c;
    }
    goto label_31c440;
label_31c4b4:
    x6 = xzr;
    goto label_31c4b8;
label_31c4e4:
    x1 = *(void*)(x0 + 0x18);
    *(void*)(x0 + 16) = xzr;
    sub_325e60(x0, x1);
    while (true) {
        x0 = stack_d0;
        if (x0 != 0) {
            goto label_31c4e4;
        } else {
            break;
        }
        break;
    }
    x2 = stack_b8;
    if (x2 != 0) {
label_31c524:
        sub_365130("", 0x19);
        goto label_31c534;
    }
    x2 = stack_c8;
    if (x2 != 0) {
        goto label_31c524;
    }
    x2 = stack_c0;
    if (x2 != 0) {
        goto label_31c524;
    }
    x0 = stack_f0;
    return x0;
}

