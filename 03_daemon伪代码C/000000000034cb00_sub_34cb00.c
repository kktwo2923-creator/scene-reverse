// sub_34cb00 at 0x34cb00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34cb00(int64_t x0)
{
    stack_30 = x30;
    stack_8 = x29;
    if (((w0 >> 0) & 1) == 0) {
        x0 = 2;
        stack_8 = w0;
        x0 += 0x478;
        stack_10[0] = x0; stack_10[1] = xzr;
        x0 = 8;
        sub_36c890(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = 2;
        stack_8 = w0;
        x0 += 0x898;
        stack_10[0] = x0; stack_10[1] = xzr;
        x0 = 8;
        sub_36c890(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

