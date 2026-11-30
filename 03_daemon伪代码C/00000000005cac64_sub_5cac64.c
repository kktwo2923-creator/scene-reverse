// sub_5cac64 at 0x5cac64, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5cac64(int64_t x0, int64_t x1, int64_t x2, int64_t x4, int64_t x5)
{
    stack_30[0] = x22; stack_30[1] = x21;
    stack_40[0] = x20; stack_40[1] = x19;
    x22 = x0;
    w8 = 0x20;
    x19 = x5;
    x20 = x2;
    x21 = x1;
    stack_0[0] = xzr; stack_0[1] = x2;
    stack_10[0] = x4; stack_10[1] = x8;
    (*x3)(sp);
    (*x19)(x22, x21, x20);
    x20 = stack_40[0]; x19 = stack_40[1];
    x22 = stack_30[0]; x21 = stack_30[1];
    return x0;
}

