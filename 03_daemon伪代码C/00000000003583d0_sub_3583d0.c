// sub_3583d0 at 0x3583d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3583d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x430;
        if (x17 <= x16 /* unsigned */) {
label_35888c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = x6 ^ 1;
    return x0;
    x20 = sp - 0x4b0;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_4b8 = x0;
    x2 = sp + 0x60;
    x3 = 16;
    while (true) {
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        x3 -= 1;
        if (x3 == 0) break;
    }
    x2 = x0 & 1;
    stack_490 = x2;
    x3 += 0x360;
    sub_3467c0(*(void*)(x3 + (x2 << 3)), 1);
    stack_3f = w6;
    while (true) {
        if (x1 == 0) {
            break;
        } else {
            if (x1 < 4) {
                break;
            } else {
                x7 = *(void*)(x0);
                if (x1 < x7 /* unsigned */) {
                    break;
                } else {
                    if (x7 < 4 /* unsigned */) {
                        break;
                    } else {
                        if (x3 == 0) {
                            if (x4 == 0) {
                                break;
                            } else {
label_35847c:
                                x8 = *(void*)(x0 + 8)[0]; x9 = *(void*)(x0 + 8)[1];
                                __asm("lsr x10, x9, #0x1");
                                x11 = x9 & 1;
                                x11 = -1;
                                __asm("csel x10, x10, x11, ne");
                                if (x1 <= 4 /* unsigned */) {
                                    goto label_358884;
                                } else {
                                    if (x7 < 5 /* unsigned */) {
                                        goto label_358880;
                                    } else {
                                        x12 = x2 - 5;
                                        x12 = xzr - x12;
                                        __asm("asr x12, x12, #0x3f");
                                        x13 = 0x28;
                                        x12 &= x13;
                                        x13 = *(void*)(x0 + 0x18);
                                        x14 = *(void*)(x0 + 0x20);
                                        x12 = x0 + x12;
                                        if (x7 != 6) {
label_3584e0:
                                            x9 = xzr;
                                        } else {
                                            if (x9 != 0) {
                                                goto label_3584e0;
                                            } else {
                                                if (x13 != 0) {
                                                    goto label_3584e0;
                                                } else {
                                                    __asm("cset x9, eq");
                                                }
                                            }
                                        }
                                        x15 = x7 - x2;
                                        x15 = x7 & ((int64_t)x15 >> 63);
                                        x5 -= 1;
                                        x16 = xzr - x5;
                                        __asm("asr x16, x16, #0x3f");
                                        x16 &= 8;
                                        x17 = x2 - x7;
                                        x15 = x0 + (x15 << 3);
                                        x19 = x1 - x7;
                                        x16 = x3 + x16;
                                        if (((w9 >> 0) & 1) != 0) {
label_358438:
                                            x4 -= 1;
                                            x0 = x15;
                                            x1 = x19;
                                            x2 = x17;
                                            x3 = x16;
                                            continue;
                                        } else {
                                            stack_40 = x8;
                                            stack_470 = x13;
                                            stack_468 = x14;
                                            stack_478 = x19;
                                            stack_480 = x17;
                                            stack_4a0 = x15;
                                            stack_50 = x5;
                                            stack_498 = x16;
                                            stack_48 = x4;
                                            stack_58 = x10;
                                            x9 = -1;
                                            stack_60 = x9;
                                            x7 -= 5;
                                            x0 = 1;
                                            while (true) {
                                                stack_460 = x0;
                                                if (x0 >= 0x80) {
                                                    break;
                                                } else {
                                                    x20 = x0 - 1;
                                                    if (x20 < x7) {
                                                        x20 = *(void*)(x12 + (x20 << 3));
                                                        x21 = sp + 0x60;
                                                        *(void*)(x21 + (x0 << 3)) = x20;
                                                        x0 += 1;
                                                        continue;
                                                    } else {
                                                        break;
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
                                            x5 = stack_490;
                                            x6 += 0x398;
                                            sub_357cc0(xzr, stack_4b8, xzr, *(void*)(x6 + (x5 << 3)), 0x34);
                                            x2 = stack_460;
                                            if (((w4 >> 0) & 1) == 0) {
label_3585d4:
                                                if (/* Above */ flags) {
                                                    goto label_358870;
                                                } else {
                                                    stack_488 = x3;
                                                    x4 = stack_490;
                                                    x4 = 0x130;
                                                    __asm("csel x4, x4, xzr, ne");
                                                    x5 += 0xc20;
                                                    sub_35b2f0(x5 + x4, sp + 0x60, x2, 0x80);
                                                    x4 = stack_488;
                                                    x5 = *(void*)(x4 + 16);
                                                    x6 = 0xffe0;
                                                    if (x5 >= x6 /* unsigned */) {
                                                        goto label_358868;
                                                    } else {
                                                        x7 = x4 + 0x20;
                                                        x8 = 7;
                                                        *(void*)(x7 + x5) = w8;
                                                        x5 = *(void*)(x4 + 16);
                                                        x8 = x5 + 1;
                                                        *(void*)(x4 + 16) = x8;
                                                        x9 = x5 + 11;
                                                        if (x9 > x6 /* unsigned */) {
                                                            goto label_358860;
                                                        } else {
                                                            if (x9 < x8 /* unsigned */) {
                                                                goto label_35885c;
                                                            } else {
                                                                x9 = x8 + x7;
                                                                x10 = stack_40;
                                                                x1 = xzr;
                                                                while (true) {
                                                                    if (x1 >= 10) {
                                                                        break;
                                                                    } else {
                                                                        if (x10 >= 0x80 /* unsigned */) {
                                                                            x11 = x10 | -0x80;
                                                                            *(void*)(x9 + x1) = w11;
                                                                            x1 += 1;
                                                                            __asm("lsr x10, x10, #0x7");
                                                                            continue;
                                                                        } else {
                                                                            goto label_35867c;
                                                                        }
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
label_358688:
                                                                *(void*)(x4 + 16) = x8;
                                                                x5 = x8 + 10;
                                                                if (x5 > x6 /* unsigned */) {
                                                                    goto label_358854;
                                                                } else {
                                                                    if (x8 > x5 /* unsigned */) {
                                                                        goto label_358850;
                                                                    } else {
                                                                        x5 = x8 + x7;
                                                                        x14 = stack_468;
                                                                        x1 = xzr;
                                                                        while (true) {
                                                                            if (x1 >= 10) {
                                                                                break;
                                                                            } else {
                                                                                if (x14 >= 0x80 /* unsigned */) {
                                                                                    x9 = x14 | -0x80;
                                                                                    *(void*)(x5 + x1) = w9;
                                                                                    x1 += 1;
                                                                                    __asm("lsr x14, x14, #0x7");
                                                                                    continue;
                                                                                } else {
                                                                                    goto label_3586d4;
                                                                                }
                                                                                break;
                                                                            }
                                                                            break;
                                                                        }
label_3586e0:
                                                                        *(void*)(x4 + 16) = x8;
                                                                        x5 = x8 + 10;
                                                                        if (x5 > x6 /* unsigned */) {
                                                                            goto label_358848;
                                                                        } else {
                                                                            if (x8 > x5 /* unsigned */) {
                                                                                goto label_358844;
                                                                            } else {
                                                                                x5 = x8 + x7;
                                                                                x10 = stack_58;
                                                                                x1 = xzr;
                                                                                while (true) {
                                                                                    if (x1 >= 10) {
                                                                                        break;
                                                                                    } else {
                                                                                        if (x10 >= 0x80 /* unsigned */) {
                                                                                            x9 = x10 | -0x80;
                                                                                            *(void*)(x5 + x1) = w9;
                                                                                            x1 += 1;
                                                                                            __asm("lsr x10, x10, #0x7");
                                                                                            continue;
                                                                                        } else {
                                                                                            goto label_35872c;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
label_358738:
                                                                                *(void*)(x4 + 16) = x8;
                                                                                x5 = x8 + 10;
                                                                                if (x5 > x6 /* unsigned */) {
                                                                                    goto label_35883c;
                                                                                } else {
                                                                                    if (x8 > x5 /* unsigned */) {
                                                                                        goto label_358838;
                                                                                    } else {
                                                                                        x5 = x8 + x7;
                                                                                        x13 = stack_470;
                                                                                        x1 = xzr;
                                                                                        while (true) {
                                                                                            if (x1 >= 10) {
                                                                                                break;
                                                                                            } else {
                                                                                                if (x13 >= 0x80 /* unsigned */) {
                                                                                                    x9 = x13 | -0x80;
                                                                                                    *(void*)(x5 + x1) = w9;
                                                                                                    x1 += 1;
                                                                                                    __asm("lsr x13, x13, #0x7");
                                                                                                    continue;
                                                                                                } else {
                                                                                                    goto label_358784;
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        }
label_358790:
                                                                                        *(void*)(x4 + 16) = x8;
                                                                                        x5 = x8 + 10;
                                                                                        if (x5 > x6 /* unsigned */) {
                                                                                            goto label_358830;
                                                                                        } else {
                                                                                            if (x8 > x5 /* unsigned */) {
                                                                                                goto label_35882c;
                                                                                            } else {
                                                                                                x5 = x8 + x7;
                                                                                                x1 = xzr;
                                                                                                while (true) {
                                                                                                    if (x1 >= 10) {
                                                                                                        break;
                                                                                                    } else {
                                                                                                        if (x0 >= 0x80 /* unsigned */) {
                                                                                                            x6 = x0 | -0x80;
                                                                                                            *(void*)(x5 + x1) = w6;
                                                                                                            x1 += 1;
                                                                                                            __asm("lsr x0, x0, #0x7");
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            goto label_3587d8;
                                                                                                        }
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                }
label_3587e4:
                                                                                                *(void*)(x4 + 16) = x8;
                                                                                                x5 = stack_490;
                                                                                                x6 += 0x398;
                                                                                                *(void*)(x6 + (x5 << 3)) = x4;
                                                                                                x4 = stack_48;
                                                                                                x5 = stack_50;
                                                                                                w6 = stack_3f;
                                                                                                x11 = -1;
                                                                                                x15 = stack_4a0;
                                                                                                x16 = stack_498;
                                                                                                x17 = stack_480;
                                                                                                x19 = stack_478;
                                                                                                goto label_358438;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                x4 = *(void*)(x3 + 16);
                                                x5 = 0xffe0;
                                                if (x4 >= x5 /* unsigned */) {
                                                    goto label_358878;
                                                } else {
                                                    x5 = x3 + 0x20;
                                                    x6 = 6;
                                                    *(void*)(x5 + x4) = w6;
                                                    x4 = *(void*)(x3 + 16);
                                                    x4 += 1;
                                                    *(void*)(x3 + 16) = x4;
                                                    goto label_3585d4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        } else {
                            if (x4 != 0) {
                                goto label_35847c;
                            } else {
                                goto label_358474;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
                break;
            }
            break;
        }
        break;
    }
    x0 = x6 ^ 1;
    return x0;
label_35867c:
    *(void*)(x9 + x1) = w10;
    x5 = x1 + x5;
    x8 = x5 + 2;
    goto label_358688;
label_3586d4:
    *(void*)(x5 + x1) = w14;
    x5 = x1 + x8;
    x8 = x5 + 1;
    goto label_3586e0;
label_35872c:
    *(void*)(x5 + x1) = w10;
    x5 = x1 + x8;
    x8 = x5 + 1;
    goto label_358738;
label_358784:
    *(void*)(x5 + x1) = w13;
    x5 = x1 + x8;
    x8 = x5 + 1;
    goto label_358790;
label_3587d8:
    *(void*)(x5 + x1) = w0;
    x5 = x1 + x8;
    x8 = x5 + 1;
    goto label_3587e4;
label_35882c:
    sub_36bea0();
label_358830:
    sub_36bea0(0xffe0);
label_358838:
    sub_36bea0();
label_35883c:
    sub_36bea0(0xffe0);
label_358844:
    sub_36bea0();
label_358848:
    sub_36bea0(0xffe0);
label_358850:
    sub_36bea0();
label_358854:
    sub_36bea0(0xffe0);
label_35885c:
    sub_36bea0();
label_358860:
    sub_36bea0(0xffe0);
label_358868:
    sub_36bea0(0xffe0);
label_358870:
    sub_36bea0(0x80);
label_358878:
    sub_36bea0(0xffe0);
label_358880:
    sub_36bea0();
label_358884:
    sub_36bea0();
    goto label_35888c;
}

