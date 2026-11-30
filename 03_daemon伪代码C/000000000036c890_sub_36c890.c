// sub_36c890 at 0x36c890, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c890()
{
    x0 = stack_8;
    x1 = stack_10;
    x2 = stack_18;
    x3 = stack_20;
    x8 = 0x87;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr >= 0 /* unsigned */) {
        x0 = xzr;
        *(void*)(x0) = x0;
    }
    return x0;
}

