// sub_33e460 at 0x33e460, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e460()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33e534:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30, x4, x5, x6);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38;
            continue;
        }
    }
    x0 = x6;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    stack_30 = x3;
    x2 = xzr;
    while (true) {
        if (x1 <= x2) {
            break;
        } else {
            x5 = x2 & 0x1f;
            __asm("ubfx x7, x2, #0x5, #0x1b");
            x8 = *(void*)(x0 + (x2 << 3));
            x9 = 1;
            __asm("lsl x5, x9, x5");
            if (x4 <= x7 /* unsigned */) {
                goto label_33e52c;
            } else {
                x7 = x3 + (x7 << 2);
                w7 = *(void*)(x7);
                if ((w7 & w5) == 0) {
                    x5 = x6;
                } else {
                    x27 = *(void*)(x8);
                    x5 = 0x35a0;
                    x5 = x8 + x5;
                    x7 = 0x3598;
                    x7 += x8;
                    x5 = *(void*)(x5);
                    x7 = *(void*)(x7);
                    if (x7 != 0) {
                        if (x5 == 0) {
label_33e4f8:
                            x5 = x7;
                        } else {
                            if (x7 <= x5) {
                                goto label_33e4f8;
                            }
                        }
                    }
                    if (x5 == 0) {
label_33e50c:
                        x5 = x6;
                    } else {
                        if (x6 != 0) {
                            if (x5 >= x6) {
                                goto label_33e50c;
                            }
                        }
                    }
                }
                x2 += 1;
                x6 = x5;
                continue;
            }
        }
        break;
    }
    x0 = x6;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33e52c:
    sub_36bea0();
    goto label_33e534;
}

