// sub_5c75bc at 0x5c75bc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c75bc(int64_t x0, int64_t x1)
{
    w0 = sub_5cb3a0(wzr, w0, w1);
    wzr = w0 + 1;
    __asm("csetm w0, eq");
    return w0;
}

