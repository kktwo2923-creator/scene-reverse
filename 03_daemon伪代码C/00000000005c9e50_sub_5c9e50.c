// sub_5c9e50 at 0x5c9e50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9e50(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    w1 = *(void*)(x19 + 8)[0]; w2 = *(void*)(x19 + 8)[1];
    x20 = x0;
    x0 = sub_5cb450(*(void*)(x19), x1, x2, *(void*)(x19 + 16), *(void*)(x19 + 0x18));
    w21 = w0;
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x20) = w21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

