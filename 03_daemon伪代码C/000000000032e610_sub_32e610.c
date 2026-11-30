// sub_32e610 at 0x32e610, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32e610(int64_t x1)
{
    if (x1 <= 0) {
        x0 = xzr;
        return x0;
    } else {
        if (x1 <= x0) {
            x1 = xzr;
        } else {
            x2 = *(void*)(x28 + 0x30);
            x3 = *(void*)(x2 + 0x668);
            x4 = 0x5f89e29b87429bd1;
            x3 -= x4;
            x5 = -0x18fc812e5f4bd725;
            x6 = x3 ^ x5;
            __asm("umulh x7, x3, x6");
            x6 = x3 * x6;
            x6 ^= x7;
            *(void*)(x2 + 0x668) = x3;
            x2 = *(void*)(x28 + 0x30);
            x3 = *(void*)(x2 + 0x668);
            x3 -= x4;
            x4 = x3 ^ x5;
            __asm("umulh x5, x3, x4");
            x4 = x3 * x4;
            x4 ^= x5;
            x4 ^= (x6 << 31);
            __asm("udiv x27, x4, x1");
            x1 = x27 * x1;
            *(void*)(x2 + 0x668) = x3;
            __asm("cset x1, lt");
        }
        if (((w1 >> 0) & 1) == 0) {
            x0 = 1;
            return x0;
        } else {
            x0 = xzr;
            return x0;
        }
    }
}

