// sub_307e20 at 0x307e20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307e20(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_14 = wzr;
    stack_18 = x28;
    x1 = *(void*)(x28 + 0x30);
    w2 = *(void*)(x1 + 0x28c);
    x2 += 1;
    *(void*)(x1 + 0x28c) = w2;
    x1 = *(void*)(x28 + 0x30);
    x2 = x28;
    *(void*)(x1 + 0x180) = x2;
    x1 = *(void*)(x28 + 0x30);
    *(void*)(x28 + 0xd0) = x1;
    x1 = &sub_307ee0;
    stack_20 = x1;
    x1 = stack_18;
    x2 = stack_0;
    stack_28[0] = x1; stack_28[1] = x2;
    x1 = sp + 0x14;
    stack_38[0] = x0; stack_38[1] = x1;
    x0 = sp + 0x20;
    sub_3699f0(x0);
    x0 += 8;
    sub_369970();
    x0 = stack_18;
    x1 = *(void*)(x0 + 0x30);
    w2 = stack_14;
    *(void*)(x1 + 0x288) = w2;
    x2 = x0;
    sub_341b10(x0, x1);
    x0 = stack_18;
    *(void*)(x0 + 0xb4) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

