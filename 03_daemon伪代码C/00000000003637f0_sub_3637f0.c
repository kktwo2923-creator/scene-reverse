// sub_3637f0 at 0x3637f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3637f0(int64_t x2, int64_t x4)
{
    stack_40 = x30;
    stack_8 = x29;
    __asm("csel x4, x4, x2, lt");
    if (x4 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x3 == x1) {
            x0 = x4;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            stack_30 = x4;
            x5 = *(void*)(x0);
            x2 = x4 * x5;
            w6 = *(uint64_t*)0x6e5aa0;
            if (((w6 >> 0) & 1) != 0) {
                stack_50 = x1;
                stack_60 = x3;
                stack_28 = x2;
                x4 = x2 - x5;
                x5 = *(void*)(x0 + 8);
                x4 = x0;
                sub_30eff0(x1, x3, x4 + x5, x4);
                x1 = stack_50;
                x2 = stack_28;
                x3 = stack_60;
            }
            sub_36c0b0(x1, x3);
            x0 = stack_30;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

