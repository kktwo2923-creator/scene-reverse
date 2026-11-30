// sub_334d00 at 0x334d00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334d00(int64_t x0)
{
    x1 = *(void*)(x26 + 8);
    x2 = *(void*)(x0 + 0x188);
    __asm("cset x0, eq");
    return x0;
}

