// sub_359690 at 0x359690, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359690()
{
    stack_10 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6bd530;
    if (((w2 >> 0) & 1) == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_3596d0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

