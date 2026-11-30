// sub_5c9730 at 0x5c9730, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c9730()
{
    sub_5cb3d0();
    w8 = 1;
    stack_8 = w8;
    w0 = sub_5cb3e0(x0, 0x40000002, sp + 8);
    wzr = w0 + 1;
    __asm("csetm w0, eq");
    return w0;
}

