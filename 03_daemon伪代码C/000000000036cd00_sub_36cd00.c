// sub_36cd00 at 0x36cd00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cd00()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x8 = 0x7b;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

