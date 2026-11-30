// sub_36bb30 at 0x36bb30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36bb30()
{
    stack_30 = x30;
    stack_8 = x29;
    stack_18 = x27;
    stack_10 = x28;
    sub_36ce20();
    x0 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x0 + 0xb8);
    x0 = *(void*)(x0 + 8);
    x28 = stack_10;
    x27 = stack_18;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

