// sub_35ab80 at 0x35ab80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ab80()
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
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x2);
    x6 = x2 + 0x198;
    x7 = -0x5555555555555555;
    __asm("umulh x7, x1, x7");
    x8 = x7 & -2;
    x7 = x8 + ((uint64_t)x7 >> 1);
    x7 = x1 - x7;
    x6 += (x7 << 2);
    x7 = 1;
    stack_40 = xzr;
    x6 = *(void*)(x2 + 0x98);
    x4 = 1;
    sub_358eb0(x0, x1, 15, sp + 0x40, x4, x4, x6, w7);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

