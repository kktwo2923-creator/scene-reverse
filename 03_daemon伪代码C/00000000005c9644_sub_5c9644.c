// sub_5c9644 at 0x5c9644, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c9644(int64_t x0)
{
    stack_10 = x19;
    w19 = w0;
    w0 = sub_5cb3d0();
    w0 = sub_5cb3a0(wzr, w0, w19);
    wzr = w0 + 1;
    __asm("csetm w0, eq");
    x19 = stack_10;
    return w0;
}

