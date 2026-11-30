// sub_35a010 at 0x35a010, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a010()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            w4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    stack_98 = x0;
    stack_a8 = x2;
    stack_b0 = x3;
    stack_b8 = w4;
    stack_58 = x1;
    x27 = *(void*)(x2);
    x4 = x2 + 0x198;
    x5 = -0x5555555555555555;
    __asm("umulh x5, x1, x5");
    x6 = x5 & -2;
    x5 = x6 + ((uint64_t)x5 >> 1);
    x5 = x1 - x5;
    x4 += (x5 << 2);
    x5 = x1 & 1;
    stack_50 = x5;
    x5 = 1;
    x0 = sub_358bc0(x0, x1, 2, 1, x4, w5);
    stack_78 = x0;
    stack_48 = x1;
    x0 = sub_358f60(stack_80, stack_58, stack_b0);
    stack_40 = x0;
    w4 = stack_b8;
    x4 = 0x2f;
    x5 = 14;
    __asm("csel x4, x4, x5, ne");
    stack_3f = w4;
    x4 = stack_50;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    sub_35af10(2, xzr, x5 + x4);
    x3 = sp + 0x60;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16) = xzr;
    x4 = stack_a8;
    x4 = *(void*)(x4 + 0x98);
    stack_60 = x4;
    x4 = stack_40;
    stack_68[0] = x4; stack_68[1] = x0;
    x4 = 3;
    sub_358eb0(stack_78, stack_48, stack_3f, x3, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

