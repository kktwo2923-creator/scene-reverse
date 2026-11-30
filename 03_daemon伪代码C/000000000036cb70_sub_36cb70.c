// sub_36cb70 at 0x36cb70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36cb70()
{
    x0 = stack_8;
    x1 = stack_10;
    x8 = 0xd7;
    __asm("svc #0x0");
    xzr = x0 + 0xfff;
    if (xzr >= 0 /* unsigned */) {
        *(void*)(x0 + 0xf0) = x0;
    }
    return x0;
}

