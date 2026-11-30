// sub_32d050 at 0x32d050, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d050()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_32d2b4:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32d0c0:
    x7 = stack_88;
    x8 = x7 + 0x78;
    x5 = *(void*)(x8 + (x5 << 3));
    x27 = *(void*)(x5);
    __asm("lsr x8, x0, #0xf");
    x8 &= 0xfff80;
    x5 += x8;
    x8 = x5 + 0x40;
    __asm("ubfx x9, x0, #0x13, #0x3");
    x10 = *(void*)(x5 + (x9 << 3));
    __asm("mvn x10, x10");
    __asm("lsr x6, x0, #0x16");
    x11 = x0 & -0x80000;
    x8 = *(void*)(x8 + (x9 << 3));
label_32d1b8:
    stack_30 = x8;
    stack_40 = x10;
    stack_48 = x11;
    stack_38 = x6;
    x6 = x5 + 0x40;
    x8 = x10 & x8;
    x9 = 0x100b8;
    x9 = x7 + x9;
    stack_70 = x9;
    __asm("fmov d0, x10");
    __asm("cnt v0.8b, v0.8b");
    __asm("uaddlv h0, v0.8b");
    __asm("fmov x9, d0");
    stack_50 = x9;
    x9 = x11 + 0x7e000;
    stack_60 = x9;
    __asm("ubfx x9, x11, #0x13, #0x3");
    x12 = *(void*)(x5 + (x9 << 3));
    x10 = x12 | x10;
    *(void*)(x5 + (x9 << 3)) = x10;
    x5 = *(void*)(x6 + (x9 << 3));
    __asm("bic x5, x5, x8");
    sub_32ad80(x7, x11, 0x40, xzr, 1, x5);
    sub_322bd0(stack_70, stack_38, stack_50);
    x5 = stack_60;
    x6 = stack_88;
    x27 = x6 + 0x10000;
    *(void*)(x27 + 0x78) = x5;
    x0 = stack_48;
    x1 = stack_40;
    x2 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    x3 = *(void*)(x27 + 0x78);
    x27 = x0 + 0x10000;
    x4 = *(void*)(x27 + 0x88);
    if (x4 <= ((uint64_t)x3 >> 22) /* unsigned */) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x0 + 0x60)[0]; x5 = *(void*)(x0 + 0x60)[1];
        __asm("lsr x6, x3, #0x16");
        if (x5 <= ((uint64_t)x3 >> 22) /* unsigned */) {
label_32d2ac:
            sub_36bea0();
            goto label_32d2b4;
        } else {
            stack_88 = x0;
            x4 = *(void*)(x4 + (x6 << 3));
            if (x4 != 0) {
                __asm("lsr x4, x3, #0x23");
                if (x4 >= 0x2000 /* unsigned */) {
label_32d29c:
                    sub_36bea0(0x2000);
label_32d2a4:
                    sub_36bea0(0x2000);
                    goto label_32d2ac;
                } else {
                    stack_58 = x3;
                    x5 = x0 + 0x78;
                    x4 = *(void*)(x5 + (x4 << 3));
                    x27 = *(void*)(x4);
                    __asm("lsr x5, x3, #0xf");
                    x5 &= 0xfff80;
                    x0 = x4 + x5;
                    __asm("ubfx x2, x3, #0xd, #0x9");
                    x0 = sub_32d860(x0, 1, x2, x3, x4, x5, x6);
                    xzr = x0 + 1;
                    if (xzr == 0) {
label_32d28c:
                        sub_365130("", 16);
                        goto label_32d29c;
                    } else {
                        __asm("lsr x5, x0, #0x6");
                        if (x5 >= 8 /* unsigned */) {
                            sub_36bea0();
                            goto label_32d28c;
                        } else {
                            x7 = stack_68;
                            x9 = x7 + 0x40;
                            x12 = stack_58;
                            x12 &= -0x400000;
                            x13 = x0 & -0x40;
                            x14 = *(void*)(x7 + (x5 << 3));
                            x11 = x12 + (x13 << 13);
                            __asm("mvn x10, x14");
                            x8 = *(void*)(x9 + (x5 << 3));
                            x7 = stack_88;
                            x5 = stack_68;
                            x6 = stack_60;
                            goto label_32d1b8;
                        }
                    }
                }
            } else {
                x0 = sub_32b600(x0, 1);
                if (x0 == 0) {
                    x3 = *(uint64_t*)0x698470;
                    x4 = stack_88;
                    x27 = x4 + 0x10000;
                    *(void*)(x27 + 0x78) = x3;
                    x0 = xzr;
                    x1 = xzr;
                    x2 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    __asm("lsr x5, x0, #0x23");
                    if (x5 >= 0x2000 /* unsigned */) {
                        goto label_32d2a4;
                    } else {
                        goto label_32d0c0;
                    }
                }
            }
        }
    }
}

