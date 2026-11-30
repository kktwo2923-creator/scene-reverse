// sub_32ce60 at 0x32ce60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ce60()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_32d034:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x27 = *(void*)(x1);
    x5 = *(void*)(x0 + 8);
    if (x5 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x0;
        stack_70 = x1;
        x5 = *(void*)(x0);
        stack_30 = x5;
        __asm("lsr x6, x5, #0x16");
        stack_50 = x6;
        x7 = x5 & 0x3fffff;
        stack_48 = x7;
        x2 = xzr;
        while (true) {
            if (x2 >= 0x40 /* unsigned */) {
                break;
            } else {
                stack_38 = x2;
                x8 = *(void*)(x0 + 8);
                x9 = 1;
                __asm("lsl x10, x9, x2");
                if ((x10 & x8) == 0) {
label_32cf68:
                    x8 = *(void*)(x0 + 16);
                    if ((x8 & x10) == 0) {
label_32cebc:
                        x2 += 1;
                        continue;
                    } else {
                        __asm("lsr x3, x5, #0x23");
                        if (x3 >= 0x2000 /* unsigned */) {
                            goto label_32d01c;
                        } else {
                            x4 = x2 + ((uint64_t)x7 >> 13);
                            x6 = x1 + 0x78;
                            x3 = *(void*)(x6 + (x3 << 3));
                            x27 = *(void*)(x3);
                            __asm("lsr x5, x5, #0xf");
                            x5 &= 0xfff80;
                            x3 += x5;
                            sub_32d2d0(x3 + 0x40, x4, 1);
                            x0 = stack_68;
                            x1 = stack_70;
                            x2 = stack_38;
                            x5 = stack_30;
                            x6 = stack_50;
                            x7 = stack_48;
                            x9 = 1;
                            goto label_32cebc;
                        }
                    }
                } else {
                    __asm("lsr x4, x5, #0x23");
                    if (x4 >= 0x2000 /* unsigned */) {
                        goto label_32d028;
                    } else {
                        x8 = x2 + ((uint64_t)x7 >> 13);
                        x11 = x1 + 0x78;
                        x4 = *(void*)(x11 + (x4 << 3));
                        x27 = *(void*)(x4);
                        __asm("lsr x11, x5, #0xf");
                        x11 &= 0xfff80;
                        __asm("lsr x12, x8, #0x6");
                        x4 += x11;
                        if (x12 >= 8 /* unsigned */) {
                            goto label_32d024;
                        } else {
                            stack_40 = x10;
                            x5 = 0x100b8;
                            x5 = *(void*)(x4 + (x12 << 3));
                            __asm("lsl x7, x9, x8");
                            __asm("bic x5, x5, x7");
                            sub_322cb0(x1 + x5, x6, x8, 1, x4, x5);
                            x0 = stack_68;
                            x1 = stack_70;
                            x2 = stack_38;
                            x5 = stack_30;
                            x6 = stack_50;
                            x7 = stack_48;
                            x9 = 1;
                            x10 = stack_40;
                            goto label_32cf68;
                        }
                    }
                }
            }
        }
        x5 = *(void*)(x0);
        x27 = x1 + 0x10000;
        x6 = *(void*)(x27 + 0x78);
        if (x5 < x6 /* unsigned */) {
            x27 = x1 + 0x10000;
            *(void*)(x27 + 0x78) = x5;
        }
        x5 = *(void*)(x0);
        sub_32ad80(x1, x5, 0x40, xzr, xzr);
        x5 = stack_68;
        *(void*)(x5) = xzr;
        *(void*)(x5 + 8)[0] = xzr; *(void*)(x5 + 8)[1] = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_32d01c:
    sub_36bea0(0x2000);
label_32d024:
    sub_36bea0();
label_32d028:
    sub_36bea0(0x2000);
    goto label_32d034;
}

