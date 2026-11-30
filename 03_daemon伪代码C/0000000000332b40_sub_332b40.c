// sub_332b40 at 0x332b40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332b40(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_28[0] = xzr; stack_28[1] = xzr;
    stack_38[0] = xzr; stack_38[1] = xzr;
    sub_304240(w0, xzr, sp + 0x28);
    x3 = stack_30;
    if (((w3 >> 27) & 1) == 0) {
        x3 |= 0x8000000;
        sub_304240(stack_58, sp + 0x28, xzr, x3);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

