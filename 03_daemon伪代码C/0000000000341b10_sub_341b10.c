// sub_341b10 at 0x341b10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341b10()
{
    stack_20 = x30;
    stack_8 = x29;
    stack_10 = x28;
    x0 = *(void*)(x28 + 0x30);
    w0 = *(void*)(x0 + 0x28c);
    if (w0 == 0) {
        x0 += 0xfd8;
        sub_3699f0(x0);
    }
    x0 = stack_10;
    x0 = *(void*)(x0 + 0x30);
    w1 = *(void*)(x0 + 0x28c);
    x1 -= 1;
    *(void*)(x0 + 0x28c) = w1;
    x0 = *(void*)(x28 + 0x30);
    w1 = *(void*)(x0 + 0x28c);
    if (w1 == 0) {
        w1 = *(void*)(x0 + 0x288);
        if (w1 == 0) {
            *(void*)(x0 + 0x180) = xzr;
            *(void*)(x28 + 0xd0) = xzr;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

