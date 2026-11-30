// sub_356a80 at 0x356a80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356a80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_11;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    x5 = *(void*)(x0)[0]; x6 = *(void*)(x0)[1];
    w7 = *(void*)(x5 + 16);
    if (w7 == 0) {
        sub_356fe0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_78 = x0;
        w8 = *(void*)(x5 + 0x29);
        w9 = *(void*)(x5 + 0x28);
        x10 = x8 & -3;
        __asm("csel x8, x10, x8, eq");
        x10 = x8 & -3;
        __asm("csel x8, x10, x8, ne");
        x10 = *(void*)(x0 + 0x30);
        if (x10 == 0) {
            stack_80 = w1;
            w10 = *(void*)(x0 + 0x59);
            if (((w10 >> 3) & 1) != 0) {
                x10 = *(void*)(x0 + 0x48);
                x11 = *(void*)(x10 + 0x30);
                x12 = *(void*)(x11);
                if (x10 == x12) {
                    x12 = *(void*)(x11 + 0xb8);
                    if (x12 != 0) {
                        x13 = *(void*)(x12 + 0x30);
                        if (x13 == x11) {
                            if (w9 == 13) {
                                stack_58 = x12;
                                x1 = x12;
                                *(void*)(x0 + 0x48) = x12;
                                x1 = *(void*)(x1 + 0x40);
                                *(void*)(x0 + 16) = x1;
                                x0 = sub_367bd0(x1);
                                x2 = stack_78;
                                *(void*)(x2)[0] = x0; *(void*)(x2)[1] = x1;
                                x3 = stack_58;
                                x4 = *(void*)(x3 + 0x58);
                                w8 = *(void*)(x0 + 0x29);
                                *(void*)(x2 + 0x20) = x4;
                                x4 = *(void*)(x3 + 0x38);
                                *(void*)(x2 + 0x28) = x4;
                                x3 = *(void*)(x3 + 0x150);
                                x3 -= 1;
                                *(void*)(x2 + 0x50) = x3;
                                x5 = x0;
                                x6 = x1;
                                x0 = x2;
                                w1 = stack_80;
                            } else {
                                if (w9 == 0x15) {
                                    stack_60 = x10;
                                    stack_50 = x6;
                                    stack_48 = x5;
                                    stack_37 = w8;
                                    x0 = sub_352240(x5, x6, x7, *(void*)(x0 + 16), 1);
                                    if (w0 != 0) {
                                        x7 = stack_60;
                                        x7 = *(void*)(x7 + 0x30);
                                        x7 = *(void*)(x7 + 0xb8);
                                        x9 = x7;
                                        x10 = stack_78;
                                        *(void*)(x10 + 0x48) = x7;
                                        x7 = *(void*)(x9 + 0x38);
                                        *(void*)(x10 + 0x28) = x7;
                                        x7 = *(void*)(x9 + 0x150);
                                        x7 -= 1;
                                        *(void*)(x10 + 0x50) = x7;
                                        w7 = stack_37;
                                        x8 = x7 & -3;
                                        x0 = x10;
                                        w1 = stack_80;
                                        x5 = stack_48;
                                        x6 = stack_50;
                                    } else {
                                        w7 = stack_37;
                                        x8 = x7 & -3;
                                        x0 = stack_78;
                                        w1 = stack_80;
                                        x5 = stack_48;
                                        x6 = stack_50;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            stack_38 = x6;
            stack_40 = x5;
            stack_37 = w8;
            x0 = sub_352240(x5, x6, *(void*)(x5 + 16), *(void*)(x0 + 16), 1);
            x5 = stack_78;
            x6 = *(void*)(x5 + 0x28);
            __asm("sxtw x7, w0");
            x6 = x7 + x6;
            *(void*)(x5 + 0x30) = x6;
            x0 = x5;
            w1 = stack_80;
            w8 = stack_37;
            x5 = stack_40;
            x6 = stack_38;
        }
        if (((w8 >> 0) & 1) == 0) {
            if (((w8 >> 1) & 1) == 0) {
label_356c88:
                if (((w1 >> 0) & 1) == 0) {
label_356c98:
                    x2 = *(void*)(x0 + 0x20);
                    if (x2 == 0) {
label_356ca0:
                        x2 = *(void*)(x0 + 0x28);
                        x2 = *(void*)(x2);
                        *(void*)(x0 + 0x20) = x2;
                    }
                } else {
                    x2 = *(void*)(x0 + 0x28)[0]; x3 = *(void*)(x0 + 0x28)[1];
                    if (x3 > x2 /* unsigned */) {
                        goto label_356ca0;
                    } else {
                        goto label_356c98;
                    }
                }
            } else {
                if (((w1 >> 0) & 1) == 0) {
label_356c70:
                    w2 = *(void*)(x0 + 0x59);
                    if ((w2 & 3) == 0) {
                        if (((w1 >> 0) & 1) == 0) {
                            if (x5 != 0) {
label_356d64:
                                sub_352000(x6, *(void*)(x5 + 4));
label_356d54:
                                sub_365130("", 9);
                                goto label_356d64;
                            } else {
                                goto label_356d54;
                            }
                        }
                    }
                    *(void*)(x0 + 0x20) = xzr;
                } else {
                    w2 = *(void*)(x0 + 0x59);
                    if ((w2 & 3) == 0) {
                        goto label_356c88;
                    } else {
                        goto label_356c70;
                    }
                }
            }
        } else {
            *(void*)(x0 + 0x20) = xzr;
        }
        x2 = *(void*)(x0 + 0x30);
        *(void*)(x0 + 0x38) = x2;
        x3 = *(void*)(x0 + 0x28);
        if (x3 < x2 /* unsigned */) {
            x2 -= 8;
            *(void*)(x0 + 0x38) = x2;
        }
        x2 = *(void*)(x0 + 0x30);
        x2 += 8;
        *(void*)(x0 + 0x40) = x2;
        x2 = *(void*)(x0 + 16);
        *(void*)(x0 + 0x18) = x2;
        w2 = *(void*)(x0 + 0x58);
        if (w2 == 0x14) {
            x2 = *(void*)(x0);
            w3 = *(void*)(x2 + 12);
            if (w3 != 0) {
                w3 = *(void*)(x2);
                x2 = *(void*)(x2 + 4);
                x4 = 0x7cd0b7fd;
                w2 *= w4;
                x0 = sub_351f50(*(void*)(x0 + 8), x3 ^ x2);
                x2 = stack_78;
                x3 = *(void*)(x2);
                w3 = *(void*)(x3 + 12);
                x3 += x0;
                x3 += 1;
                *(void*)(x2 + 0x18) = x3;
            } else {
                *(void*)(x0 + 0x18) = xzr;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

