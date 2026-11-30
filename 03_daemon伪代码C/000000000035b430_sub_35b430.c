// sub_35b430 at 0x35b430, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35b430()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_35b86c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            continue;
        }
    }
label_35b78c:
    x4 = xzr;
    while (true) {
        if (x4 >= 4) {
            break;
        } else {
            x8 = x12 + (x4 << 3);
            x8 = *(void*)(x8);
            if (x8 != 0) {
                stack_50 = x4;
                sub_35b430(x8, x0, x1, x2, x3, stack_c0, stack_c8, stack_d0);
                x4 = stack_50;
                x12 = stack_98;
            }
            x4 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    stack_a0 = x1;
    stack_c0 = x5;
    x8 = *(void*)(x0 + 0x30)[0]; x9 = *(void*)(x0 + 0x30)[1];
    if (x9 == 0) {
label_35b864:
        sub_36bea0();
        goto label_35b86c;
    }
    __asm("lsr x10, x9, #0x3");
    x11 = 8;
    __asm("umulh x11, x11, x10");
    if (x11 != 0) {
label_35b860:
        sub_35e990();
        goto label_35b864;
    }
    x11 = x8;
    x9 &= -8;
    x8 = xzr - x8;
    if (x8 < x9 /* unsigned */) {
        goto label_35b860;
    }
    stack_98 = x0;
    stack_c0 = x5;
    stack_70 = x3;
    stack_68 = x2;
    stack_80 = x1;
    stack_d0 = x7;
    stack_c8 = x6;
    stack_60 = x4;
    x4 = x10;
    x0 = sub_35bba0(x5, x6, x7, x11, x4, x4);
    x3 = stack_d0;
    if (x0 > x3 /* unsigned */) {
label_35b85c:
        sub_36bea0();
        goto label_35b860;
    }
    x0 = sub_35b8a0(stack_68, stack_c0, x0);
    stack_58 = x1;
    stack_78 = x0;
    __asm("lsl x4, x1, #0x3");
    x4 += (x4 << 2);
    x4 += 0x16;
    sub_357cc0(stack_80, stack_68, stack_70, stack_60);
    if (((w4 >> 0) & 1) != 0) {
        x8 = *(void*)(x3 + 16);
        x9 = 0xffe0;
        if (x8 >= x9 /* unsigned */) {
label_35b854:
            sub_36bea0(0xffe0);
            goto label_35b85c;
        } else {
            x9 = x3 + 0x20;
            x10 = 2;
            *(void*)(x9 + x8) = w10;
            x8 = *(void*)(x3 + 16);
            x8 += 1;
            *(void*)(x3 + 16) = x8;
        }
    }
    x8 = *(void*)(x3 + 16);
    x9 = 0xffe0;
    if (x8 >= x9 /* unsigned */) {
label_35b84c:
        sub_36bea0(0xffe0);
        goto label_35b854;
    }
    x10 = x3 + 0x20;
    x11 = 3;
    *(void*)(x10 + x8) = w11;
    x8 = *(void*)(x3 + 16);
    x11 = x8 + 1;
    *(void*)(x3 + 16) = x11;
    x12 = x8 + 11;
    if (x12 > x9 /* unsigned */) {
label_35b844:
        sub_36bea0(0xffe0);
        goto label_35b84c;
    }
    if (x12 < x11 /* unsigned */) {
label_35b840:
        sub_36bea0();
        goto label_35b844;
    }
    x12 = stack_98;
    x13 = *(void*)(x12 + 0x28);
    x14 = x11 + x10;
    x4 = xzr;
    while (true) {
        if (x4 >= 10) {
            break;
        } else {
            if (x13 >= 0x80 /* unsigned */) {
                x15 = x13 | -0x80;
                *(void*)(x14 + x4) = w15;
                x4 += 1;
                __asm("lsr x13, x13, #0x7");
                continue;
            } else {
                goto label_35b5a4;
            }
            break;
        }
        break;
    }
label_35b5b0:
    *(void*)(x3 + 16) = x11;
    x8 = x11 + 10;
    if (x8 > x9 /* unsigned */) {
label_35b838:
        sub_36bea0(0xffe0);
        goto label_35b840;
    }
    if (x11 > x8 /* unsigned */) {
label_35b834:
        sub_36bea0();
        goto label_35b838;
    }
    x8 = x11 + x10;
    x13 = stack_58;
    x4 = x13;
    x5 = xzr;
    while (true) {
        if (x5 >= 10) {
            break;
        } else {
            if (x13 >= 0x80 /* unsigned */) {
                x14 = x13 | -0x80;
                *(void*)(x8 + x5) = w14;
                x5 += 1;
                __asm("lsr x13, x13, #0x7");
                continue;
            } else {
                goto label_35b600;
            }
            break;
        }
        break;
    }
label_35b60c:
    *(void*)(x3 + 16) = x11;
    x8 = stack_78;
    x5 = xzr;
    while (true) {
        if (x4 <= x5) {
            break;
        } else {
            x11 = *(void*)(x8)[0]; x13 = *(void*)(x8)[1];
            x14 = *(void*)(x8 + 16)[0]; x15 = *(void*)(x8 + 16)[1];
            x16 = *(void*)(x3 + 16);
            x17 = x16 + 10;
            if (x17 > x9 /* unsigned */) {
                goto label_35b828;
            } else {
                if (x16 > x17 /* unsigned */) {
                    goto label_35b81c;
                } else {
                    x17 = x16 + x10;
                    x6 = xzr;
                    while (true) {
                        if (x6 >= 10) {
                            break;
                        } else {
                            if (x11 >= 0x80 /* unsigned */) {
                                x19 = x11 | -0x80;
                                *(void*)(x17 + x6) = w19;
                                x6 += 1;
                                __asm("lsr x11, x11, #0x7");
                                continue;
                            } else {
                                goto label_35b680;
                            }
                            break;
                        }
                        break;
                    }
label_35b68c:
                    *(void*)(x3 + 16) = x16;
                    x11 = x16 + 10;
                    if (x11 > x9 /* unsigned */) {
                        goto label_35b814;
                    } else {
                        if (x16 > x11 /* unsigned */) {
                            goto label_35b80c;
                        } else {
                            x11 = x16 + x10;
                            x6 = xzr;
                            while (true) {
                                if (x6 >= 10) {
                                    break;
                                } else {
                                    if (x13 >= 0x80 /* unsigned */) {
                                        x17 = x13 | -0x80;
                                        *(void*)(x11 + x6) = w17;
                                        x6 += 1;
                                        __asm("lsr x13, x13, #0x7");
                                        continue;
                                    } else {
                                        goto label_35b6d4;
                                    }
                                    break;
                                }
                                break;
                            }
label_35b6e0:
                            *(void*)(x3 + 16) = x16;
                            x11 = x16 + 10;
                            if (x11 > x9 /* unsigned */) {
                                goto label_35b804;
                            } else {
                                if (x16 > x11 /* unsigned */) {
                                    goto label_35b7fc;
                                } else {
                                    x11 = x16 + x10;
                                    x6 = xzr;
                                    while (true) {
                                        if (x6 >= 10) {
                                            break;
                                        } else {
                                            if (x14 >= 0x80 /* unsigned */) {
                                                x13 = x14 | -0x80;
                                                *(void*)(x11 + x6) = w13;
                                                x6 += 1;
                                                __asm("lsr x14, x14, #0x7");
                                                continue;
                                            } else {
                                                goto label_35b728;
                                            }
                                            break;
                                        }
                                        break;
                                    }
label_35b734:
                                    *(void*)(x3 + 16) = x16;
                                    x11 = x16 + 10;
                                    if (x11 > x9 /* unsigned */) {
                                        goto label_35b7f4;
                                    } else {
                                        if (x16 > x11 /* unsigned */) {
                                            goto label_35b7ec;
                                        } else {
                                            x11 = x16 + x10;
                                            x6 = xzr;
                                            while (true) {
                                                if (x6 >= 10) {
                                                    break;
                                                } else {
                                                    if (x15 >= 0x80 /* unsigned */) {
                                                        x13 = x15 | -0x80;
                                                        *(void*)(x11 + x6) = w13;
                                                        x6 += 1;
                                                        __asm("lsr x15, x15, #0x7");
                                                        continue;
                                                    } else {
                                                        goto label_35b77c;
                                                    }
                                                    break;
                                                }
                                                break;
                                            }
label_35b61c:
                                            *(void*)(x3 + 16) = x16;
                                            x8 += 0x20;
                                            x5 += 1;
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        break;
    }
    goto label_35b78c;
label_35b5a4:
    *(void*)(x14 + x4) = w13;
    x8 = x4 + x8;
    x11 = x8 + 2;
    goto label_35b5b0;
label_35b600:
    *(void*)(x8 + x5) = w13;
    x8 = x5 + x11;
    x11 = x8 + 1;
    goto label_35b60c;
label_35b680:
    *(void*)(x17 + x6) = w11;
    x11 = x6 + x16;
    x16 = x11 + 1;
    goto label_35b68c;
label_35b6d4:
    *(void*)(x11 + x6) = w13;
    x11 = x6 + x16;
    x16 = x11 + 1;
    goto label_35b6e0;
label_35b728:
    *(void*)(x11 + x6) = w14;
    x11 = x6 + x16;
    x16 = x11 + 1;
    goto label_35b734;
label_35b77c:
    *(void*)(x11 + x6) = w15;
    x11 = x6 + x16;
    x16 = x11 + 1;
    goto label_35b61c;
label_35b7ec:
    sub_36bea0(x16);
label_35b7f4:
    sub_36bea0(0xffe0);
label_35b7fc:
    sub_36bea0(x16);
label_35b804:
    sub_36bea0(0xffe0);
label_35b80c:
    sub_36bea0(x16);
label_35b814:
    sub_36bea0(0xffe0);
label_35b81c:
    sub_36bea0(x16, x17);
label_35b828:
    sub_36bea0(x17, 0xffe0);
    goto label_35b834;
}

