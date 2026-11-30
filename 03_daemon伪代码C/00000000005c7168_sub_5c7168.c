// sub_5c7168 at 0x5c7168, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7168(int64_t x0)
{
    stack_20 = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = sub_5cb280(1, sp);
    x8 = stack_0[0]; x9 = stack_0[1];
    wzr = w0 + 1;
    w10 = 0x3b9aca00;
    x8 *= x10;
    __asm("csinv x21, x8, xzr, ne");
    x0 = sub_36bb30();
    x8 = x0 - x20;
    *(void*)(x19 + x8) = x21;
    x20 = stack_30[0]; x19 = stack_30[1];
    x21 = stack_20;
    return x0;
}

