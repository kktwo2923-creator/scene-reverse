// sub_5caef0 at 0x5caef0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5caef0(int64_t x0)
{
    stack_10 = x19;
    x8 = *(void*)(x0);
    x19 = x0;
    w0 = sub_5cb7a0(*(void*)(x8), *(void*)(x8 + 8));
    wzr = w0 + 1;
    if (wzr == 0) {
        w0 = sub_5cb2c0();
        w0 = *(void*)(x0);
    }
    __asm("sxtw x8, w0");
    *(void*)(x19 + 8) = x8;
    x19 = stack_10;
    return w0;
}

