// sub_35d300 at 0x35d300, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35d300()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_35d4bc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    stack_a0 = x1;
    stack_80 = x1;
    while (true) {
label_35d334:
        x4 = *(void*)(x0 + 8);
        if (x4 == 0) {
            goto label_35d4a8;
        }
    }
    goto label_35d414;
label_35d328:
    x2 += ((uint64_t)x7 >> 3);
    x0 = x6;
    goto label_35d334;
    w5 = *(void*)(x0 + 0x14);
    if (((w5 >> 4) & 1) == 0) {
        x5 = *(void*)(x0 + 0x20);
        __asm("lsr x3, x4, #0x3");
        sub_35d240(x1, x2, x5);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_60 = x0;
        w4 = *(void*)(x0 + 0x17);
        if (w4 != 0x11) {
            if (w4 != 0x19) {
                sub_365130("", 15);
label_35d468:
                sub_35d300(x3, x1, x2, x3, x4);
                x3 = stack_68;
                x4 = *(void*)(x3);
                x5 = stack_40;
                x2 = x5 + ((uint64_t)x4 >> 3);
                x4 = stack_30;
                x4 += 1;
                x0 = stack_60;
                x1 = stack_80;
label_35d498:
                x5 = *(void*)(x0 + 0x40);
                if (x4 < x5 /* unsigned */) {
                    goto label_35d468;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_38 = x2;
                x4 = *(void*)(x0 + 0x38)[0]; x5 = *(void*)(x0 + 0x38)[1];
                stack_58 = x5;
                x3 = xzr;
                x6 = xzr;
                x7 = xzr;
                while (true) {
                    if (x3 >= x5) {
                        break;
                    } else {
                        x8 = *(void*)(x4 + 8)[0]; x9 = *(void*)(x4 + 8)[1];
                        x10 = *(void*)(x8 + 8);
                        if (x10 == 0) {
                            x9 = x7;
                            x8 = x6;
                        } else {
                            x10 = *(void*)(x8);
                            x11 = *(void*)(x0);
                            if (x10 <= ((uint64_t)x11 >> 1) /* unsigned */) {
                                x2 += ((uint64_t)x9 >> 3);
                                sub_35d300(x8, x1, x2, x3, x4, x5, x6, x7);
                                x0 = stack_60;
                                x1 = stack_80;
                                x2 = stack_38;
                                x3 = stack_50;
                                x4 = stack_78;
                                x5 = stack_58;
                                x9 = stack_48;
                                x8 = stack_70;
                            }
                        }
                        x4 += 0x18;
                        x3 += 1;
                        x6 = x8;
                        x7 = x9;
                        continue;
                    }
                    break;
                }
                if (x6 != 0) {
                    goto label_35d328;
                } else {
                    goto label_35d414;
                }
            }
        } else {
            x4 = *(void*)(x0 + 0x40);
            if (x4 != 1) {
                x3 = *(void*)(x0 + 0x30);
                stack_68 = x3;
                x4 = xzr;
                goto label_35d498;
            } else {
                x0 = *(void*)(x0 + 0x30);
                goto label_35d334;
            }
        }
    }
label_35d4a8:
    sub_365130("", 16);
    goto label_35d4bc;
}

