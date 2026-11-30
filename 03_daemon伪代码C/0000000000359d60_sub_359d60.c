// sub_359d60 at 0x359d60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359d60()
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
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    x4 = *(void*)(x0 + 0xd0);
    x27 = *(void*)(x4);
    x27 = x4 + 0x1000;
    w5 = *(void*)(x27 + 0x200);
    if (((w5 >> 0) & 1) != 0) {
        x5 = *(void*)(x4 + 0x1208);
        if (x5 == 0) {
            stack_88 = x2;
            x0 = sub_358bc0(x0, x1, 2, 1, x4);
            stack_58 = x0;
            stack_40 = x1;
            x4 = stack_48;
            x4 &= 1;
            x4 = 0x130;
            __asm("csel x4, x4, xzr, ne");
            x5 += 0xc20;
            x0 = sub_35af10(1, xzr, x5 + x4);
            stack_50 = x0;
            x4 = 1;
            sub_358eb0(stack_58, stack_40, 0x20, sp + 0x50, x4, x4);
            x4 = 1;
            x5 = stack_60;
            x27 = x5 + 0x1000;
            *(void*)(x27 + 0x201) = w4;
            x2 = stack_88;
            x4 = x5;
        }
        x0 = *(void*)(x4 + 0x1208);
        x0 += x2;
        *(void*)(x4 + 0x1208) = x0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

