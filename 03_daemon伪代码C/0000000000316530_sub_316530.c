// sub_316530 at 0x316530, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_316530(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0 + 0x30);
    x3 = *(void*)(x0);
    x2 -= x3;
    *(void*)(x0 + 0x30) = x2;
    x2 = *(void*)(x0 + 0x18);
    *(void*)(x1) = x2;
    *(void*)(x0 + 0x18) = x1;
    return;
}

