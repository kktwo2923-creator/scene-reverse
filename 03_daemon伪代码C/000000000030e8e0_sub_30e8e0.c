// sub_30e8e0 at 0x30e8e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e8e0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_30 = x30;
    stack_8 = x29;
    x4 = *(void*)(x0 + 8);
    sub_30eff0(x1, x2, x4, x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

