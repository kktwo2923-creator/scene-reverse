// sub_31d340 at 0x31d340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31d514:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_88 = x2;
    stack_90 = x3;
    stack_98 = x4;
    x5 = xzr;
    while (true) {
        if (x1 <= x5 /* unsigned */) {
            break;
        } else {
            if (x2 == 0) {
label_31d3b0:
                stack_58 = x5;
                x6 = x5 + x0;
                x6 = *(void*)(x6);
                if (x4 == 0) {
label_31d404:
                    stack_40 = x6;
                    x0 = sub_326510(x6);
                    if (x0 == 0) {
                        x0 = stack_78;
                        x1 = stack_80;
                        x2 = stack_88;
                        x3 = stack_90;
                        x4 = stack_98;
                        x5 = stack_58;
                    } else {
                        w3 = *(void*)(x0 + 0x34);
                        x4 = *(void*)(x0 + 0x18);
                        x5 = stack_40;
                        x5 -= x4;
                        w6 = *(void*)(x0 + 0x5c);
                        x5 *= x6;
                        if (x3 > ((uint64_t)x5 >> 32) /* unsigned */) {
label_31d47c:
                            stack_48 = x0;
                            x2 = *(void*)(x0 + 0x68);
                            __asm("lsr x3, x5, #0x20");
                            stack_60 = x3;
                            x0 = x2 * x3;
                            x0 = sub_31ded0(x0, stack_90);
                            if (((w0 >> 0) & 1) == 0) {
                                sub_31d5d0(stack_50, stack_78, stack_58, stack_48, stack_90, stack_60);
                            }
                            x0 = stack_78;
                            x1 = stack_80;
                            x2 = stack_88;
                            x3 = stack_90;
                            x4 = stack_98;
                            x5 = stack_58;
                        } else {
                            x3 = *(void*)(x0 + 0x40);
                            x27 = *(void*)(x3);
                            __asm("ubfx x6, x5, #0x20, #0x3");
                            x7 = 1;
                            __asm("lsl x6, x7, x6");
                            x3 += ((uint64_t)x5 >> 35);
                            w3 = *(void*)(x3);
                            x3 = x6 & x3;
                            __asm("ubfx x3, x3, #0x0, #0x8");
                            if (w3 != 0) {
                                goto label_31d47c;
                            } else {
                                x0 = stack_78;
                                x1 = stack_80;
                                x2 = stack_88;
                                x3 = stack_90;
                                x4 = stack_98;
                                x5 = stack_58;
                            }
                        }
                    }
                } else {
                    x7 = *(void*)(x4);
                    if (x7 > x6 /* unsigned */) {
                        goto label_31d404;
                    } else {
                        x7 = *(void*)(x4 + 8);
                        if (x7 <= x6 /* unsigned */) {
                            goto label_31d404;
                        } else {
                            sub_323130(x4, x6, 1);
                            x0 = stack_78;
                            x1 = stack_80;
                            x2 = stack_88;
                            x3 = stack_90;
                            x4 = stack_98;
                            x5 = stack_58;
                        }
                    }
                }
label_31d374:
                x5 += 8;
                continue;
            } else {
                x6 = x2 + ((uint64_t)x5 >> 6);
                w6 = *(void*)(x6);
                x7 = x6;
                if (w7 != 0) {
                    __asm("ubfx x7, x5, #0x3, #0x3");
                    __asm("lsr x6, x6, x7");
                    if (((w6 >> 0) & 1) != 0) {
                        goto label_31d3b0;
                    }
                    goto label_31d374;
                } else {
                    if ((x5 & 0x3f) != 0) {
                        goto label_31d500;
                    } else {
                        x5 += 0x38;
                        goto label_31d374;
                    }
                }
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_31d500:
    sub_365130("", 15);
    goto label_31d514;
}

