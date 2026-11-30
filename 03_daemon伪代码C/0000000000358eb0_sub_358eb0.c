// sub_358eb0 at 0x358eb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358eb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_358f30:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20[0] = x3; stack_20[1] = x4;
            sub_369b70(x0, x1, w2, x30, x4, x5);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            x3 = stack_20[0]; x4 = stack_20[1];
            x5 = stack_30;
            continue;
        }
    }
label_358f18:
    *(void*)(x0 + (x2 << 3)) = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_70 = x3;
    x27 = *(void*)(x0);
    x8 = x0 + 0x328;
    x9 = x1 & 1;
    x8 += (x9 << 4);
    x8 = *(void*)(x8);
    x0 = sub_357b10(x0, x1, xzr, x8, x2, x3, x4, x5);
    if (x0 != 0) {
        x0 += 0x328;
        x1 &= 1;
        x0 += (x1 << 4);
        if (x2 >= 2 /* unsigned */) {
            sub_36bea0();
            goto label_358f30;
        } else {
            goto label_358f18;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

