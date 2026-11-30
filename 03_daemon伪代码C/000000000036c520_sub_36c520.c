// sub_36c520 at 0x36c520, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c520()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x8 = 0x40;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

