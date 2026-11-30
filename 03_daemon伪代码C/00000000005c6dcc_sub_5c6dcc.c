// sub_5c6dcc at 0x5c6dcc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6dcc(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = *(void*)(x19)[0]; x1 = *(void*)(x19)[1];
    x0 = sub_5cb2f0();
    w21 = w0;
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 16) = w21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

