// sub_31d1f0 at 0x31d1f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d1f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_78 = x2;
    stack_80 = x3;
    stack_88 = x4;
    x5 = xzr;
    while (true) {
        if (x1 <= x5 /* unsigned */) {
            break;
        } else {
            x6 = x2 + ((uint64_t)x5 >> 6);
            w6 = *(void*)(x6);
            if (w6 != 0) {
                x7 = xzr;
                while (true) {
                    if (x7 >= 8) {
                        break;
                    } else {
                        if (x1 <= x5 /* unsigned */) {
                            break;
                        } else {
                            if (((w6 >> 0) & 1) != 0) {
                                x8 = x5 + x0;
                                x8 = *(void*)(x8);
                                if (x8 != 0) {
                                    stack_48 = x7;
                                    stack_50 = x5;
                                    stack_3c = w6;
                                    if (x4 == 0) {
label_31d2ac:
                                        stack_40 = x8;
                                        x0 = sub_31ded0(x8, x3);
                                        if (((w0 >> 0) & 1) == 0) {
                                            x0 = sub_363970(stack_40, stack_68, stack_50);
                                            if (x0 != 0) {
                                                sub_31d5d0(x0, stack_68, stack_50, x1, stack_80, x2);
                                            }
                                        }
                                    } else {
                                        x9 = *(void*)(x4);
                                        if (x9 > x8 /* unsigned */) {
                                            goto label_31d2ac;
                                        } else {
                                            x9 = *(void*)(x4 + 8);
                                            if (x9 <= x8 /* unsigned */) {
                                                goto label_31d2ac;
                                            } else {
                                                sub_323130(x4, x8, xzr);
                                            }
                                        }
                                    }
                                    x0 = stack_68;
                                    x1 = stack_70;
                                    x2 = stack_78;
                                    x3 = stack_80;
                                    x4 = stack_88;
                                    x5 = stack_50;
                                    w6 = stack_3c;
                                    x7 = stack_48;
                                }
                            }
                            x7 += 1;
                            __asm("ubfx x6, x6, #0x1, #0x1f");
                            x5 += 8;
                            continue;
                        }
                        break;
                    }
                    break;
                }
            } else {
                x5 += 0x40;
                continue;
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

