// sub_5c6be4 at 0x5c6be4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6be4()
{
    x0 = sub_5cb2d0(x0, sp + 4);
    if (w0 < 1) {
        x0 = xzr;
    } else {
        w0 += 1;
        sub_5cb210();
        sub_5cb2e0(x0, sp + 4);
    }
    return x0;
}

