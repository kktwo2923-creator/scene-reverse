// sub_3513d0 at 0x3513d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3513d0(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = x0;
        x3 &= 0xfff;
        x4 = 0x1000;
        x3 = x4 - x3;
        x1 = xzr;
        while (true) {
            stack_28 = x1;
            stack_20 = x3;
            x0 = sub_2f3b00(x0, x3, xzr);
            xzr = x0 + 1;
            if (xzr == 0) {
                x4 = stack_30;
                x5 = stack_20;
                x0 = x4 + x5;
                x4 = stack_28;
                x1 = x4 + x5;
                x3 = 0x1000;
                continue;
            } else {
                break;
            }
            break;
        }
        x1 = stack_28;
        x0 += x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

