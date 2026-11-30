// sub_357d10 at 0x357d10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357d10(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_38[0] = x0; stack_38[1] = x1;
    stack_48[0] = x2; stack_48[1] = x3;
    x0 = &sub_357d60;
    x1 = sp + 0x38;
    stack_18[0] = x0; stack_18[1] = x1;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    stack_50 = xzr;
    x0 = stack_38[0]; x1 = stack_38[1];
    x2 = stack_48;
    x3 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

