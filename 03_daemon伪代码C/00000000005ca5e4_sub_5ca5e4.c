// sub_5ca5e4 at 0x5ca5e4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5ca5e4(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_20[0] = x26; stack_20[1] = x25;
    stack_30[0] = x24; stack_30[1] = x23;
    stack_40[0] = x22; stack_40[1] = x21;
    stack_50[0] = x20; stack_50[1] = x19;
    x19 = x3;
    x20 = x2;
    x21 = x1;
    x22 = x0;
    w24 = 0xf4240;
    w25 = 0x14;
    w26 = 0xf4240;
    while (true) {
        w0 = sub_5cb5e0(x22, x21, x20, x19);
        w23 = w0;
        if (w0 != 11) {
            break;
        } else {
            stack_0[0] = xzr; stack_0[1] = x26;
            sub_5cb5f0(sp, xzr);
            x25 -= 1;
            x26 += x24;
            if (x25 == 0) break;
            continue;
        }
        break;
    }
    w0 = w23;
    x20 = stack_50[0]; x19 = stack_50[1];
    x22 = stack_40[0]; x21 = stack_40[1];
    x24 = stack_30[0]; x23 = stack_30[1];
    x26 = stack_20[0]; x25 = stack_20[1];
    return w0;
}

