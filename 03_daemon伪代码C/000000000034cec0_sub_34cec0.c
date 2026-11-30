// sub_34cec0 at 0x34cec0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34cec0(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0)[0]; x2 = *(void*)(x0)[1];
    x3 = sp + 0x20;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16) = xzr;
    x1 = x2 - x1;
    x0 = *(void*)(x0);
    stack_8[0] = x3; stack_8[1] = xzr;
    sub_36ccc0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

