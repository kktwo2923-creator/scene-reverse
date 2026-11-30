// sub_5c6ef8 at 0x5c6ef8, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6ef8()
{
    x0 = sub_5cb280(7, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
label_5c6f2c:
        x8 = stack_8;
        w10 = 0x3e8;
        x9 = 0x431bde82d7b634db;
        __asm("smulh x8, x8, x9");
        x9 = stack_0;
        __asm("asr x11, x8, #0x12");
        x8 = x11 + ((uint64_t)x8 >> 63);
        x0 = x9 * x10;
    } else {
        x0 = sub_5cb280(1, sp);
        wzr = w0 + 1;
        if (wzr == 0) {
            x0 = -1;
        } else {
            goto label_5c6f2c;
        }
    }
    return x0;
}

