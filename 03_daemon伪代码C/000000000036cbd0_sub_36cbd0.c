// sub_36cbd0 at 0x36cbd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cbd0()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x8 = 0xe9;
    __asm("svc #0x0");
    stack_20 = w0;
    return x0;
}

