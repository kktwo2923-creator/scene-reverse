// sub_330a50 at 0x330a50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_330a50(int64_t x0)
{
    x1 = x0 + 16;
    x2 = x1 + 0x1000;
    *(void*)(x0)[0] = x1; *(void*)(x0)[1] = x2;
    return;
}

