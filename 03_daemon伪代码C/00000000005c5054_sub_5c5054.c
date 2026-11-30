// sub_5c5054 at 0x5c5054, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c5054()
{
    stack_10 = x19;
    w0 = *(uint64_t*)0x6e2cf8;
    if (w0 == 0) {
        w0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w0, w8, wzr, gt");
        *(void*)(x19 + 0xcf8) = w0;
    }
    x19 = stack_10;
    return w0;
}

