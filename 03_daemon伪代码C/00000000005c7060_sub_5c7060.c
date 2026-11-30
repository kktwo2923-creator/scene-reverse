// sub_5c7060 at 0x5c7060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7060(int64_t x0)
{
    stack_20 = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = sub_5cb280(7, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
label_5c70a8:
        x8 = stack_0[0]; x9 = stack_0[1];
        w10 = 0x3b9aca00;
        x21 = x8 * x10;
    } else {
        x0 = sub_5cb280(1, sp);
        wzr = w0 + 1;
        if (wzr == 0) {
            x21 = -1;
        } else {
            goto label_5c70a8;
        }
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    *(void*)(x19 + x8) = x21;
    x20 = stack_30[0]; x19 = stack_30[1];
    x21 = stack_20;
    return x0;
}

