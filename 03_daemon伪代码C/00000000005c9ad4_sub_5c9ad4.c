// sub_5c9ad4 at 0x5c9ad4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9ad4()
{
    x0 = sub_5cb280(1, sp);
    wzr = w0 + 1;
    if (wzr == 0) {
        x0 = -1;
    } else {
        x8 = stack_8;
        w10 = 0x3e8;
        x9 = 0x431bde82d7b634db;
        __asm("smulh x8, x8, x9");
        x9 = stack_0;
        __asm("asr x11, x8, #0x12");
        x8 = x11 + ((uint64_t)x8 >> 63);
        x0 = x9 * x10;
    }
    return x0;
}

