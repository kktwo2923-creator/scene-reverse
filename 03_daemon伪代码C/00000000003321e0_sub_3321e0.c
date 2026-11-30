// sub_3321e0 at 0x3321e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3321e0(int64_t x0, int64_t x1)
{
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_8 = x0;
    x0 = 0x81;
    stack_10[0] = w0; stack_10[1] = w1;
    stack_18[0] = xzr; stack_18[1] = xzr;
    stack_28 = wzr;
    sub_36cbf0();
    x0 = stack_30;
    if (((w0 >> 31) & 1) != 0) {
        x1 = &sub_332260;
        x2 = stack_68;
        stack_40[0] = x1; stack_40[1] = x2;
        stack_50 = w0;
        x0 = sp + 0x40;
        sub_3699f0(x0);
        x0 = 0x1006;
        x1 = 0x1006;
        *(void*)(x0) = w1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

