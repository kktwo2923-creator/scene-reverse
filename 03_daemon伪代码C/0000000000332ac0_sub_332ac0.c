// sub_332ac0 at 0x332ac0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332ac0(int64_t x1)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_28 = xzr;
    x3 = 0x18000004;
    stack_30[0] = x3; stack_30[1] = xzr;
    x3 = -1;
    stack_40 = x3;
    x3 = &sub_34be70;
    if (x1 != x3) {
        x3 = x1;
    } else {
        w3 = *(uint64_t*)0x697346;
        if (((w3 >> 0) & 1) == 0) {
            x3 = &sub_36c950;
        } else {
            x3 = &sub_36c9e0;
        }
    }
    sub_304240(x0, sp + 0x28, xzr, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

