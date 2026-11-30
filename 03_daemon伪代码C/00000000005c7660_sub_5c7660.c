// sub_5c7660 at 0x5c7660, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c7660(int64_t x1)
{
    stack_8 = w1;
    w0 = sub_5cb3e0(x0, 0x40000002, sp + 8);
    wzr = w0 + 1;
    __asm("csetm w0, eq");
    return w0;
}

