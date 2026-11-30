// sub_36c4d0 at 0x36c4d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_36c4d0()
{
    x0 = -0x64;
    x1 = stack_8;
    x2 = stack_10;
    x3 = stack_14;
    x8 = 0x38;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr >= 0 /* unsigned */) {
        w0 = -1;
    }
    stack_18 = w0;
    return w0;
}

