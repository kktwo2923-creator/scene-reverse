// sub_352bb0 at 0x352bb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352bb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_352d38:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4, w5);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            w5 = stack_30;
            continue;
        }
    }
label_352bdc:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    if (x1 == 0) {
label_352d30:
        sub_36bea0();
        goto label_352d38;
    }
    w6 = *(void*)(x0);
    if (w6 != 0) {
label_352bf8:
        if (((w6 >> 7) & 1) == 0) {
            x5 = 1;
label_352c10:
            x7 = *(void*)(x4);
            x8 = x6 & 1;
            x8 = xzr - x8;
            x6 = x8 ^ ((uint64_t)x6 >> 1);
            x6 = x7 + x6;
            *(void*)(x4) = w6;
            w4 = w5;
            if (x1 < x4 /* unsigned */) {
label_352cf4:
                sub_36bea0();
label_352cf8:
                x6 += 7;
label_352cfc:
                w8 = w5;
                if (x1 <= x8 /* unsigned */) {
                    sub_36bea0();
                    goto label_352d30;
                } else {
                    x9 = x6 & 0x1f;
                    x5 += 1;
                    w8 = *(void*)(x0 + x8);
                    x10 = x8 & 0x7f;
                    __asm("lsl x9, x10, x9");
                    x7 |= x9;
                    if (((w8 >> 7) & 1) != 0) {
                        goto label_352cf8;
                    } else {
                        x6 = x7;
                        goto label_352c10;
                    }
                }
            } else {
                x5 = x4 - x2;
                x5 = x4 & ((int64_t)x5 >> 63);
                x6 = x0 + x5;
                x7 = x1 - x4;
                if (x7 == 0) {
label_352cf0:
                    sub_36bea0();
                    goto label_352cf4;
                } else {
                    w5 = *(void*)(x0 + x5);
                    if (((w5 >> 7) & 1) == 0) {
                        x0 = 1;
label_352c68:
                        w8 = w0;
                        if (x8 > x7 /* unsigned */) {
                            sub_36bea0();
label_352cb0:
                            x5 += 7;
                            x0 = x11;
label_352cb8:
                            w9 = w0;
                            if (x9 >= x7 /* unsigned */) {
                                sub_36bea0();
                                goto label_352cf0;
                            } else {
                                x10 = x5 & 0x1f;
                                x11 = x0 + 1;
                                w9 = *(void*)(x6 + x9);
                                x12 = x9 & 0x7f;
                                __asm("lsl x10, x12, x10");
                                x8 |= x10;
                                if (((w9 >> 7) & 1) != 0) {
                                    goto label_352cb0;
                                } else {
                                    x0 = x11;
                                    x5 = x8;
                                    goto label_352c68;
                                }
                            }
                        } else {
                            x4 = x8 + x4;
                            x7 = x4 - x2;
                            x1 -= x4;
                            x2 -= x4;
                            x4 = x8 & ((int64_t)x7 >> 63);
                            x0 = x6 + x4;
                            x4 = *(void*)(x3);
                            __asm("ubfiz x5, x5, #0x2, #0x1e");
                            x4 += x5;
                            *(void*)(x3) = x4;
                            x3 = 1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        x0 = xzr;
                        x5 = xzr;
                        x8 = xzr;
                        goto label_352cb8;
                    }
                }
            }
        } else {
            x5 = xzr;
            x6 = xzr;
            x7 = xzr;
            goto label_352cfc;
        }
    } else {
        if (((w5 >> 0) & 1) != 0) {
            goto label_352bf8;
        } else {
            goto label_352bdc;
        }
    }
}

