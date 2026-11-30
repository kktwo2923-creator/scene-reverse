// sub_32ad80 at 0x32ad80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ad80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
label_32b1e8:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            w4 = stack_21;
            continue;
        }
    }
label_32ae60:
    x8 = *(void*)(x5 + 0x60);
    x6 -= ((uint64_t)x2 >> 22);
    x9 = stack_90;
    x10 = x9 - ((uint64_t)x2 >> 22);
    x6 -= 1;
    x6 = xzr - x6;
    x3 &= ((int64_t)x6 >> 63);
    x0 = x8 + (x3 << 3);
    x3 = x10 - 1;
    w6 = stack_e1;
    if (((w6 >> 0) & 1) != 0) {
        if (x3 != 0) {
            __asm("lsl x1, x3, #0x3");
            sub_36bf00();
            x1 = stack_40;
            x2 = stack_d0;
            x4 = stack_a8;
            x5 = stack_c8;
            x7 = stack_58;
            x9 = stack_90;
        }
    } else {
        x6 = xzr;
label_32b144:
        if (x6 < x3) {
label_32b130:
            x8 = 0x8000040000200;
            *(void*)(x0 + (x6 << 3)) = x8;
            x6 += 1;
            goto label_32b144;
        }
    }
label_32b0d0:
    __asm("lsr x3, x7, #0x23");
    if (x3 >= 0x2000 /* unsigned */) {
label_32b128:
        sub_36bea0(0x2000);
        goto label_32b130;
    }
    x1 = stack_b0;
    x1 = *(void*)(x1 + (x3 << 3));
    x27 = *(void*)(x1);
    __asm("lsr x2, x7, #0xf");
    x2 &= 0xfff80;
    sub_32d6d0(x1 + x2);
    x1 = stack_40;
    x2 = stack_58;
    if (x1 <= ((uint64_t)x2 >> 22) /* unsigned */) {
        sub_36bea0(stack_90);
        goto label_32b128;
    }
    x4 = stack_90;
    x5 = stack_a8;
    *(void*)(x5 + (x4 << 3)) = x0;
label_32b114:
    x4 = stack_c8;
    x7 = stack_d0;
label_32af30:
    x5 = stack_58;
    x0 = 3;
    x1 = 1;
    while (true) {
label_32af44:
        if (((x0 >> 63) & 1) != 0) {
            break;
        } else {
            if (((w1 >> 0) & 1) == 0) {
                break;
            } else {
                stack_60 = x0;
                x6 = x0 + 1;
                x8 += 0xdc0;
                x9 = *(void*)(x8 + (x0 << 3));
                __asm("lsr x10, x7, x9");
                __asm("lsr x11, x5, x9");
                x12 += 0xd80;
                x13 = *(void*)(x12 + (x6 << 3));
                stack_50 = x13;
                x14 += 0xe00;
                x3 = *(void*)(x14 + (x6 << 3));
                stack_48 = x3;
                __asm("csel x6, x11, xzr, lo");
                __asm("csel x9, x10, xzr, lo");
                x6 += 1;
                stack_70 = x6;
                x1 = xzr;
                while (true) {
                    if (x9 >= x6) {
                        goto label_32af40;
                    } else {
                        __asm("lsl x10, x0, #0x3");
                        x10 += (x10 << 1);
                        x11 = x10 + 0x18;
                        x15 = x11 + x4;
                        x15 = *(void*)(x15 + 16);
                        x16 = x9 + 1;
                        __asm("lsl x17, x16, x13");
                        x11 = *(void*)(x4 + x11);
                        __asm("lsl x19, x9, x13");
                        __asm("csel x17, x17, xzr, lo");
                        if (x17 > x15 /* unsigned */) {
                            goto label_32b0b4;
                        } else {
                            __asm("csel x19, x19, xzr, lo");
                            if (x17 < x19 /* unsigned */) {
                                goto label_32b0a8;
                            } else {
                                stack_68 = x9;
                                stack_88 = x16;
                                stack_80 = x10;
                                stack_2f = w1;
                                x4 = x19 - x15;
                                x4 = x19 & ((int64_t)x4 >> 63);
                                sub_32c310(x11 + (x4 << 3), x17 - x19, x15 - x19);
                                x4 = stack_80;
                                x5 = stack_c8;
                                x6 = x4 + x5;
                                x6 = *(void*)(x6 + 8);
                                x4 = *(void*)(x5 + x4);
                                x7 = stack_68;
                                if (x7 >= x6 /* unsigned */) {
                                    goto label_32b0a4;
                                } else {
                                    x6 = *(void*)(x4 + (x7 << 3));
                                    if (x0 == x6) {
                                        w0 = stack_2f;
                                    } else {
                                        *(void*)(x4 + (x7 << 3)) = x0;
                                        x0 = 1;
                                    }
                                    x3 = stack_48;
                                    x4 = x5;
                                    x5 = stack_58;
                                    x6 = stack_70;
                                    x7 = stack_d0;
                                    x8 += 0xdc0;
                                    x12 += 0xd80;
                                    x13 = stack_50;
                                    x14 += 0xe00;
                                    x9 = stack_88;
                                    x1 = x0;
                                    x0 = stack_60;
                                    continue;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
                goto label_32af44;
            }
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_c0 = x30;
    stack_8 = x29;
    stack_c8 = x0;
    stack_d0 = x1;
    x27 = *(void*)(x0);
    x5 = x1 + (x2 << 13);
    x5 -= 1;
    stack_58 = x5;
    __asm("lsr x6, x5, #0x16");
    __asm("lsr x7, x1, #0x16");
    stack_98 = x7;
    if (x6 == ((uint64_t)x1 >> 22)) {
        x2 = *(void*)(x0 + 0x60)[0]; x3 = *(void*)(x0 + 0x60)[1];
        if (x3 <= ((uint64_t)x1 >> 22) /* unsigned */) {
label_32b0cc:
            sub_36bea0();
            goto label_32b0d0;
        } else {
            __asm("lsr x3, x1, #0x23");
            x2 = *(void*)(x2 + (x7 << 3));
            if (x3 >= 0x2000 /* unsigned */) {
label_32b0c4:
                sub_36bea0(0x2000);
                goto label_32b0cc;
            } else {
                stack_30 = x2;
                x2 = x0 + 0x78;
                x2 = *(void*)(x2 + (x3 << 3));
                x27 = *(void*)(x2);
                __asm("lsr x1, x1, #0xf");
                x1 &= 0xfff80;
                x0 = sub_32d6d0(x2 + x1);
                x1 = stack_30;
                if (x0 == x1) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x4 = stack_c8;
                    x5 = *(void*)(x4 + 0x60)[0]; x6 = *(void*)(x4 + 0x60)[1];
                    x7 = stack_d0;
                    if (x6 <= ((uint64_t)x7 >> 22) /* unsigned */) {
label_32b0bc:
                        sub_36bea0(stack_98);
                        goto label_32b0c4;
                    } else {
                        x6 = stack_98;
                        *(void*)(x5 + (x6 << 3)) = x0;
                    }
                    goto label_32af30;
                }
            }
        }
    } else {
        if (((w3 >> 0) & 1) != 0) {
            x2 = *(void*)(x0 + 0x60)[0]; x3 = *(void*)(x0 + 0x60)[1];
            __asm("lsr x8, x1, #0x23");
            if (x8 >= 0x2000 /* unsigned */) {
label_32b168:
                sub_36bea0(0x2000);
label_32b170:
                x4 = stack_a0;
                *(void*)(x4 + (x1 << 3)) = x0;
                x7 = x1 + 1;
                x0 = stack_c8;
                x1 = stack_d0;
                x5 = stack_58;
                x6 = x2;
label_32b18c:
                if (x7 > ((uint64_t)x5 >> 22) /* unsigned */) {
                    x2 = x5;
                    goto label_32b114;
                } else {
                    __asm("lsr x2, x7, #0xd");
                    if (x2 >= 0x2000 /* unsigned */) {
label_32b1dc:
                        sub_36bea0(0x2000);
                        goto label_32b1e8;
                    } else {
                        stack_78 = x7;
                        x1 = x0 + 0x78;
                        x1 = *(void*)(x1 + (x2 << 3));
                        x27 = *(void*)(x1);
                        x2 = x7 & 0x1fff;
                        sub_32d6d0(x1 + (x2 << 7));
                        x1 = stack_78;
                        x2 = stack_38;
                        if (x1 < x2 /* unsigned */) {
                            goto label_32b170;
                        } else {
                            sub_36bea0();
                            goto label_32b1dc;
                        }
                    }
                }
            } else {
                stack_a8 = x2;
                x2 = x0 + 0x78;
                stack_b0 = x2;
                x2 = *(void*)(x2 + (x8 << 3));
                x27 = *(void*)(x2);
                __asm("lsr x1, x1, #0xf");
                x1 &= 0xfff80;
                sub_32d6d0(x2 + x1, x1, x2, x3, w4, x5, x6);
                x1 = stack_40;
                x2 = stack_d0;
                if (x1 <= ((uint64_t)x2 >> 22) /* unsigned */) {
label_32b160:
                    sub_36bea0(stack_98);
                    goto label_32b168;
                } else {
                    x3 = stack_98;
                    x4 = stack_a8;
                    *(void*)(x4 + (x3 << 3)) = x0;
                    x5 = stack_c8;
                    x6 = *(void*)(x5 + 0x70);
                    x7 = stack_58;
                    if (x6 < ((uint64_t)x7 >> 22) /* unsigned */) {
label_32b158:
                        sub_36bea0(stack_90);
                        goto label_32b160;
                    } else {
                        x3 += 1;
                        if (x3 > ((uint64_t)x7 >> 22) /* unsigned */) {
                            sub_36bea0(stack_90);
                            goto label_32b158;
                        } else {
                            goto label_32ae60;
                        }
                    }
                }
            }
        } else {
            x4 = *(void*)(x0 + 0x60)[0]; x6 = *(void*)(x0 + 0x60)[1];
            stack_38 = x6;
            stack_a0 = x4;
            goto label_32b18c;
        }
    }
label_32af40:
    x0 -= 1;
    goto label_32af44;
label_32b0a4:
    sub_36bea0();
label_32b0a8:
    sub_36bea0(x19, x17);
label_32b0b4:
    sub_36bea0(x17);
    goto label_32b0bc;
}

