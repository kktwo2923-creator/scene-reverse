// sub_32bd20 at 0x32bd20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32bd20()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_32c000:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32be2c:
    x4 = 0x100b8;
    x4 = x0 + x4;
    stack_80 = x4;
    x4 = x8 - ((uint64_t)x6 >> 13);
    x2 = x4 + 1;
    x4 = x0 + 0x78;
    x3 = *(void*)(x4 + (x3 << 3));
    x27 = *(void*)(x3);
    __asm("lsr x4, x1, #0xf");
    x4 &= 0xfff80;
    sub_32d400(x3 + x4, x7, x2);
    sub_322cb0(stack_80, stack_70, stack_68, stack_40);
    sub_32ad80(stack_98, stack_a0, stack_a8, 1, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    x4 = *(void*)(x27 + 0x78);
    if (x1 < x4 /* unsigned */) {
        x27 = x0 + 0x10000;
        *(void*)(x27 + 0x78) = x1;
    }
    stack_98 = x0;
    stack_a0 = x1;
    stack_a8 = x2;
    x4 = x1 + (x2 << 13);
    if (x2 == 1) {
        __asm("lsr x4, x1, #0x23");
        if (x4 >= 0x2000 /* unsigned */) {
            sub_36bea0(0x2000);
label_32bf20:
            sub_36bea0(0x2000);
label_32bf28:
            stack_50 = x3;
            x4 = stack_78;
            x4 = *(void*)(x4 + (x5 << 3));
            x27 = *(void*)(x4);
            x5 = x3 & 0x1fff;
            x4 += (x5 << 7);
            *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
            *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
            *(void*)(x4 + 0x20)[0] = xzr; *(void*)(x4 + 0x20)[1] = xzr;
            *(void*)(x4 + 0x30)[0] = xzr; *(void*)(x4 + 0x30)[1] = xzr;
            sub_322cb0(stack_80, x3, xzr, 0x200);
            x4 = stack_50;
            x3 = x4 + 1;
label_32bf74:
            x4 = stack_48;
            if (x3 >= ((uint64_t)x4 >> 22) /* unsigned */) {
                __asm("lsr x3, x4, #0x23");
                if (x3 >= 0x2000 /* unsigned */) {
                    sub_36bea0(0x2000);
label_32bfec:
                    sub_36bea0(0x2000);
label_32bff4:
                    sub_36bea0(0x2000);
                    goto label_32c000;
                } else {
                    x5 = stack_58;
                    x2 = x5 + 1;
                    x5 = stack_78;
                    x3 = *(void*)(x5 + (x3 << 3));
                    x27 = *(void*)(x3);
                    __asm("lsr x4, x4, #0xf");
                    x4 &= 0xfff80;
                    sub_32d400(x3 + x4, xzr, x2);
                    sub_322cb0(stack_80, stack_60, xzr, stack_30);
                }
            } else {
                __asm("lsr x5, x3, #0xd");
                if (x5 < 0x2000 /* unsigned */) {
                    goto label_32bf28;
                } else {
                    goto label_32bfec;
                }
            }
        } else {
            x5 = 0x100b8;
            x5 = x0 + x5;
            __asm("lsr x6, x1, #0x16");
            __asm("ubfx x2, x1, #0xd, #0x9");
            x7 = x0 + 0x78;
            x4 = *(void*)(x7 + (x4 << 3));
            x27 = *(void*)(x4);
            __asm("lsr x7, x1, #0xf");
            x7 &= 0xfff80;
            x4 += x7;
            __asm("ubfx x7, x1, #0x13, #0x3");
            x8 = *(void*)(x4 + (x7 << 3));
            x9 = 1;
            __asm("lsl x9, x9, x2");
            __asm("bic x8, x8, x9");
            *(void*)(x4 + (x7 << 3)) = x8;
            sub_322cb0(x5, x6, x2, 1);
        }
    } else {
        x3 = x4 - 1;
        __asm("lsr x4, x3, #0x16");
        __asm("lsr x5, x1, #0x16");
        stack_70 = x5;
        x6 = x1 & 0x3fffff;
        __asm("ubfx x7, x1, #0xd, #0x9");
        stack_68 = x7;
        __asm("ubfx x8, x3, #0xd, #0x9");
        if (x4 == ((uint64_t)x1 >> 22)) {
            __asm("lsr x3, x1, #0x23");
            if (x3 >= 0x2000 /* unsigned */) {
                goto label_32bf20;
            } else {
                goto label_32be2c;
            }
        } else {
            __asm("lsr x9, x1, #0x23");
            if (x9 >= 0x2000 /* unsigned */) {
                goto label_32bff4;
            } else {
                stack_48 = x3;
                stack_60 = x4;
                stack_58 = x8;
                x3 = 0x200;
                x2 = x3 - ((uint64_t)x6 >> 13);
                x3 = 0x100b8;
                x3 = x0 + x3;
                stack_80 = x3;
                x3 = x0 + 0x78;
                stack_78 = x3;
                x3 = *(void*)(x3 + (x9 << 3));
                x27 = *(void*)(x3);
                __asm("lsr x4, x1, #0xf");
                x4 &= 0xfff80;
                sub_32d400(x3 + x4, x7, x2);
                sub_322cb0(stack_80, stack_70, stack_68, stack_38);
                x3 = stack_70;
                x3 += 1;
                goto label_32bf74;
            }
        }
    }
    sub_32ad80(stack_98, stack_a0, stack_a8, 1, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

