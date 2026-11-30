// sub_5c76c4 at 0x5c76c4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c76c4(int64_t x0)
{
    stack_10 = x19;
    w19 = w0;
    arg_18 = wzr;
    w0 = sub_5cb3e0(x0, 0x40000005, x29 + 0x18);
    if (w0 == 0) {
        w0 = sub_5cb3a0(x0, w19, 0x13);
        wzr = w0 + 1;
        __asm("csetm w0, eq");
    } else {
        w0 = -1;
    }
    x19 = stack_10;
    return w0;
}

