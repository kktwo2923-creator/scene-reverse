// sub_321030 at 0x321030, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321030(int64_t x0, int64_t x1)
{
    x27 = *(void*)(x0);
    if (((w1 >> 0) & 1) == 0) {
        x1 = x0 + 0x68;
        x2 = x0 + 0x50;
        x1 = *(void*)(x1);
        x1 += 0x100000;
        *(void*)(x2) = x1;
    } else {
        x1 = x0 + 0x50;
        *(void*)(x1) = xzr;
    }
    w1 = *(void*)(x0);
    if (((w1 >> 31) & 1) != 0) {
        x1 = -1;
    } else {
        __asm("sxtw x1, w1");
        x2 = x0 + 0x80;
        x3 = x0 + 0x90;
        x2 = *(void*)(x2);
        x3 = *(void*)(x3);
        x4 = *(void*)(x0 + 0x98);
        x2 = x4 + x2;
        x2 += x3;
        x1 = x2 * x1;
        __asm("lsr x1, x1, #0x1");
        x2 = -0x5c28f5c28f5c28f5;
        __asm("umulh x1, x1, x2");
        x1 = x4 + ((uint64_t)x1 >> 5);
    }
    x2 = *(void*)(x0 + 16);
    x3 = x0 + 0x48;
    x4 = x0 + 0x80;
    x5 = x0 + 0x90;
    x6 = x0 + 0x18;
    __asm("csel x1, x2, x1, lo");
    *(void*)(x3) = x1;
    x1 = *(void*)(x4);
    x2 = *(void*)(x5);
    0 = *(void*)(x0 + 0x20);
    __asm("fmov d1, #0.75");
    __asm("fmul d0, d1, d0");
    __asm("fmov d1, #4.0");
    __asm("fmul d0, d1, d0");
    x0 = *(void*)(x0 + 0x78);
    x0 += x1;
    x0 += x2;
    __asm("ucvtf d1, x0");
    __asm("fmul d0, d1, d0");
    __asm("fcvtzu x0, d0");
    *(void*)(x6) = x0;
    return x0;
}

