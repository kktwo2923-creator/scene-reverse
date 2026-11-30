// sub_3118c0 at 0x3118c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3118c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_311aa4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x3 = *(void*)(x26 + 0x18)[0]; x4 = *(void*)(x26 + 0x18)[1];
    x5 = *(void*)(x26 + 8)[0]; x6 = *(void*)(x26 + 8)[1];
    w7 = *(void*)(x2 + 16);
    if (w7 == 1) {
        x2 = *(void*)(x2 + 8);
        x1 = *(void*)(x1 + 0x18);
        x1 += x2;
        *(void*)(x5) = x1;
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w7 == 2) {
label_31190c:
            stack_58 = x0;
            stack_40 = x5;
            stack_30 = x6;
            stack_38 = x3;
            stack_28 = x4;
            x7 = *(uint64_t*)0x6e6118;
            stack_68 = x2;
            x3 = &sub_311ac0;
            stack_18[0] = x2; stack_18[1] = x1;
            sub_3115d0(sp + 16, x1, x2, x3);
            x1 = *(uint64_t*)0x6d8f78;
            x27 = *(void*)(x1);
            x2 = stack_58;
            __asm("lsr x3, x2, #0x1a");
            if (x3 >= 0x400000 /* unsigned */) {
label_311a98:
                sub_36bea0(0x400000);
                goto label_311aa4;
            } else {
                x1 = *(void*)(x1 + (x3 << 3));
                if (x1 == 0) {
                    x1 = xzr;
                    x5 = xzr;
label_3119b0:
                    if (x1 == 0) {
                        x0 = 1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        w1 = *(void*)(x1);
                        x1 &= x5;
                        __asm("ubfx x1, x1, #0x0, #0x8");
                        x3 = stack_40;
                        x3 = *(void*)(x3);
                        __asm("cset x1, ne");
                        if (x2 >= x3 /* unsigned */) {
                            x3 += 16;
                            if (x2 < x3 /* unsigned */) {
                                x1 |= 2;
                            }
                        }
                        if (x1 == 0) {
                            x0 = 1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x3 = stack_30;
                            x4 = *(void*)(x3);
                            if (x4 >= 0x32) {
                                x1 = 1;
                                x2 = stack_38;
                                *(void*)(x2) = w1;
                                x0 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                if (/* AboveEq */ flags) {
                                    sub_36bea0(0x32);
label_311a90:
                                    sub_36bea0(0x100000);
                                    goto label_311a98;
                                } else {
                                    __asm("lsl x4, x4, #0x3");
                                    x4 += (x4 << 1);
                                    x5 = stack_28;
                                    *(void*)(x5 + x4) = x1;
                                    x1 = x5 + x4;
                                    x4 = stack_68;
                                    *(void*)(x1 + 8)[0] = x2; *(void*)(x1 + 8)[1] = x4;
                                    x1 = *(void*)(x3);
                                    x1 += 1;
                                    *(void*)(x3) = x1;
                                    x0 = 1;
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                }
                            }
                        }
                    }
                } else {
                    x27 = x1 + 0x10000;
                    x1 = *(void*)(x27 + 0x1000);
                    x27 = *(void*)(x1);
                    x3 = x2 & -0x4000000;
                    x3 = x2 - x3;
                    __asm("lsr x4, x3, #0x6");
                    __asm("ubfx x5, x3, #0x3, #0x3");
                    x6 = 1;
                    __asm("lsl x5, x6, x5");
                    if (x4 >= 0x100000 /* unsigned */) {
                        goto label_311a90;
                    } else {
                        x1 += ((uint64_t)x3 >> 6);
                        goto label_3119b0;
                    }
                }
            }
        } else {
            if (w7 == 7) {
                goto label_31190c;
            } else {
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

