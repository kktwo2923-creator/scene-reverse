// sub_5c7b00 at 0x5c7b00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7b00(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    w1 = *(void*)(x19)[0]; w2 = *(void*)(x19)[1];
    x20 = x0;
    x0 = sub_5cb3a0(wzr);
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

