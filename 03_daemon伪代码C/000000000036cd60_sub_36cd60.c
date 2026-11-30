// sub_36cd60 at 0x36cd60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cd60()
{
    x0 = stack_8;
    x1 = stack_c;
    x2 = stack_10;
    x8 = 0xc6;
    __asm("svc #0x0");
    stack_18 = w0;
    return x0;
}

