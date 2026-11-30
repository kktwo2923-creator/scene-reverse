// sub_32c020 at 0x32c020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32c020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_32c2f0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32c128:
    x4 = 0x100b8;
    x4 = x0 + x4;
    stack_90 = x4;
    x4 = x8 - ((uint64_t)x6 >> 13);
    x2 = x4 + 1;
    x4 = x0 + 0x78;
    x3 = *(void*)(x4 + (x3 << 3));
    x27 = *(void*)(x3);
    __asm("lsr x4, x1, #0xf");
    x4 &= 0xfff80;
    x0 = x3 + x4;
    sub_32dad0(x0, x7, x2);
    sub_322bd0(stack_90, stack_60, stack_40);
    x3 = stack_70;
    sub_32d2d0(x3 + 0x40, stack_58, stack_40);
label_32c18c:
    x3 = 1;
    sub_32ad80(stack_a8, stack_b0, stack_b8, x3, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b0 = x1;
    stack_b8 = x2;
    x27 = *(void*)(x0);
    x3 = x1 + (x2 << 13);
    x3 -= 1;
    __asm("lsr x4, x3, #0x16");
    __asm("lsr x5, x1, #0x16");
    stack_60 = x5;
    x6 = x1 & 0x3fffff;
    __asm("ubfx x7, x1, #0xd, #0x9");
    stack_58 = x7;
    __asm("ubfx x8, x3, #0xd, #0x9");
    if (x4 == ((uint64_t)x1 >> 22)) {
        __asm("lsr x3, x1, #0x23");
        if (x3 >= 0x2000 /* unsigned */) {
            sub_36bea0(0x2000);
label_32c1b8:
            x4 = stack_38;
            x3 = x4 + 1;
label_32c1c0:
            x4 = stack_30;
            if (x3 >= ((uint64_t)x4 >> 22) /* unsigned */) {
                __asm("lsr x3, x4, #0x23");
                if (x3 >= 0x2000 /* unsigned */) {
                    sub_36bea0(0x2000);
label_32c2dc:
                    sub_36bea0(0x2000);
label_32c2e4:
                    sub_36bea0(0x2000);
                    goto label_32c2f0;
                } else {
                    x5 = stack_48;
                    x2 = x5 + 1;
                    x5 = stack_88;
                    x3 = *(void*)(x5 + (x3 << 3));
                    x27 = *(void*)(x3);
                    __asm("lsr x4, x4, #0xf");
                    x4 &= 0xfff80;
                    x0 = x3 + x4;
                    sub_32dad0(x0, xzr, x2);
                    sub_322bd0(stack_90, stack_50, stack_40);
                    x3 = stack_78;
                    sub_32d2d0(x3 + 0x40, xzr, stack_40);
                }
            } else {
                __asm("lsr x5, x3, #0xd");
                if (x5 >= 0x2000 /* unsigned */) {
                    goto label_32c2dc;
                } else {
                    x6 = stack_88;
                    x5 = *(void*)(x6 + (x5 << 3));
                    x27 = *(void*)(x5);
                    x7 = x3 & 0x1fff;
                    x5 += (x7 << 7);
                    x0 = xzr;
                    while (true) {
                        if (x0 < 8) {
                            x7 = -1;
                            *(void*)(x5 + (x0 << 3)) = x7;
                            x0 += 1;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    stack_38 = x3;
                    x4 = x5 + 0x40;
                    stack_80 = x4;
                    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
                    *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
                    *(void*)(x4 + 0x20)[0] = xzr; *(void*)(x4 + 0x20)[1] = xzr;
                    *(void*)(x4 + 0x30)[0] = xzr; *(void*)(x4 + 0x30)[1] = xzr;
                    sub_322bd0(stack_90, x3, 0x200);
                    x3 = stack_80;
                    x0 = xzr;
                    while (true) {
                        if (x0 < 8) {
                            x4 = -1;
                            *(void*)(x3 + (x0 << 3)) = x4;
                            x0 += 1;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    goto label_32c1b8;
                }
            }
        } else {
            goto label_32c128;
        }
    } else {
        __asm("lsr x9, x1, #0x23");
        if (x9 >= 0x2000 /* unsigned */) {
            goto label_32c2e4;
        } else {
            stack_30 = x3;
            stack_50 = x4;
            stack_48 = x8;
            x3 = 0x200;
            x2 = x3 - ((uint64_t)x6 >> 13);
            x3 = 0x100b8;
            x3 = x0 + x3;
            stack_90 = x3;
            x3 = x0 + 0x78;
            stack_88 = x3;
            x3 = *(void*)(x3 + (x9 << 3));
            x27 = *(void*)(x3);
            __asm("lsr x4, x1, #0xf");
            x4 &= 0xfff80;
            x0 = x3 + x4;
            sub_32dad0(x0, x7, x2);
            sub_322bd0(stack_90, stack_60, stack_40);
            x3 = stack_68;
            sub_32d2d0(x3 + 0x40, stack_58, stack_40);
            x3 = stack_60;
            x3 += 1;
            goto label_32c1c0;
        }
    }
    goto label_32c18c;
}

