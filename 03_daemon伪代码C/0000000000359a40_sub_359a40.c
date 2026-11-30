// sub_359a40 at 0x359a40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359a40()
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
    stack_70 = x30;
    stack_8 = x29;
    x0 = sub_358bc0(x0, x1, 2, 1);
    stack_60 = x0;
    stack_50 = x1;
    x4 = stack_58;
    x4 &= 1;
    x4 = 0x130;
    __asm("csel x4, x4, xzr, ne");
    x5 += 0xc20;
    x0 = sub_35af10(3, xzr, x5 + x4);
    stack_40[0] = xzr; stack_40[1] = xzr;
    x4 = *(uint64_t*)0x6bd550;
    stack_40[0] = x4; stack_40[1] = x0;
    x4 = 2;
    sub_358eb0(stack_60, stack_50, 0x1d, sp + 0x40, x4, x4);
    x4 = *(uint64_t*)0x6bd550;
    x4 += 1;
    *(uint64_t*)0x6bd550 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

