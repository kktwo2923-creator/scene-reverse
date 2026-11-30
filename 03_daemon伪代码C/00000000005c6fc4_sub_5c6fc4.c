// sub_5c6fc4 at 0x5c6fc4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6fc4(int64_t x0)
{
    stack_20 = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = sub_5cb280(7, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
label_5c700c:
        x8 = stack_8;
        w10 = 0x3e8;
        x9 = 0x431bde82d7b634db;
        __asm("smulh x8, x8, x9");
        x9 = stack_0;
        __asm("asr x11, x8, #0x12");
        x8 = x11 + ((uint64_t)x8 >> 63);
        x21 = x9 * x10;
    } else {
        x0 = sub_5cb280(1, sp);
        wzr = w0 + 1;
        if (wzr == 0) {
            x21 = -1;
        } else {
            goto label_5c700c;
        }
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    *(void*)(x19 + x8) = x21;
    x20 = stack_30[0]; x19 = stack_30[1];
    x21 = stack_20;
    return x0;
}

