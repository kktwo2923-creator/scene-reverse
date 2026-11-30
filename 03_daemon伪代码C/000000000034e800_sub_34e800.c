// sub_34e800 at 0x34e800, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34e800()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x38)[0]; x3 = *(void*)(x0 + 0x38)[1];
    x3 -= x2;
    if (x3 == 16) {
        x3 = *(void*)(x2);
        x4 = *(void*)(x1);
        if (x4 <= x3 /* unsigned */) {
            x4 = *(void*)(x1 + 8);
            if (x4 > x3 /* unsigned */) {
                x4 = *(void*)(x1 + 16);
                x3 = x4 + x3;
                *(void*)(x2) = x3;
            }
        }
    }
    x2 = *(void*)(x0);
    w2 = *(void*)(x2 + 0x28);
    if (w2 == 0x14) {
label_34e874:
        x2 = *(void*)(x0 + 0x30);
        x2 += 8;
        x3 = *(void*)(x2);
        x4 = *(void*)(x1);
        if (x4 <= x3 /* unsigned */) {
            x4 = *(void*)(x1 + 8);
            if (x4 > x3 /* unsigned */) {
                x4 = *(void*)(x1 + 16);
                x3 = x4 + x3;
                *(void*)(x2) = x3;
            }
        }
    } else {
        if (w2 == 3) {
            goto label_34e874;
        } else {
            if (w2 == 6) {
                goto label_34e874;
            }
        }
    }
    x2 = *(void*)(x0 + 0x18);
    if (x2 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_88 = x0;
        stack_90 = x1;
        x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
        x0 = sub_34fc80(x0, 1, x2, x3);
        stack_50 = x4;
        stack_38 = x5;
        stack_58 = w0;
        stack_60 = x1;
        stack_68 = w2;
        stack_70 = x3;
        x2 = stack_58;
        if (w2 > 0) {
            x5 = x2;
            x6 = stack_88;
            x6 = *(void*)(x6 + 0x38);
            sub_34e6b0(x6 - (x5 << 3), sp + 0x58, stack_90, stack_40, stack_48);
            x4 = stack_50;
            x5 = stack_38;
        }
        x6 = stack_68;
        if (w6 > 0) {
            x5 = stack_88;
            sub_34e6b0(*(void*)(x5 + 0x40), sp + 0x68, stack_90, xzr, xzr);
            x4 = stack_50;
            x5 = stack_38;
        }
        x0 = stack_88;
        x1 = *(void*)(x0 + 0x38);
        if (x1 != 0) {
            x1 = xzr;
            while (true) {
                if (x5 <= x1) {
                    break;
                } else {
                    x2 = x4 + (x1 << 4);
                    x3 = *(void*)(x0 + 0x38);
                    x6 = *(void*)(x2);
                    if (((w6 >> 31) & 1) == 0) {
                        x3 = *(void*)(x0 + 0x40);
                    }
                    x3 += x6;
                    x6 = *(void*)(x0 + 0x28);
                    if (x6 <= x3 /* unsigned */) {
                        x6 = x2;
                        x7 += 0xe0;
                        while (true) {
                            if (x7 == 0) {
                                goto label_34e9fc;
                            } else {
                                x8 = *(void*)(x7 + 0x140);
                                if (x2 < x8 /* unsigned */) {
label_34e9e0:
                                    x8 = *(void*)(x7 + 0xf0);
                                    if (x2 < x8 /* unsigned */) {
label_34e9c0:
                                        x7 = *(void*)(x7 + 0x248);
                                        continue;
                                    } else {
                                        x8 = *(void*)(x7 + 0xf8);
                                        if (x2 >= x8 /* unsigned */) {
                                            goto label_34e9c0;
                                        } else {
                                            goto label_34e9f8;
                                        }
                                        break;
                                    }
                                    break;
                                } else {
                                    x8 = *(void*)(x7 + 0x148);
                                    if (x2 < x8 /* unsigned */) {
                                        break;
                                    } else {
                                        goto label_34e9e0;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
label_34ea00:
                        x2 = *(void*)(x7 + 0x138);
                        w7 = *(void*)(x6 + 12);
                        x2 += x7;
                        x6 = *(void*)(x6 + 8);
                        x7 = stack_90;
                        x8 = xzr;
                        while (true) {
                            if (x8 >= x6 /* unsigned */) {
                                break;
                            } else {
                                __asm("ubfx x9, x8, #0x3, #0x3");
                                x10 = x2 + ((uint64_t)x8 >> 6);
                                w10 = *(void*)(x10);
                                __asm("lsr x9, x10, x9");
                                if (((w9 >> 0) & 1) != 0) {
                                    x9 = x8 + x3;
                                    x10 = *(void*)(x9);
                                    x11 = *(void*)(x7);
                                    if (x11 <= x10 /* unsigned */) {
                                        x11 = *(void*)(x7 + 8);
                                        if (x11 > x10 /* unsigned */) {
                                            x11 = *(void*)(x7 + 16);
                                            x10 = x11 + x10;
                                            *(void*)(x9) = x10;
                                        }
                                    }
                                }
                                x8 += 8;
                                continue;
                            }
                            break;
                        }
                    } else {
                        x7 = stack_90;
                    }
                    x1 += 1;
                    continue;
                }
                break;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_34e9f8:
    goto label_34ea00;
label_34e9fc:
    x7 = xzr;
    goto label_34ea00;
}

