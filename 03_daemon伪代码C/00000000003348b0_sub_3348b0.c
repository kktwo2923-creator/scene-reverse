// sub_3348b0 at 0x3348b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3348b0(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    x1 = sp + 0x50;
    stack_17 = wzr;
    x2 = &sub_334930;
    stack_18[0] = x2; stack_18[1] = x0;
    x0 = sp + 0x17;
    stack_28[0] = x0; stack_28[1] = x28;
    x0 = stack_0;
    stack_38[0] = x0; stack_38[1] = x1;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    w0 = stack_17;
    if (((w0 >> 0) & 1) != 0) {
        sub_34c6a0(6);
    }
    x0 += 0x38;
    sub_3699f0(x0);
    x0 = xzr;
    *(void*)(x0) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

