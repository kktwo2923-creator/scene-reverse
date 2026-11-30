// sub_2fa540 at 0x2fa540, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fa540()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fa654:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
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
    stack_58 = x0;
    while (true) {
        if (x1 == 0) {
            goto label_2fa638;
        } else {
            x0 = sub_2f3af0(x0, x1, x2, 0x2c);
            if (((x0 >> 63) & 1) != 0) {
                goto label_2fa5f4;
            } else {
                x4 = stack_30;
                if (x0 > x4 /* unsigned */) {
                    goto label_2fa64c;
                } else {
                    x5 = x0 + 1;
                    x6 = stack_38;
                    if (x6 < x5 /* unsigned */) {
                        goto label_2fa648;
                    } else {
                        x4 -= x0;
                        x4 -= 1;
                        x7 = xzr - x4;
                        x5 &= ((int64_t)x7 >> 63);
                        x6 -= x0;
                        x7 = stack_40;
                        x5 = x7 + x5;
                        if (x0 != 3) {
label_2fa560:
                            x1 = x6 - 1;
                            x0 = x5;
                            x2 = x4;
                            continue;
                        } else {
                            w8 = *(void*)(x7);
                            x9 = 0x7063;
                            if (w8 != w9) {
                                goto label_2fa560;
                            } else {
                                w7 = *(void*)(x7 + 2);
                                if (w7 != 0x75) {
                                    goto label_2fa560;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa5f4:
    x1 = stack_38;
    if (x1 != 3) {
label_2fa624:
        x1 = xzr;
    } else {
        x1 = stack_40;
        w2 = *(void*)(x1);
        x3 = 0x7063;
        if (w2 != w3) {
            goto label_2fa624;
        } else {
            w1 = *(void*)(x1 + 2);
            __asm("cset x1, eq");
        }
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa638:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fa648:
    sub_36bea0();
label_2fa64c:
    sub_36bea0();
    goto label_2fa654;
}

