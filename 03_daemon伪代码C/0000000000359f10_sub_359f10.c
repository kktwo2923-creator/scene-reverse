// sub_359f10 at 0x359f10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359f10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    x0 = sub_358bc0(x0, x1, 2, 1);
    stack_50 = x0;
    stack_40 = x1;
    x4 = stack_48;
    x4 &= 1;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    x0 = sub_35af10(1, xzr, x5 + x4);
    stack_38 = x0;
    x4 = 1;
    sub_358eb0(stack_50, stack_40, 0x23, sp + 0x38, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

