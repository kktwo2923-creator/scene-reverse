// sub_3347c0 at 0x3347c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3347c0()
{
    stack_40 = x30;
    stack_8 = x29;
    stack_10 = x28;
    x1 = *(void*)(x28 + 0x30);
    x2 = sp + 0x40;
    w3 = *(void*)(x1 + 0xf4);
    if (w3 == 0) {
        *(void*)(x1 + 0xf4) = w0;
    }
    x0 = &sub_334820;
    x1 = stack_10;
    stack_18[0] = x0; stack_18[1] = x1;
    x0 = stack_0;
    stack_28[0] = x0; stack_28[1] = x2;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    x0 = xzr;
    *(void*)(x0) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

