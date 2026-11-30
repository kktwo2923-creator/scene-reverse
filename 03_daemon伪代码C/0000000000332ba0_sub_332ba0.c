// sub_332ba0 at 0x332ba0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332ba0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = w0;
    stack_8[0] = x0; stack_8[1] = x1;
    x0 = 8;
    stack_18[0] = x2; stack_18[1] = x0;
    sub_36c8c0();
    x0 = stack_28;
    if (w0 != 0) {
        w0 = stack_48;
        x1 = x0 | 1;
        if (w1 != 0x21) {
            if (w0 != 0x40) {
                x0 += 0x3b8;
                sub_3699f0(x0);
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

