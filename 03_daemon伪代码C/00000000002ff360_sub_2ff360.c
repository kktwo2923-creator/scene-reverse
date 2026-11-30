// sub_2ff360 at 0x2ff360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2ff360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    stack_90 = x1;
    stack_98 = x2;
    w4 = *(void*)(x0 + 6);
    stack_36 = w4;
    x3 = x4 + 1;
    x0 = sub_2fdc20(x1, 0x400, -1, w3);
    stack_58 = x0;
    x0 = sub_2fdc20(stack_90, 0x400, -1, stack_37);
    stack_50 = x0;
    x4 = 0x3f;
    w5 = stack_36;
    x4 -= x5;
    x5 = 1;
    __asm("lsl x5, x5, x4");
    __asm("ubfx x4, x4, #0x0, #0x8");
    __asm("csel x4, x5, xzr, lo");
    stack_38 = x4;
    x5 = stack_88;
    x6 = stack_90;
    x1 = xzr;
    while (true) {
        x7 = *(void*)(x5 + 0x18);
        if (x1 > x7 /* unsigned */) {
            break;
        } else {
            stack_48 = x1;
            x7 = *(void*)(x6 + 0x50);
            x8 = *(void*)(x5 + 16);
            x7 *= x1;
            stack_68 = x7;
            x2 = xzr;
            while (true) {
                if (x2 >= 8 /* unsigned */) {
                    break;
                } else {
                    x7 = stack_68;
                    w8 = *(void*)(x7 + x2);
                    if (((w8 >> 7) & 1) == 0) {
                        x3 = *(void*)(x6 + 0x58);
                        x3 = x2 * x3;
                        x8 = x3 + 8;
                        x9 = x8 + x7;
                        w10 = *(void*)(x6 + 0x68);
                        if (((w10 >> 2) & 1) != 0) {
                            x9 = *(void*)(x7 + x8);
                        }
                        stack_40 = x2;
                        x8 = *(void*)(x6 + 0x60);
                        x3 += x8;
                        x3 += 8;
                        x8 = x3 + x7;
                        if (((w10 >> 3) & 1) != 0) {
                            x8 = *(void*)(x7 + x3);
                        }
                        stack_70 = x8;
                        stack_60 = x9;
                        x26 = *(void*)(x6 + 0x48);
                        x3 = stack_98;
                        x0 = (*x2)(x9, *(void*)(x3 + 8), *(void*)(x26));
                        x2 = stack_38;
                        x2 = x0 & x2;
                        x2 = stack_58;
                        x3 = stack_50;
                        __asm("csel x2, x2, x3, eq");
                        x5 = x0;
                        sub_2fdff0(x2, stack_90, x5, stack_60, stack_70);
                        x0 = stack_50;
                        x1 = stack_48;
                        x2 = stack_40;
                        x4 = stack_38;
                        x5 = stack_88;
                        x6 = stack_90;
                    }
                    x2 += 1;
                    continue;
                }
                break;
            }
            x1 += 1;
            continue;
        }
        break;
    }
    sub_2fc160(stack_98, x5, stack_58, x0);
    x4 = -1;
    x5 = stack_88;
    *(void*)(x5 + 8) = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

