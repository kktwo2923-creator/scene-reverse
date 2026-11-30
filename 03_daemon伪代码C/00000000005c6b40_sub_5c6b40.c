// sub_5c6b40 at 0x5c6b40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c6b40()
{
    stack_10[0] = x22; stack_10[1] = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    w8 = *(uint64_t*)0x6e3758;
    if (w8 >= 1) {
        w20 = 0x18;
        x21 += 0x760;
        while (true) {
label_5c6ba4:
            w22 = w8 - 1;
            __asm("umaddl x9, w22, w20, x21");
            w0 = *(void*)(x9 + 4);
            if (w0 >= 1) {
                sub_5cb270();
                w8 = *(void*)(x19 + 0x758);
                w9 = w8 - 1;
            } else {
                w9 = w22;
            }
        }
    }
    x20 = stack_20[0]; x19 = stack_20[1];
    x22 = stack_10[0]; x21 = stack_10[1];
    return w0;
    __asm("smaddl x10, w9, w20, x21");
    __asm("umaddl x11, w22, w20, x21");
    w8 = w9;
    *(void*)(x19 + 0x758) = w9;
    x12 = *(void*)(x10 + 16);
    0 = *(void*)(x10);
    *(void*)(x11 + 16) = x12;
    *(void*)(x11) = 0;
    if (w8 > 1) {
        goto label_5c6ba4;
    }
    x20 = stack_20[0]; x19 = stack_20[1];
    x22 = stack_10[0]; x21 = stack_10[1];
    return w0;
}

