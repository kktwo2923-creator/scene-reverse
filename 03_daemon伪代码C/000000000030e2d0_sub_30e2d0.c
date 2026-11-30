// sub_30e2d0 at 0x30e2d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e2d0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_18 = xzr;
    x3 = &sub_30e320;
    stack_20 = x3;
    x3 = sp + 0x18;
    stack_28[0] = x3; stack_28[1] = x0;
    stack_38[0] = x1; stack_38[1] = x2;
    x0 = sp + 0x20;
    sub_3699f0(x0);
    x0 = stack_18;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

