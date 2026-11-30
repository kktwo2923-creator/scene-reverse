// sub_2fd780 at 0x2fd780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fd780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_68[0] = x2; stack_68[1] = x3;
    x3 = *(void*)(x0 + 16);
    stack_40 = x3;
    x27 = *(void*)(x3);
    x4 = stack_70;
    x5 = *(void*)(x1 + 0x58);
    stack_18 = x5;
    if (x4 <= 0x40) {
label_2fd7d4:
        x26 = *(void*)(x1 + 0x48);
        x0 = (*x2)(sp + 0x68, *(void*)(x0 + 8), *(void*)(x26));
        stack_20 = x0;
        x2 = stack_40;
        x3 = *(void*)(x2);
        x2 += 8;
        x4 = stack_18;
        x1 = xzr;
        while (true) {
            if (x1 >= 8) {
                goto label_2fd888;
            } else {
                __asm("ubfx x5, x3, #0x0, #0x8");
                x6 = x0 & 0x7f;
                if (w5 != w6) {
label_2fd808:
                    x2 += x4;
                    x1 += 1;
                    __asm("lsr x3, x3, #0x8");
                    continue;
                } else {
                    x5 = *(void*)(x2)[0]; x6 = *(void*)(x2)[1];
                    x7 = stack_68[0]; x8 = stack_68[1];
                    if (x6 != x8) {
                        goto label_2fd808;
                    } else {
                        stack_30 = x1;
                        stack_38 = x2;
                        x0 = sub_2f3790(x7, x5, x8, x3);
                        if (((w0 >> 0) & 1) != 0) {
                            break;
                        } else {
                            x0 = stack_20;
                            x1 = stack_30;
                            x2 = stack_38;
                            x3 = stack_28;
                            x4 = stack_18;
                            goto label_2fd808;
                        }
                    }
                }
            }
        }
        x1 = stack_38;
        x0 = x1 + 16;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x3);
        x3 += 8;
        x2 = xzr;
        x6 = 8;
        while (true) {
            if (x2 >= 8) {
                goto label_2fd934;
            } else {
                if (((w4 >> 7) & 1) != 0) {
                    x7 = xzr;
                } else {
                    x7 = stack_68[0]; x8 = stack_68[1];
                    x9 = *(void*)(x3)[0]; x10 = *(void*)(x3)[1];
                    if (x8 == x10) {
                        x10 = *(void*)(x9);
                        x11 = *(void*)(x7);
                        if (x11 == x10) {
                            x8 -= 8;
                            x9 = *(void*)(x9 + x8);
                            x7 = *(void*)(x7 + x8);
                            if (x9 == x7) {
                                x7 = 1;
                            } else {
                                x7 = xzr;
                            }
                        } else {
                            x7 = xzr;
                        }
                    } else {
                        x7 = xzr;
                    }
                }
                if (((w7 >> 0) & 1) == 0) {
                    x7 = x6;
                    x6 = x2;
                    x2 = x7;
label_2fd898:
                    x3 += x5;
                    x7 = x6 + 1;
                    __asm("lsr x4, x4, #0x8");
                    x6 = x2;
                    x2 = x7;
                    continue;
                } else {
                    if (x6 < 8) {
                        break;
                    } else {
                        x6 = x2;
                        goto label_2fd898;
                    }
                }
            }
        }
        goto label_2fd7d4;
    }
label_2fd888:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fd934:
    if (x6 == 8) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = stack_68[0]; x2 = stack_68[1];
        x3 = x6 * x5;
        x4 = stack_40;
        x3 += 8;
        x5 = x3 + x4;
        x6 = *(void*)(x5 + 8);
        x1 = *(void*)(x4 + x3);
        if (x2 != x6) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = sub_2f3790(x0, x1, x2, x3, x4, x5);
            if (((w0 >> 0) & 1) != 0) {
                x1 = stack_38;
                x0 = x1 + 16;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

