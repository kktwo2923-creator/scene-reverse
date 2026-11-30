// sub_5c9600 at 0x5c9600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9600(int64_t x0)
{
    stack_10 = x19;
    x0 = sub_5cb3b0(wzr, w0);
    w19 = w0;
    wzr = w0 + 1;
    if (wzr == 0) {
        sub_5cb3c0(").Reseed");
    }
    w0 = w19;
    x19 = stack_10;
    return x0;
}

