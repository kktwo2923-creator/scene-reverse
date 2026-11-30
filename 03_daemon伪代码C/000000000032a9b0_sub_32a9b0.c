// sub_32a9b0 at 0x32a9b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32a9b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32abf4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32abb8:
    x5 = stack_88;
    __asm("lsr x2, x5, #0xd");
    sub_32ad80(x0, x1, x2, 1, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_88 = x2;
    x27 = *(void*)(x0);
    x3 = x2 + x1;
    x4 = 0x100b8;
    x4 = x0 + x4;
    stack_60 = x4;
    x4 = 0x3fffff;
    x3 = x4 + x3;
    x2 = x3 & -0x400000;
    x1 &= -0x400000;
    sub_32c570(x0, x1, x2);
    x3 = stack_78;
    x27 = x3 + 0x10000;
    x0 = sub_322900(stack_60, stack_30, stack_38, *(void*)(x27 + 0x120));
    x3 = stack_78;
    x27 = x3 + 0x10000;
    x4 = *(void*)(x27 + 0x128);
    x4 += x0;
    x27 = x3 + 0x10000;
    *(void*)(x27 + 0x128) = x4;
    x0 = stack_30;
    __asm("lsr x4, x0, #0x16");
    x27 = x3 + 0x10000;
    x5 = *(void*)(x27 + 0x80);
    if (x5 == 0) {
label_32aa60:
        x27 = x3 + 0x10000;
        *(void*)(x27 + 0x80) = x4;
    } else {
        if (x5 > ((uint64_t)x0 >> 22) /* unsigned */) {
            goto label_32aa60;
        }
    }
    stack_48 = x4;
    x27 = x3 + 0x10000;
    x2 = *(void*)(x27 + 0x88);
    x1 = stack_38;
    if (x2 < ((uint64_t)x1 >> 22) /* unsigned */) {
        __asm("lsr x2, x1, #0x16");
        x27 = x3 + 0x10000;
        *(void*)(x27 + 0x88) = x2;
    }
    x0 = sub_32f8c0();
    x2 = stack_78;
    x3 = 0x10090;
    x2 += x3;
    x3 = x0;
    x4 = x1;
    sub_32fc60(x2, x3, x4);
    x0 = stack_78;
    x27 = x0 + 0x10000;
    x2 = *(void*)(x27 + 0x78);
    x1 = stack_30;
    if (x2 > x1 /* unsigned */) {
        x27 = x0 + 0x10000;
        *(void*)(x27 + 0x78) = x1;
    }
    x2 = stack_48;
    while (true) {
        x5 = stack_38;
        if (x2 >= ((uint64_t)x5 >> 22) /* unsigned */) {
            break;
        } else {
            __asm("lsr x4, x2, #0xd");
            if (x4 >= 0x2000 /* unsigned */) {
                goto label_32abe8;
            } else {
                stack_40 = x2;
                x6 = x0 + 0x78;
                x7 = *(void*)(x6 + (x4 << 3));
                if (x7 != 0) {
label_32aae0:
                    x3 = *(void*)(x6 + (x4 << 3));
                    x27 = *(void*)(x3);
                    x4 = x2 & 0x1fff;
                    x3 += (x4 << 7);
                    sub_32d2d0(x3 + 0x40, xzr, 0x200);
                    x3 = stack_40;
                    x2 = x3 + 1;
                    x0 = stack_78;
                    x1 = stack_30;
                    continue;
                } else {
                    x27 = x0 + 0x10000;
                    x0 = sub_312ca0(0x100000, *(void*)(x27 + 0x120), "", 16, x4, x5, x6);
                    if (x0 == 0) {
                        goto label_32abd8;
                    } else {
                        x3 = stack_78;
                        x27 = x3 + 0x10000;
                        w4 = *(void*)(x27 + 0x131);
                        if (((w4 >> 0) & 1) == 0) {
                            stack_50 = x0;
                            x27 = x3 + 0x10000;
                            w2 = *(void*)(x27 + 0x130);
                            if (((w2 >> 0) & 1) == 0) {
                                sub_3132d0(x0, 0x100000);
                            } else {
                                sub_313250(x0, 0x100000);
                            }
                            x0 = stack_50;
                            x3 = stack_78;
                        }
                        x4 = stack_28;
                        x5 = stack_58;
                        *(void*)(x5 + (x4 << 3)) = x0;
                        x2 = stack_40;
                        x6 = x5;
                        goto label_32aae0;
                    }
                }
            }
        }
        break;
    }
    goto label_32abb8;
label_32abd8:
    sub_365130("", 0x18);
label_32abe8:
    sub_36bea0(0x2000);
    goto label_32abf4;
}

