// sub_36c650 at 0x36c650, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c650()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x8 = 0x6b;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

