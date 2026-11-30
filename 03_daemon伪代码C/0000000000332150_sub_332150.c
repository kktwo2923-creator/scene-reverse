// sub_332150 at 0x332150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332150(int64_t x2)
{
    stack_50 = x30;
    stack_8 = x29;
    if (((x2 >> 63) & 1) == 0) {
        x3 = -0x768fa0bec94b5a68;
        __asm("umulh x3, x2, x3");
        __asm("lsr x3, x3, #0x1d");
        x4 = 0x3b9aca00;
        x2 = x4 * x3;
        stack_38[0] = x3; stack_38[1] = x2;
        stack_8 = x0;
        x0 = 0x80;
        stack_10[0] = w0; stack_10[1] = w1;
        x0 = sp + 0x38;
        stack_18[0] = x0; stack_18[1] = xzr;
        stack_28 = wzr;
        sub_36cbf0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_8 = x0;
        x0 = 0x80;
        stack_10[0] = w0; stack_10[1] = w1;
        stack_18[0] = xzr; stack_18[1] = xzr;
        stack_28 = wzr;
        sub_36cbf0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

