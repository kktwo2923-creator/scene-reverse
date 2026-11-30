// sub_36cad0 at 0x36cad0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cad0()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x3 = stack_1c;
    x4 = stack_20;
    x5 = stack_24;
    x8 = 0xde;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr < 0 /* unsigned */) {
        stack_28 = x0;
        stack_30 = xzr;
        return x0;
    } else {
        x0 = xzr - x0;
        stack_28 = xzr;
        stack_30 = x0;
        return x0;
    }
}

