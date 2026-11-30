// sub_330a60 at 0x330a60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330a60()
{
    stack_20 = x30;
    stack_8 = x29;
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0x10c);
    if (w1 <= 0) {
        x0 += 0x3f0;
        sub_3699f0(x0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = *(void*)(x0 + 0xd0);
        x27 = *(void*)(x0);
        x1 = 0x2560;
        x1 = x0 + x1;
        *(void*)(x0 + 0x2550) = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

