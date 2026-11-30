// sub_369970 at 0x369970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369970(int64_t x0)
{
    x26 = x0;
    x0 = sp;
    *(void*)(x28 + 0x60) = x29;
    *(void*)(x28 + 0x40) = x30;
    *(void*)(x28 + 0x58) = xzr;
    x8 = *(void*)(x28 + 0x30);
    x28 = *(void*)(x8);
    sub_36ce40(x0, x1, x2, x28);
    if (x3 != x28) {
        x0 = *(void*)(x28 + 0x38);
        x0 = x3;
        stack_10 = xzr;
    } else {
        stack_20 = x30;
        stack_8 = x29;
        sub_337d10(stack_28);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

