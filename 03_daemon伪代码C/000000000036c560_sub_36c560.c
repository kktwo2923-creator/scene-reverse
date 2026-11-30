// sub_36c560 at 0x36c560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c560()
{
    stack_30 = x30;
    stack_8 = x29;
    w3 = stack_38;
    x5 = x3;
    w4 = 0xf4240;
    __asm("udiv x3, x3, x4");
    stack_8 = x3;
    x4 *= x3;
    x5 -= x4;
    w4 = 0x3e8;
    x5 *= x4;
    stack_10 = x5;
    x0 = sp + 8;
    x1 = xzr;
    x8 = 0x65;
    __asm("svc #0x0");
    return x0;
}

