// sub_5ca2b0 at 0x5ca2b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca2b0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_50[0] = x19; stack_50[1] = x20;
    stack_40[0] = x21; stack_40[1] = x22;
    stack_30[0] = x23; stack_30[1] = x24;
    stack_20[0] = x25; stack_20[1] = x26;
    stack_10[0] = x27; stack_10[1] = x28;
    x19 = x0;
    x20 = x1;
    (*x20)(x2);
    (*x19)();
    x27 = stack_10[0]; x28 = stack_10[1];
    x25 = stack_20[0]; x26 = stack_20[1];
    x23 = stack_30[0]; x24 = stack_30[1];
    x21 = stack_40[0]; x22 = stack_40[1];
    x19 = stack_50[0]; x20 = stack_50[1];
    return x0;
}

