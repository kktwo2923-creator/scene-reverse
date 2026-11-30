// sub_5c9fc8 at 0x5c9fc8, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9fc8(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = sub_5cb490(*(void*)(x19), *(void*)(x19 + 8));
    x21 = x0;
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 16) = x21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

