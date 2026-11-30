// sub_35a4b0 at 0x35a4b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a4b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    stack_a0 = x3;
    stack_50 = x1;
    sub_35a5b0(x0, x1, x2, x1);
    x0 = sub_358bc0(stack_70, stack_50, 2, 1);
    stack_70 = x0;
    stack_48 = x1;
    x4 = stack_98;
    x27 = *(void*)(x4);
    x4 += 0x1a8;
    x5 = stack_50;
    x5 &= 1;
    x6 = *(void*)(x4 + (x5 << 3));
    x6 += 1;
    stack_40 = x6;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    sub_35af10(stack_a0, xzr, x5 + x4, x3, x4, x5, x6);
    x3 = sp + 0x58;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16) = xzr;
    x4 = stack_98;
    x4 = *(void*)(x4 + 0x98);
    stack_58 = x4;
    x4 = stack_40;
    stack_60[0] = x4; stack_60[1] = x0;
    x4 = 3;
    sub_358eb0(stack_70, stack_48, 0x15, x3, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

