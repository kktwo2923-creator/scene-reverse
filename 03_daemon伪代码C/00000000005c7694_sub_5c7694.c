// sub_5c7694 at 0x5c7694, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c7694()
{
    stack_8 = wzr;
    w0 = sub_5cb3e0(x0, 0x40000000, sp + 8);
    wzr = w0 + 1;
    __asm("csetm w0, eq");
    return w0;
}

