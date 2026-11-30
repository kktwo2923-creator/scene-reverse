// sub_36c540 at 0x36c540, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c540()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x8 = 0x3f;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

