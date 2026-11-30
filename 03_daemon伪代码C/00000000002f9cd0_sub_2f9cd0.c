// sub_2f9cd0 at 0x2f9cd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9cd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_60 = x0;
    x3 = 0x38;
    stack_8 = x3;
    x3 = -0x64;
    stack_10[0] = x3; stack_10[1] = x0;
    w0 = w2;
    stack_20[0] = x1; stack_20[1] = x0;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40();
    x0 = stack_40;
    x1 = stack_50;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

