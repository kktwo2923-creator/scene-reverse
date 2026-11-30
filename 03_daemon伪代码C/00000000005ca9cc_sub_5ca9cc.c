// sub_5ca9cc at 0x5ca9cc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca9cc(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_10[0] = x22; stack_10[1] = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x21 = x0;
    x19 = x3;
    x20 = x2;
    x0 = sub_5cb210(16, x1);
    if (x0 == 0) {
        x0 = sub_5cb2c0();
        x0 = sub_5cb600(*(void*)(x0));
        sub_5ca2fc("malloc failed: %s", x0);
    } else {
        x22 = x0;
        sub_5ca78c(x21, x22);
        sub_5cb360(x22);
        x8 = &data_6b8ec8;
        x2 = *(uint64_t*)0x6b8ec8;
        if (x2 == 0) {
            x20 = stack_20[0]; x19 = stack_20[1];
            x22 = stack_10[0]; x21 = stack_10[1];
            return x0;
        } else {
            x0 = x20;
            x1 = x19;
            x20 = stack_20[0]; x19 = stack_20[1];
            x22 = stack_10[0]; x21 = stack_10[1];
            goto *x2; /* computed jump */
        }
    }
}

