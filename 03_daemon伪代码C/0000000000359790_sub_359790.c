// sub_359790 at 0x359790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359790(int64_t x0)
{
    stack_8 = x0;
    w1 = *(void*)(x0 + 0x350);
    if (w1 == 0) {
        x1 = x0 + 0x320;
        *(void*)(x1) = wzr;
    } else {
        x1 -= 1;
        *(void*)(x0 + 0x350) = w1;
    }
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    return x0;
}

