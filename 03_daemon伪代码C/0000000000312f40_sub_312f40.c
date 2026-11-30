// sub_312f40 at 0x312f40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312f40(int64_t x0, int64_t x1, int64_t x2)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_50 = x1;
    stack_58 = x2;
    sub_304080(xzr, x0, 3, 0x22, -1, xzr);
    if (x1 == 0) {
        sub_34af40(x0, stack_48, stack_50, stack_58);
        x0 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 == 13) {
            x0 = 2;
            sub_36c4a0(w0, x1);
            x1 = stack_28;
        }
        if (x1 == 11) {
            x0 = 2;
            sub_36c4a0(w0);
        }
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

