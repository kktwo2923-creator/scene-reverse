// sub_5ca218 at 0x5ca218, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca218(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = *(void*)(x19)[0]; x1 = *(void*)(x19)[1];
    x3 = *(void*)(x19 + 0x18)[0]; x4 = *(void*)(x19 + 0x18)[1];
    x0 = sub_5cb520(x0, x1, *(void*)(x19 + 16));
    w21 = w0;
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x28) = w21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

