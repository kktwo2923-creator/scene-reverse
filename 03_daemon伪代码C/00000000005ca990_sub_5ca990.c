// sub_5ca990 at 0x5ca990, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca990(int64_t x0)
{
    stack_10[0] = x20; stack_10[1] = x19;
    x19 = *(void*)(x0);
    x20 = *(void*)(x0 + 16);
    sub_5cb360();
    sub_5ca2b0(x20, *(uint64_t*)0x6e5568, x19);
    x0 = xzr;
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

