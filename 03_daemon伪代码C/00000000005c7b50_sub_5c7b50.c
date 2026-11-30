// sub_5c7b50 at 0x5c7b50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7b50(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    arg_18 = wzr;
    x0 = sub_5cb3e0(*(void*)(x19), 0x40000000, x29 + 0x18);
    wzr = w0 + 1;
    __asm("csetm w21, eq");
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 8) = w21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

