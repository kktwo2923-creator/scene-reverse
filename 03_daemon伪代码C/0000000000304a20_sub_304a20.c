// sub_304a20 at 0x304a20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304a20()
{
    x0 = *(void*)(x26 + 16);
    x1 = *(void*)(x0 + 0x150);
    x1 -= 1;
    *(void*)(x0 + 0x150) = x1;
    return x0;
}

