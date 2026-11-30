// sub_334430 at 0x334430, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334430(int64_t x0, int64_t x1)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x0 = *(void*)(x28 + 0x20);
    sub_336a30(x0, x1);
    x0 = &sub_3344d0;
    stack_18 = x0;
    x0 = stack_10;
    stack_20 = x0;
    x0 = stack_50;
    stack_30 = x0;
    x0 = stack_48;
    stack_28 = x0;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    sub_3347c0(1);
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0x117);
    x2 = x1 - 1;
    __asm("ubfx x1, x1, #0x0, #0x8");
    *(void*)(x0 + 0x117) = w2;
    if (w1 == 1) {
        x0 += 0x810;
        sub_30bda0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

