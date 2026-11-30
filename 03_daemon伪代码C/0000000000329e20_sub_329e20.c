// sub_329e20 at 0x329e20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_329e20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_329ec0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x0 += 0xbe8;
    sub_30b8d0(x0, x1);
    x0 += 0xa38;
    x0 = sub_316400();
    stack_20 = x0;
    x0 += 0xbe8;
    sub_30bda0();
    x1 = 4;
    x2 = stack_20;
    *(void*)(x2 + 16) = w1;
    x1 = stack_40;
    *(void*)(x2 + 0x18) = x1;
    x0 = sub_328830(stack_38, x2, xzr);
    if (((w0 >> 0) & 1) == 0) {
        sub_365130("", 0x25);
        goto label_329ec0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

