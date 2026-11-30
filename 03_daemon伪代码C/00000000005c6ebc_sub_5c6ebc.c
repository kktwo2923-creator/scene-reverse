// sub_5c6ebc at 0x5c6ebc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6ebc()
{
    x0 = sub_5cb280(1, sp);
    x8 = stack_0[0]; x9 = stack_0[1];
    wzr = w0 + 1;
    w10 = 0x3b9aca00;
    x8 *= x10;
    __asm("csinv x0, x8, xzr, ne");
    return x0;
}

