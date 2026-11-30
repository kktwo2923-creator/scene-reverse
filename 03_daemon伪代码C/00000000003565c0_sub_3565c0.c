// sub_3565c0 at 0x3565c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3565c0()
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
    stack_70 = x30;
    stack_8 = x29;
    stack_88 = x2;
    stack_90 = x3;
    x0 = sub_358bc0(x0, x1, 2, 1);
    stack_60 = x0;
    stack_40 = x1;
    x4 = *(uint64_t*)0x6be558;
    x5 = stack_88;
    x4 = x5 - x4;
    __asm("lsr x4, x4, #0x3");
    stack_38 = x4;
    x4 = stack_48;
    x4 &= 1;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0x100;
    x0 = sub_35caa0(x5 + x4, stack_90);
    x4 = stack_38;
    stack_50[0] = x4; stack_50[1] = x0;
    x4 = 2;
    sub_358eb0(stack_60, stack_40, -0x7c, sp + 0x50, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

