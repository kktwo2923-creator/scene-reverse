// sub_35f580 at 0x35f580, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_35f580()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_10[0] = x1; stack_10[1] = x2;
            stack_20[0] = w3; stack_20[1] = w4;
            sub_369af0(w0, x1, x2, x30, x4, x5);
            w0 = stack_8;
            x1 = stack_10[0]; x2 = stack_10[1];
            w3 = stack_20[0]; w4 = stack_20[1];
            x5 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_60 = x1;
    stack_78 = x5;
    x3 = *(void*)(x26 + 8);
    x4 = *(void*)(x3 + 0x18);
    x27 = *(void*)(x4);
    __asm("ubfiz x6, x0, #0x3, #0x20");
    x6 += (x6 << 1);
    x7 = x4 + x6;
    w8 = *(void*)(x7 + 4);
    x9 = x8 & 15;
    x9 |= 2;
    __asm("ubfx x9, x9, #0x0, #0x8");
    x10 = *(void*)(x26 + 16);
    if (w9 != 2) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        __asm("ubfx x8, x8, #0x4, #0x4");
        if (w8 == 1) {
label_35f5e8:
            w8 = *(void*)(x7 + 6);
            if (w8 != 0) {
                stack_58 = w0;
                stack_30 = x3;
                stack_14 = w10;
                stack_18 = x2;
                stack_38 = x1;
                x1 = *(void*)(x3 + 0x20);
                x27 = *(void*)(x1);
                w2 = *(void*)(x4 + x6);
                x0 = x1 + x2;
                w0 = sub_3513d0(x0, x1, x2, x3, x4, x5, x6, x7);
                x2 = stack_18;
                if (x0 != x2) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return w0;
                } else {
                    w0 = sub_2f3790(stack_38, stack_28);
                    if (((w0 >> 0) & 1) == 0) {
                        x0 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return w0;
                    } else {
                        x1 = stack_30;
                        x2 = *(void*)(x1 + 0x60);
                        if (x2 == 0) {
label_35f688:
                            x1 = *(void*)(x1 + 16);
                            x2 = stack_20;
                            x2 = *(void*)(x2 + 8);
                            x1 += x2;
                            x2 = stack_40;
                            *(void*)(x2) = x1;
                            x0 = 1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return w0;
                        } else {
                            x0 = stack_14;
                            if (w0 == 0) {
                                goto label_35f688;
                            } else {
                                w3 = stack_58;
                                w2 = *(void*)(x2 + (x3 << 1));
                                x2 &= 0x7fff;
                                if (w0 == w2) {
                                    goto label_35f688;
                                } else {
                                    x0 = xzr;
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return w0;
                                }
                            }
                        }
                    }
                }
            } else {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return w0;
            }
        } else {
            if (w8 != 2) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return w0;
            } else {
                goto label_35f5e8;
            }
        }
    }
}

