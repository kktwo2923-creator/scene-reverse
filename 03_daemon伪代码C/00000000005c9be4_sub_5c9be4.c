// sub_5c9be4 at 0x5c9be4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9be4()
{
    x0 = sub_5cb280(7, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
label_5c9c18:
        x8 = stack_0[0]; x9 = stack_0[1];
        w10 = 0x3b9aca00;
        x0 = x8 * x10;
    } else {
        x0 = sub_5cb280(1, sp);
        wzr = w0 + 1;
        if (wzr == 0) {
            x0 = -1;
        } else {
            goto label_5c9c18;
        }
    }
    return x0;
}

