// sub_30f5d0 at 0x30f5d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f5d0(int64_t x0)
{
    x2 = *(void*)(x0 + 0x68);
    x3 = *(void*)(x0 + 0x18)[0]; x4 = *(void*)(x0 + 0x18)[1];
    __asm("lsl x5, x4, #0xd");
    x4 = x3 + (x4 << 13);
    x6 = x2 - 16;
    x4 -= ((uint64_t)x5 >> 6);
    if (x6 <= 0x1f0 /* unsigned */) {
        x4 -= 0x80;
    }
    x1 -= x3;
    __asm("lsr x3, x1, #0x9");
    __asm("ubfx x5, x1, #0x3, #0x6");
    x6 = x3 + 1;
    x7 = x5 + ((uint64_t)x2 >> 3);
    x3 = x4 + (x3 << 3);
    __asm("lsr x1, x1, #0x3");
    x4 += (x6 << 3);
    if (x7 <= 0x40 /* unsigned */) {
        __asm("lsr x2, x2, #0x3");
        x3 = *(void*)(x3);
        __asm("lsr x3, x3, x1");
        x4 = 1;
        __asm("lsl x4, x4, x2");
        __asm("csel x2, x4, xzr, lo");
        x2 -= 1;
        x1 = x2 & x3;
    } else {
        x2 = 0x40;
        x2 -= x5;
        x5 = x7 - 0x40;
        x3 = *(void*)(x3);
        __asm("lsr x1, x3, x1");
        x3 = 1;
        __asm("lsl x3, x3, x5");
        x4 = *(void*)(x4);
        __asm("csel x3, x3, xzr, lo");
        x3 -= 1;
        x3 &= x4;
        __asm("lsl x3, x3, x2");
        __asm("csel x2, x3, xzr, lo");
        x1 |= x2;
    }
    x0 = x1;
    return x0;
}

