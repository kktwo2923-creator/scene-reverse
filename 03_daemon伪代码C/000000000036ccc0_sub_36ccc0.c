// sub_36ccc0 at 0x36ccc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36ccc0()
{
    x0 = stack_8;
    x1 = stack_10;
    x8 = 0x84;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr >= 0 /* unsigned */) {
        x0 = xzr;
        *(void*)(x0) = x0;
    }
    return x0;
}

