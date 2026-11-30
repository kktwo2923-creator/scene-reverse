// sub_31f760 at 0x31f760, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f760(int64_t x1, int64_t x2, int64_t x3)
{
    x1 = x2 - x1;
    __asm("ubfx x2, x1, #0x3, #0x6");
    x4 = x2 + ((uint64_t)x3 >> 3);
    __asm("lsr x5, x1, #0x9");
    __asm("lsr x1, x1, #0x3");
    if (x4 <= 0x40 /* unsigned */) {
        __asm("lsr x2, x3, #0x3");
        x3 = *(void*)(x0 + (x5 << 3));
        __asm("lsr x3, x3, x1");
        x4 = 1;
        __asm("lsl x4, x4, x2");
        __asm("csel x2, x4, xzr, lo");
        x2 -= 1;
        x1 = x2 & x3;
    } else {
        x3 = x5 + 1;
        x6 = 0x40;
        x2 = x6 - x2;
        x4 -= 0x40;
        x5 = *(void*)(x0 + (x5 << 3));
        __asm("lsr x1, x5, x1");
        x3 = *(void*)(x0 + (x3 << 3));
        x5 = 1;
        __asm("lsl x5, x5, x4");
        __asm("csel x4, x5, xzr, lo");
        x4 -= 1;
        x3 = x4 & x3;
        __asm("lsl x3, x3, x2");
        __asm("csel x2, x3, xzr, lo");
        x1 |= x2;
    }
    x0 = x1;
    return x0;
}

