// sub_35a6f0 at 0x35a6f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a6f0()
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
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    x4 = *(void*)(x0 + 0xd0);
    x5 = *(void*)(x0 + 0x40);
    x27 = *(void*)(x4);
    x6 = 0x11e8;
    x6 = x4 + x6;
    stack_70 = x6;
    x6 = x1 & 1;
    x0 = sub_358bc0(x0, x1, 2, 1, x4, x5, x6);
    stack_68 = x0;
    stack_48 = x1;
    x4 = stack_50;
    x5 = stack_70;
    x6 = *(void*)(x5 + (x4 << 3));
    x6 += 1;
    stack_40 = x6;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    x0 = sub_35af10(1, xzr, x5 + x4, x3, x4, x5, x6);
    x4 = stack_40;
    stack_58[0] = x4; stack_58[1] = x0;
    x4 = 2;
    sub_358eb0(stack_68, stack_48, 0x16, sp + 0x58, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

