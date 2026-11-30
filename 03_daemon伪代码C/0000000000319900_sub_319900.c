// sub_319900 at 0x319900, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319900()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319b1c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_31997c:
    x3 = 0x30;
    *(void*)(x0) = w3;
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    x4 = 0x989680;
    if (x3 < x4 /* unsigned */) {
        __asm("lsr x3, x3, #0x1");
        x4 = -0x7ced916872b020c4;
        __asm("umulh x3, x4, x3");
        __asm("lsr x3, x3, #0x8");
        if (x3 == 0) {
            if (x1 == 0) {
                sub_36bea0();
label_319998:
                x5 = -0x3333333333333333;
                __asm("umulh x5, x3, x5");
                __asm("lsr x3, x5, #0x3");
                x4 -= 1;
label_3199ac:
                if (x3 >= 0x64 /* unsigned */) {
                    goto label_319998;
                }
                x4 = x1 - x4;
                x5 = x1 - 1;
                x4 -= 1;
                while (true) {
                    if (x3 >= 10 /* unsigned */) {
label_3199dc:
                        x6 = -0x3333333333333333;
                        __asm("umulh x6, x3, x6");
                        __asm("lsr x6, x6, #0x3");
                        x7 = x6 + x6;
                        x7 += (x7 << 2);
                        x3 -= x7;
                        if (x1 <= x5 /* unsigned */) {
                            goto label_319a70;
                        } else {
                            x3 += 0x30;
                            *(void*)(x0 + x5) = w3;
                            x3 = x5 - 1;
                            if (x3 != x4) {
                                x7 = 0x2e;
label_3199c4:
                                x5 = x3;
                                x3 = x6;
                                continue;
                            } else {
                                if (x1 <= x3 /* unsigned */) {
                                    goto label_319a6c;
                                } else {
                                    x7 = 0x2e;
                                    *(void*)(x0 + x3) = w7;
                                    x3 = x5 - 2;
                                    goto label_3199c4;
                                }
                            }
                        }
                    } else {
                        if (x5 < x4) {
                            break;
                        } else {
                            goto label_3199dc;
                        }
                    }
                }
                if (x1 <= x5 /* unsigned */) {
                    sub_36bea0();
label_319a6c:
                    sub_36bea0();
label_319a70:
                    sub_36bea0();
label_319a74:
                    x4 = x3;
                    x3 = x6;
label_319a7c:
                    if (x3 >= 10 /* unsigned */) {
label_319a8c:
                        x6 = -0x3333333333333333;
                        __asm("umulh x6, x3, x6");
                        __asm("lsr x6, x6, #0x3");
                        x7 = x6 + x6;
                        x7 += (x7 << 2);
                        x3 -= x7;
                        if (x1 <= x4 /* unsigned */) {
label_319b14:
                            sub_36bea0();
                            goto label_319b1c;
                        } else {
                            x3 += 0x30;
                            *(void*)(x0 + x4) = w3;
                            x3 = x4 - 1;
                            if (x3 != x5) {
                                x7 = 0x2e;
                                goto label_319a74;
                            } else {
                                if (x1 <= x3 /* unsigned */) {
label_319b10:
                                    sub_36bea0();
                                    goto label_319b14;
                                } else {
                                    x7 = 0x2e;
                                    *(void*)(x0 + x3) = w7;
                                    x3 = x4 - 2;
                                    goto label_319a74;
                                }
                            }
                        }
                    } else {
                        if (x4 < x5) {
                            if (x1 <= x4 /* unsigned */) {
                                sub_36bea0();
                                goto label_319b10;
                            } else {
                                x3 += 0x30;
                                *(void*)(x0 + x4) = w3;
                                x2 -= x4;
                                x0 = x4 + x0;
                                x1 -= x4;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        } else {
                            goto label_319a8c;
                        }
                    }
                } else {
                    x3 += 0x30;
                    *(void*)(x0 + x5) = w3;
                    x3 = x2 - x5;
                    x4 = x5 - x2;
                    x4 = x5 & ((int64_t)x4 >> 63);
                    x0 = x4 + x0;
                    x1 -= x5;
                    x2 = x3;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                goto label_31997c;
            }
        } else {
            x4 = 3;
            goto label_3199ac;
        }
    } else {
        x4 = -0x79c842fa5093964a;
        __asm("umulh x3, x4, x3");
        __asm("lsr x3, x3, #0x13");
        x4 = x1 - 1;
        x5 = x4;
        goto label_319a7c;
    }
}

