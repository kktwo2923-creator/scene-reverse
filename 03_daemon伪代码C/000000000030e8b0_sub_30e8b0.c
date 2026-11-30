// sub_30e8b0 at 0x30e8b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e8b0(int64_t x0, int64_t x1)
{
    stack_30 = x30;
    stack_8 = x29;
    sub_30eff0(x1, xzr, *(void*)(x0 + 8), x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

