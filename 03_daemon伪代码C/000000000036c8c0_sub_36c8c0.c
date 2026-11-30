// sub_36c8c0 at 0x36c8c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c8c0()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x3 = stack_20;
    x8 = 0x86;
    __asm("svc #0x0");
    stack_28 = w0;
    return x0;
}

