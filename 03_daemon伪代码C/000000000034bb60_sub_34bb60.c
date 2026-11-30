// sub_34bb60 at 0x34bb60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34bb60()
{
    stack_40 = x30;
    stack_8 = x29;
    x4 += 0x854;
    w4 = *(uint64_t*)0x6e5854;
    if (w4 != 0) {
        x4 = &sub_341c00;
        x4 += 4;
        stack_28[0] = x0; stack_28[1] = x4;
        x0 += 0x60;
        x2 = 2;
        sub_3074d0(x0, sp + 0x28, x2, x2);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

