// sub_32ead0 at 0x32ead0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ead0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x668);
    x3 = 0x5f89e29b87429bd1;
    x2 -= x3;
    x3 = -0x18fc812e5f4bd725;
    x3 ^= x2;
    __asm("umulh x4, x2, x3");
    x3 = x2 * x3;
    x3 ^= x4;
    *(void*)(x1 + 0x668) = x2;
    __asm("ubfx x1, x3, #0x1d, #0x3");
    if (w1 != 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_36c7b0();
        x0 = stack_8;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

