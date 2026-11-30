// sub_30ebe0 at 0x30ebe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ebe0(int64_t x0)
{
    stack_20 = x30;
    stack_8 = x29;
    w4 = *(void*)(x0 + 0x62);
    if (((w4 >> 0) & 1) != 0) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(void*)(x1 + 0x14);
        if (((w4 >> 4) & 1) != 0) {
            stack_30 = x1;
            x0 = sub_35d100(x1, x1, x2);
            x1 = stack_30;
            x2 = stack_38;
            x4 = x0;
        } else {
            x4 = *(void*)(x1 + 0x20);
        }
        x4 = *(void*)(x4);
        x0 = x2;
        x2 = x4;
        x3 = x1;
        x1 = x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

