// sub_364d40 at 0x364d40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_364d40(int64_t x0, int64_t x1, int64_t x2)
{
    stack_60 = x30;
    stack_8 = x29;
    x3 = 0x19;
    __asm("sxtw x0, w0");
    __asm("sxtw x1, w1");
    stack_10[0] = x0; stack_10[1] = x1;
    __asm("sxtw x0, w2");
    stack_20[0] = x0; stack_20[1] = xzr;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40(x0, x1, x2, x3);
    x0 = stack_40;
    x1 = stack_50;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

