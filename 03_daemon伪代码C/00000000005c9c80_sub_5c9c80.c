// sub_5c9c80 at 0x5c9c80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c9c80(int64_t x0)
{
    stack_10[0] = x22; stack_10[1] = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    w0 = sub_36bb30();
    x20 = x0;
    w0 = sub_5cb2c0();
    x21 = x0;
    x2 = *(void*)(x19 + 16)[0]; x3 = *(void*)(x19 + 16)[1];
    x4 = *(void*)(x19 + 0x20)[0]; x5 = *(void*)(x19 + 0x20)[1];
    *(void*)(x21) = wzr;
    w0 = sub_5cb410(*(void*)(x19), *(void*)(x19 + 8), x2, x3, x4, x5, *(void*)(x19 + 0x30));
    w21 = *(void*)(x21);
    w22 = w0;
    w0 = sub_36bb30();
    x8 = x0;
    w0 = w21;
    x8 -= x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x38) = w22;
    x20 = stack_20[0]; x19 = stack_20[1];
    x22 = stack_10[0]; x21 = stack_10[1];
    return w0;
}

