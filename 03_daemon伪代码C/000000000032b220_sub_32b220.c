// sub_32b220 at 0x32b220, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32b220()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_32b528:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32b330:
    x4 = 0x100b8;
    x4 = x0 + x4;
    stack_a0 = x4;
    x4 = x8 - ((uint64_t)x6 >> 13);
    x2 = x4 + 1;
    x4 = x0 + 0x78;
    x3 = *(void*)(x4 + (x3 << 3));
    x27 = *(void*)(x3);
    __asm("lsr x4, x1, #0xf");
    x4 &= 0xfff80;
    x3 += x4;
    stack_80 = x3;
    x0 = sub_32d560(x3 + 0x40, x7, x2);
    stack_40 = x0;
    sub_32dad0(stack_80, stack_60, stack_48);
    sub_322bd0(stack_a0, stack_68, stack_48);
    x0 = stack_40;
label_32b39c:
    stack_28 = x0;
    x3 = 1;
    sub_32ad80(stack_b8, stack_c0, stack_c8, x3, x3);
    x5 = stack_28;
    __asm("lsl x0, x5, #0xd");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_b0 = x30;
    stack_8 = x29;
    stack_b8 = x0;
    stack_c0 = x1;
    stack_c8 = x2;
    x27 = *(void*)(x0);
    x3 = x1 + (x2 << 13);
    x3 -= 1;
    __asm("lsr x4, x3, #0x16");
    __asm("lsr x5, x1, #0x16");
    stack_68 = x5;
    x6 = x1 & 0x3fffff;
    __asm("ubfx x7, x1, #0xd, #0x9");
    stack_60 = x7;
    __asm("ubfx x8, x3, #0xd, #0x9");
    if (x4 == ((uint64_t)x1 >> 22)) {
        __asm("lsr x3, x1, #0x23");
        if (x3 >= 0x2000 /* unsigned */) {
            sub_36bea0(0x2000);
label_32b3d4:
            stack_28 = x3;
            x3 = stack_90;
            *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
            *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
            *(void*)(x3 + 0x20)[0] = xzr; *(void*)(x3 + 0x20)[1] = xzr;
            *(void*)(x3 + 0x30)[0] = xzr; *(void*)(x3 + 0x30)[1] = xzr;
            sub_322bd0(stack_a0, stack_38, 0x200);
            x3 = stack_38;
            x3 += 1;
            x0 = stack_28;
label_32b40c:
            stack_28 = x0;
            x4 = stack_30;
            if (x3 >= ((uint64_t)x4 >> 22) /* unsigned */) {
                __asm("lsr x3, x4, #0x23");
                if (x3 >= 0x2000 /* unsigned */) {
                    sub_36bea0(0x2000);
label_32b514:
                    sub_36bea0(0x2000);
label_32b51c:
                    sub_36bea0(0x2000);
                    goto label_32b528;
                } else {
                    x5 = stack_50;
                    x2 = x5 + 1;
                    x5 = stack_98;
                    x3 = *(void*)(x5 + (x3 << 3));
                    x27 = *(void*)(x3);
                    __asm("lsr x4, x4, #0xf");
                    x4 &= 0xfff80;
                    x3 += x4;
                    stack_88 = x3;
                    x0 = sub_32d560(x3 + 0x40, xzr, x2);
                    stack_40 = x0;
                    sub_32dad0(stack_88, xzr, stack_48);
                    sub_322bd0(stack_a0, stack_58, stack_48);
                    x3 = stack_28;
                    x4 = stack_40;
                    x0 = x3 + x4;
                }
            } else {
                __asm("lsr x5, x3, #0xd");
                if (x5 >= 0x2000 /* unsigned */) {
                    goto label_32b514;
                } else {
                    stack_38 = x3;
                    x4 = stack_98;
                    x4 = *(void*)(x4 + (x5 << 3));
                    x27 = *(void*)(x4);
                    x3 &= 0x1fff;
                    x3 = x4 + (x3 << 7);
                    stack_70 = x3;
                    x0 = x3 + 0x40;
                    x0 = sub_32d560(x0, xzr, 0x200);
                    x3 = stack_28;
                    x3 += x0;
                    x4 = stack_70;
                    x0 = xzr;
                    while (true) {
                        if (x0 < 8) {
                            x5 = -1;
                            *(void*)(x4 + (x0 << 3)) = x5;
                            x0 += 1;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    goto label_32b3d4;
                }
            }
        } else {
            goto label_32b330;
        }
    } else {
        __asm("lsr x9, x1, #0x23");
        if (x9 >= 0x2000 /* unsigned */) {
            goto label_32b51c;
        } else {
            stack_30 = x3;
            stack_58 = x4;
            stack_50 = x8;
            x3 = 0x200;
            x2 = x3 - ((uint64_t)x6 >> 13);
            x3 = 0x100b8;
            x3 = x0 + x3;
            stack_a0 = x3;
            x3 = x0 + 0x78;
            stack_98 = x3;
            x3 = *(void*)(x3 + (x9 << 3));
            x27 = *(void*)(x3);
            __asm("lsr x4, x1, #0xf");
            x4 &= 0xfff80;
            x3 += x4;
            stack_78 = x3;
            x0 = sub_32d560(x3 + 0x40, x7, x2);
            stack_40 = x0;
            sub_32dad0(stack_78, stack_60, stack_48);
            sub_322bd0(stack_a0, stack_68, stack_48);
            x3 = stack_68;
            x3 += 1;
            x0 = stack_40;
            goto label_32b40c;
        }
    }
    goto label_32b39c;
}

