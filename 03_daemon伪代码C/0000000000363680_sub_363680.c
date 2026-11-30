// sub_363680 at 0x363680, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_363680(int64_t x1, int64_t x2)
{
    stack_30 = x30;
    stack_8 = x29;
    if (x2 == x1) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(uint64_t*)0x6e5aa0;
        if (((w4 >> 0) & 1) != 0) {
            x4 = *(void*)(x0 + 8);
            if (x4 != 0) {
                stack_38 = x0;
                stack_40 = x1;
                stack_48 = x2;
                sub_30eff0(x1, x2, x4, x0);
                x0 = stack_38;
                x1 = stack_40;
                x2 = stack_48;
            }
        }
        x3 = *(void*)(x0);
        sub_36c0b0(x1, x2, x3);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

