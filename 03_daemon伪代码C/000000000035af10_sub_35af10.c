// sub_35af10 at 0x35af10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35af10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35b2d4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_35b038:
    x4 = *(void*)(x1 + 0x70);
    *(void*)(x6 + 8) = x4;
    x4 = *(void*)(x1 + 0x78);
    x5 = x3 - 2;
    x5 = xzr - x5;
    __asm("asr x5, x5, #0x3f");
    x5 &= 16;
    x5 = x6 + x5;
    x7 -= 2;
    x0 = xzr;
label_35b294:
    if (x0 < x7) {
        if (x4 != 0) {
label_35b284:
            x8 = *(void*)(x4 + 8);
            *(void*)(x5 + (x0 << 3)) = x8;
            x4 = *(void*)(x4);
            x0 += 1;
            goto label_35b294;
        }
    }
    x4 = x0 + 2;
label_35b250:
    x0 = x4;
label_35b224:
    x2 = x6;
    x4 = x0;
label_35b210:
    x1 = stack_60;
    x6 = x2;
    x5 = x4;
    x2 = stack_88;
label_35b1a0:
    __asm("cset x4, gt");
    x4 = x5 - x4;
    if (x4 > 0) {
        x5 = *(void*)(x1 + 0x98);
        if (x5 == 1) {
            x4 -= 1;
        }
    }
    if (x4 > x3 /* unsigned */) {
        sub_36bea0();
label_35b1ec:
        sub_36bea0();
label_35b1f0:
        x6 = *(void*)(x0 + 8);
        *(void*)(x1 + (x5 << 3)) = x6;
        x0 = *(void*)(x0);
        x5 += 1;
label_35b200:
        if (x5 < x4) {
            if (x0 != 0) {
                goto label_35b1f0;
            }
        }
        x4 = x5 + 1;
        goto label_35b210;
    }
    sub_35b2f0(x2, x6, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    x5 = *(void*)(x28 + 0x30);
    x27 = x5 + 0x2e0;
    x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
    x3 = *(void*)(x5 + 0x2f0);
    if (x1 == 0) {
        x1 = *(void*)(x5 + 0xb8);
    } else {
        x5 = xzr;
    }
    stack_88 = x2;
    stack_48 = x3;
    stack_40 = x7;
    stack_50 = x6;
    stack_60 = x1;
    x8 = *(uint64_t*)0x6e6100;
    if (w8 != 0) {
        if (x1 != 0) {
            x8 = x1 + 0x90;
            w8 = *(void*)(x8);
            if (((w8 >> 12) & 1) == 0) {
                stack_78 = x0;
                stack_3c = w8;
                x0 = sub_35c1e0(x8, *(void*)(x1 + 0xb0), x2, x3, x4, x5);
                x2 = x0 - 2;
                __asm("ubfx x2, x2, #0x0, #0x8");
                if (w2 > 1 /* unsigned */) {
label_35b2b0:
                    w2 = stack_3c;
                    if (x2 < 12 /* unsigned */) {
                        sub_365130("", 0x40);
                    }
                    sub_36bea0();
                    goto label_35b2d4;
                } else {
                    x0 = stack_60;
                    if (x28 != x0) {
                        x5 = stack_58;
                        x6 = *(void*)(x5 + 0xb8);
                        if (x0 != x6) {
                            goto label_35b2b0;
                        } else {
label_35afcc:
                            x0 = stack_78;
                            x1 = stack_60;
                            x2 = stack_88;
                            x3 = stack_48;
                            x6 = stack_50;
                            x7 = stack_40;
                        }
                    } else {
                        x5 = stack_58;
                        goto label_35afcc;
                    }
                }
            }
        }
    }
    if (x1 != 0) {
        if (x5 == 0) {
            x5 = *(void*)(x1 + 0xd0);
        }
    }
    x8 = *(uint64_t*)0x6e60f8;
    if (w8 != 0) {
label_35b10c:
        if (x7 == 0) {
            goto label_35b1ec;
        } else {
            x5 = -1;
            *(void*)(x6) = x5;
            if (x28 == x1) {
                x0 += 1;
                x3 -= 1;
                x4 = xzr - x3;
                __asm("asr x4, x4, #0x3f");
                x4 &= 8;
                x0 = sub_368cd0(x0, x6 + x4, x7 - 1);
                x5 = x0 + 1;
                x1 = stack_60;
                x2 = stack_88;
                x3 = stack_48;
                x6 = stack_50;
            } else {
                if (x1 != 0) {
                    x4 = x3 - 1;
                    x5 = xzr - x4;
                    __asm("asr x5, x5, #0x3f");
                    x5 &= 8;
                    x5 = x0;
                    x0 = sub_357610(x1, x5, x6 + x5, x7 - 1);
                    x5 = x0 + 1;
                    x1 = stack_60;
                    x2 = stack_88;
                    x3 = stack_48;
                    x6 = stack_50;
                } else {
                    x5 = 1;
                }
            }
        }
    } else {
        if (x5 == 0) {
label_35b014:
            if (x7 == 0) {
label_35b2ac:
                sub_36bea0();
                goto label_35b2b0;
            } else {
                *(void*)(x6) = x0;
                if (x28 == x1) {
                    sub_36bef0();
                    x3 = stack_48;
                    x1 = x3 - 1;
                    x1 = xzr - x1;
                    __asm("asr x1, x1, #0x3f");
                    x1 &= 8;
                    x2 = stack_50;
                    x1 = x2 + x1;
                    x4 = stack_40;
                    x4 -= 1;
                    x5 = xzr;
                    goto label_35b200;
                } else {
                    if (x1 == 0) {
                        x0 = 1;
                        goto label_35b224;
                    } else {
                        x4 = *(void*)(x1 + 0x68);
                        if (x4 == 0) {
                            if (x7 <= 1 /* unsigned */) {
label_35b280:
                                sub_36bea0();
                                goto label_35b284;
                            } else {
                                x4 = *(void*)(x1 + 0x40);
                                *(void*)(x6 + 8) = x4;
                                w4 = *(void*)(x1 + 0xdb);
                                if (((w4 >> 0) & 1) == 0) {
                                    x4 = *(void*)(x1 + 0x60);
                                    x5 = x3 - 2;
                                    x5 = xzr - x5;
                                    __asm("asr x5, x5, #0x3f");
                                    x5 &= 16;
                                    x5 = x6 + x5;
                                    x7 -= 2;
                                    x0 = xzr;
                                    while (true) {
                                        if (x0 >= x7) {
                                            break;
                                        } else {
                                            if (x4 != 0) {
                                                x8 = *(void*)(x4 + 8);
                                                *(void*)(x5 + (x0 << 3)) = x8;
                                                x4 = *(void*)(x4);
                                                x0 += 1;
                                                continue;
                                            } else {
                                                break;
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    x4 = x0 + 2;
                                } else {
                                    if (x7 <= 2 /* unsigned */) {
                                        sub_36bea0();
                                        goto label_35b280;
                                    } else {
                                        x4 = *(void*)(x1 + 0x58);
                                        *(void*)(x6 + 16) = x4;
                                        x4 = *(void*)(x1 + 0x60);
                                        x5 = x3 - 3;
                                        x5 = xzr - x5;
                                        __asm("asr x5, x5, #0x3f");
                                        x5 &= 0x18;
                                        x5 += x6;
                                        x7 -= 3;
                                        x0 = xzr;
                                        while (true) {
                                            if (x0 >= x7) {
                                                break;
                                            } else {
                                                if (x4 != 0) {
                                                    x8 = *(void*)(x4 + 8);
                                                    *(void*)(x5 + (x0 << 3)) = x8;
                                                    x4 = *(void*)(x4);
                                                    x0 += 1;
                                                    continue;
                                                } else {
                                                    break;
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        x4 = x0 + 3;
                                    }
                                }
                            }
                            goto label_35b250;
                        } else {
                            if (x7 <= 1 /* unsigned */) {
                                sub_36bea0();
                                goto label_35b2ac;
                            } else {
                                goto label_35b038;
                            }
                        }
                    }
                }
            }
        } else {
            x8 = *(void*)(x5 + 0x148);
            if (w8 > 0) {
                goto label_35b10c;
            } else {
                w5 = *(void*)(x5 + 0x119);
                if (((w5 >> 0) & 1) != 0) {
                    goto label_35b10c;
                } else {
                    goto label_35b014;
                }
            }
        }
    }
    goto label_35b1a0;
}

