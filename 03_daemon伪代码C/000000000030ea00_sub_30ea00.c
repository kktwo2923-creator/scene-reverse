// sub_30ea00 at 0x30ea00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ea00()
{
    stack_30 = x30;
    stack_8 = x29;
    w4 = *(uint64_t*)0x6e5aa0;
    if (((w4 >> 0) & 1) != 0) {
        x2 = *(void*)(x0 + 8);
        if (x2 != 0) {
            stack_38 = x0;
            stack_40 = x1;
            sub_30eff0(x1, xzr, x2, x0);
            x0 = stack_38;
            x1 = stack_40;
        }
    }
    x2 = *(void*)(x0);
    sub_36bf00(x1, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

