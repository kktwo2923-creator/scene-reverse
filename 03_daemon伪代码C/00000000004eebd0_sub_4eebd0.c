// sub_4eebd0 at 0x4eebd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_4eebd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_4eeeec:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_4eee4c:
    x5 = x4 - x6;
    x7 = x5 + x8;
    x9 = x6 - x4;
    x6 &= ((int64_t)x9 >> 63);
    x1 = x6 + x1;
    if (x2 < x7 /* unsigned */) {
        stack_68 = x5;
        stack_a0 = x1;
        x4 += 0xe0;
        x0 = sub_366eb0(x3, x7, x2, x5);
        x5 = stack_68;
        x8 = stack_40;
        x3 = x0;
        x7 = x1;
        x1 = stack_a0;
    }
    stack_98 = x3;
    sub_36c0b0(x3 + x8, x1, x5, x3, x4, x5, x6, x7);
    x8 = stack_40;
    x3 = stack_98;
    sub_3508e0(xzr, x3, x8);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_b0 = x30;
    stack_8 = x29;
    stack_b8 = x0;
    stack_c0 = x1;
    stack_c8 = x2;
    if (x2 > 0x20 /* unsigned */) {
        x0 += 0xe0;
        x0 = sub_366de0(x0, xzr);
        x1 = stack_c0;
        x2 = stack_c8;
        x3 = x0;
        x0 = stack_b8;
    } else {
        x5 = sp + 0x70;
        *(void*)(x5)[0] = xzr; *(void*)(x5)[1] = xzr;
        *(void*)(x5 + 16)[0] = xzr; *(void*)(x5 + 16)[1] = xzr;
        x3 = sp + 0x70;
    }
    x4 = x2;
    x5 = xzr;
    x6 = xzr;
    x7 = xzr;
    x8 = xzr;
    while (true) {
        stack_40 = x8;
        if (x4 < x5) {
            break;
        } else {
            stack_48 = x2;
            stack_98 = x3;
            stack_60 = x6;
            if (/* Eq */ flags) {
label_4eecac:
                stack_50 = x5;
                x4 = x5 - x4;
                x4 = x5 & ((int64_t)x4 >> 63);
                x1 += x4;
                sub_4ee7c0(x0, x1, x4 - x5, x7);
                if (((w3 >> 0) & 1) == 0) {
                    x5 = xzr;
                } else {
                    __asm("cset x5, eq");
                }
                if (((w3 >> 0) & 1) != 0) {
                    x6 = stack_60;
                    x7 = stack_50;
                    if (x6 > x7 /* unsigned */) {
                        goto label_4eeed8;
                    } else {
                        stack_38 = x1;
                        stack_90 = x0;
                        stack_58 = x2;
                        stack_37 = w5;
                        x3 = x7 - x6;
                        x8 = stack_40;
                        x9 = x3 + x8;
                        x10 = x6 - x7;
                        x6 &= ((int64_t)x10 >> 63);
                        x10 = stack_c0;
                        x6 = x10 + x6;
                        x11 = stack_48;
                        if (x11 < x9 /* unsigned */) {
                            x4 += 0xe0;
                            x0 = sub_366eb0(stack_98, x9, x11, x3, x4, x5, x6);
                            x3 = stack_68;
                            x6 = stack_a0;
                            x8 = stack_40;
                            x11 = x2;
                            x4 = x0;
                            x9 = x1;
                        } else {
                            x4 = stack_98;
                        }
                        stack_48 = x11;
                        stack_a0 = x4;
                        stack_40 = x9;
                        sub_36c0b0(x4 + x8, x6, x3);
                        x3 = stack_40;
                        x2 = stack_38;
                        x1 = x3 + x2;
                        x4 = stack_48;
                        if (x4 < x1 /* unsigned */) {
                            x4 += 0xe0;
                            sub_366eb0(stack_a0, x1, x4, x2);
                            x3 = stack_40;
                            x4 = x2;
                            x2 = stack_38;
                        } else {
                            x0 = stack_a0;
                        }
                        stack_40 = x1;
                        stack_a0 = x0;
                        x0 += x3;
                        sub_36c0b0(x0, stack_90, x2, x3, x4);
                        x3 = stack_50;
                        x4 = stack_58;
                        x5 = x3 + x4;
                        x0 = stack_b8;
                        x1 = stack_c0;
                        x4 = stack_c8;
                        x6 = x5;
                        w7 = stack_37;
                        x8 = stack_40;
                        x2 = stack_48;
                        x3 = stack_a0;
                        continue;
                    }
                } else {
                    x9 = stack_50;
                    x9 += 1;
                    x0 = stack_b8;
                    x1 = stack_c0;
                    x4 = stack_c8;
                    x6 = stack_60;
                    x7 = x5;
                    x8 = stack_40;
                    x2 = stack_48;
                    x3 = stack_98;
                    x5 = x9;
                    continue;
                }
            } else {
                x9 = *(void*)(x0 + 16);
                if (x9 != 0) {
label_4eeca8:
                    if (/* Below */ flags) {
                        goto label_4eeedc;
                    } else {
                        goto label_4eecac;
                    }
                } else {
                    if (/* BelowEq */ flags) {
                        goto label_4eeee4;
                    } else {
                        x9 = x0 + 0x50;
                        w10 = *(void*)(x1 + x5);
                        w9 = *(void*)(x9 + x10);
                        x10 = *(void*)(x0 + 0x48);
                        if (x9 == x10) {
label_4eeca0:
                            x5 += 1;
                            continue;
                        } else {
                            x10 = *(void*)(x0 + 0x30)[0]; x11 = *(void*)(x0 + 0x30)[1];
                            if (x9 >= x11 /* unsigned */) {
                                goto label_4eeee0;
                            } else {
                                x9 = *(void*)(x10 + (x9 << 3));
                                if (x9 != 0) {
                                    goto label_4eeca8;
                                } else {
                                    goto label_4eeca0;
                                }
                            }
                        }
                    }
                }
            }
        }
        break;
    }
    if (x4 != x6) {
        if (/* Below */ flags) {
            sub_36bea0();
label_4eeed8:
            sub_36bea0();
label_4eeedc:
            sub_36bea0();
label_4eeee0:
            sub_36bea0();
label_4eeee4:
            sub_36bea0();
            goto label_4eeeec;
        } else {
            goto label_4eee4c;
        }
    }
    sub_3508e0(xzr, x3, x8);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

