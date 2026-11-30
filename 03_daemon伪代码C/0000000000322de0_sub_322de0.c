// sub_322de0 at 0x322de0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_322de0(int64_t x0)
{
    w1 = *(void*)(x0 + 0x48);
    x1 += 1;
    *(void*)(x0 + 0x48) = w1;
    x1 = x0 + 0x30;
    x2 = *(void*)(x1);
    x3 = *(void*)(x0 + 0x40);
    __asm("cneg x2, x2, lt");
    if (x2 < x3 /* unsigned */) {
        x2 = xzr - x3;
        *(void*)(x1) = x2;
    }
    x1 = *(uint64_t*)0x6e57d8;
    *(void*)(x0 + 0x40) = x1;
    return;
}

