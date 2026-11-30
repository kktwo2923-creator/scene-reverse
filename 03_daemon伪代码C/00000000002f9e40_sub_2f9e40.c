// sub_2f9e40 at 0x2f9e40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9e40()
{
    x8 = stack_8;
    x0 = stack_10;
    x1 = stack_18;
    x2 = stack_20;
    x3 = stack_28;
    x4 = stack_30;
    x5 = stack_38;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr < 0 /* unsigned */) {
        stack_40 = x0;
        stack_48 = x1;
        stack_50 = xzr;
        return x0;
    } else {
        x4 = -1;
        stack_40 = x4;
        stack_48 = xzr;
        x0 = xzr - x0;
        stack_50 = x0;
        return x0;
    }
}

