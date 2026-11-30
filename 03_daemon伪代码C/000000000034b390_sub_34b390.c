// sub_34b390 at 0x34b390, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34b390(int64_t x0, int64_t x1, int64_t x2)
{
    x3 = *(void*)(x0 + 8);
    x4 = *(void*)(x3 + 0x1b0);
    x5 = x4 - 16;
    x4 -= 0x18;
    *(void*)(x3 + 0x1b0) = x5;
    x3 = *(void*)(x0 + 8);
    x3 = *(void*)(x3 + 0x1a8);
    *(void*)(x5) = x3;
    x3 = *(void*)(x0 + 8);
    x3 = *(void*)(x3 + 0x1a0);
    *(void*)(x4) = x3;
    x3 = *(void*)(x0 + 8);
    *(void*)(x3 + 0x1a8) = x2;
    x0 = *(void*)(x0 + 8);
    *(void*)(x0 + 0x1b8) = x1;
    return x0;
}

