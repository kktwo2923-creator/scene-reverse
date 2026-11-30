// sub_320e60 at 0x320e60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320e60(int64_t x0)
{
    while (true) {
        x27 = *(void*)(x0);
        x1 = x0 + 0x120;
        x2 = x0 + 0x128;
        x3 = x0 + 0x130;
        x4 = x0 + 0x138;
        x1 = *(void*)(x1);
        x2 = *(void*)(x2);
        x3 = *(void*)(x3);
        x5 = x2 - x3;
        x5 = x1 + x5;
        x4 = *(void*)(x4);
        if (x4 >= x5 /* unsigned */) break;
    }
    x1 = x4 - x1;
    x1 = x3 + x1;
    x1 -= x2;
    x2 = x0 + 8;
    x2 = *(void*)(x2);
    x3 = x4 - x2;
    __asm("csel x3, x3, xzr, lo");
    x1 = x3 + x1;
    if (x2 <= x1 /* unsigned */) {
        x0 = *(void*)(x0 + 0x98);
        return x0;
    } else {
        x3 = x2 - x1;
        __asm("lsr x4, x3, #0x1");
        x5 = -0x5c28f5c28f5c28f5;
        __asm("umulh x4, x4, x5");
        __asm("lsr x4, x4, #0x5");
        x4 += (x4 << 1);
        x5 = 0x100000;
        __asm("csel x4, x5, x4, lo");
        if (x4 <= x3 /* unsigned */) {
            x1 += x4;
            x1 = x2 - x1;
            if (x4 <= x1 /* unsigned */) {
                x4 = x1;
            }
        }
        x1 = *(void*)(x0 + 0x98);
        __asm("csel x0, x1, x4, lo");
        return x0;
    }
}

