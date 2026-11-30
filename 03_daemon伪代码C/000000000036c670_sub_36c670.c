// sub_36c670 at 0x36c670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c670()
{
    x0 = stack_8;
    x1 = stack_c;
    x2 = stack_10;
    x3 = stack_18;
    x8 = 0x6e;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

