// sub_36c500 at 0x36c500, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_36c500()
{
    x0 = stack_8;
    x8 = 0x39;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr >= 0 /* unsigned */) {
        w0 = -1;
    }
    stack_10 = w0;
    return w0;
}

