// sub_32bb70 at 0x32bb70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32bb70()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_32bd00:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32bc24:
    __asm("lsl x3, x0, #0xd");
    __asm("lsl x4, x1, #0xd");
    x5 = stack_30;
    x3 += (x5 << 22);
    x4 += (x5 << 22);
label_32bc80:
    stack_30 = x3;
    sub_32b220(stack_48, x3, stack_50, x3, x4);
    x3 = stack_48;
    x27 = x3 + 0x10000;
    x4 = *(void*)(x27 + 0x78);
    x5 = stack_28;
    if (x5 > x4 /* unsigned */) {
        x27 = x3 + 0x10000;
        *(void*)(x27 + 0x78) = x5;
    }
    x1 = x0;
    x0 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    x3 = *(void*)(x27 + 0x78);
    x27 = x0 + 0x10000;
    x4 = *(void*)(x27 + 0x88);
    if (x4 <= ((uint64_t)x3 >> 22) /* unsigned */) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_48 = x0;
        stack_50 = x1;
        x4 = x3 & 0x3fffff;
        x5 = 0x200;
        x4 = x5 - ((uint64_t)x4 >> 13);
        if (x1 > x4 /* unsigned */) {
label_32bc3c:
            x0 = sub_32b600();
            if (x0 != 0) {
                x3 = x0;
                x4 = x1;
                goto label_32bc80;
            } else {
                x2 = stack_50;
                if (x2 == 1) {
                    x2 = *(uint64_t*)0x697470;
                    x3 = stack_48;
                    x27 = x3 + 0x10000;
                    *(void*)(x27 + 0x78) = x2;
                }
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x4 = *(void*)(x0 + 0x60)[0]; x5 = *(void*)(x0 + 0x60)[1];
            __asm("lsr x6, x3, #0x16");
            if (x5 <= ((uint64_t)x3 >> 22) /* unsigned */) {
label_32bcf8:
                sub_36bea0();
                goto label_32bd00;
            } else {
                x4 = *(void*)(x4 + (x6 << 3));
                if (((x4 >> 63) & 1) == 0) {
                    __asm("ubfx x4, x4, #0x15, #0x15");
                } else {
                    x4 = 0x200000;
                }
                if (x1 > x4 /* unsigned */) {
                    goto label_32bc3c;
                } else {
                    __asm("lsr x4, x3, #0x23");
                    if (x4 >= 0x2000 /* unsigned */) {
label_32bcf0:
                        sub_36bea0(0x2000);
                        goto label_32bcf8;
                    } else {
                        __asm("ubfx x2, x3, #0xd, #0x9");
                        x5 = x0 + 0x78;
                        x4 = *(void*)(x5 + (x4 << 3));
                        x27 = *(void*)(x4);
                        __asm("lsr x3, x3, #0xf");
                        x3 &= 0xfff80;
                        x0 = sub_32d860(x4 + x3, x1, x2, x3, x4, x5, x6);
                        xzr = x0 + 1;
                        if (xzr == 0) {
                            sub_365130("", 16);
                            goto label_32bcf0;
                        } else {
                            goto label_32bc24;
                        }
                    }
                }
            }
        }
    }
}

