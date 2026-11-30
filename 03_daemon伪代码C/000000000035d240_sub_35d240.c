// sub_35d240 at 0x35d240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35d240(int64_t x0, int64_t x1)
{
    stack_8 = x0;
    x4 = x1 & 7;
    x5 = 1;
    __asm("lsl x6, x5, x4");
    x6 -= 1;
    x0 += ((uint64_t)x1 >> 3);
    w1 = *(void*)(x0);
    x1 = x6 & x1;
    while (true) {
        if (x3 > 8 /* unsigned */) {
            w6 = *(void*)(x2);
            __asm("lsl x6, x6, x4");
            x6 = x1 | x6;
            *(void*)(x0) = w6;
            __asm("lsr x1, x6, #0x8");
            x3 -= 8;
            x2 += 1;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    w2 = *(void*)(x2);
    __asm("lsl x5, x5, x3");
    x5 -= 1;
    x2 = x5 & x2;
    __asm("lsl x2, x2, x4");
    x3 = x4 + x3;
    x1 |= x2;
    if (x3 > 8 /* unsigned */) {
        *(void*)(x0) = w1;
        __asm("lsr x1, x1, #0x8");
        x3 -= 8;
        x0 += 1;
    }
    w2 = *(void*)(x0);
    x4 = 1;
    __asm("lsl x4, x4, x3");
    __asm("csel x3, x4, xzr, lo");
    x3 = xzr - x3;
    x2 &= x3;
    x1 = x2 | x1;
    *(void*)(x0) = w1;
    return x0;
}

