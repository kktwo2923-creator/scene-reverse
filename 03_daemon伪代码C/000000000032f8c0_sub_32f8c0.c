// sub_32f8c0 at 0x32f8c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f8c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32f910:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    __asm("cset x2, ls");
    __asm("cset x3, ls");
    x2 ^= x3;
    if (((w2 >> 0) & 1) != 0) {
        sub_365130("", 0x3c);
        goto label_32f910;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

