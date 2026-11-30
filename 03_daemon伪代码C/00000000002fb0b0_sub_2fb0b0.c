// sub_2fb0b0 at 0x2fb0b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb0b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb154:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_2fb0d8:
    x0 = 0x39;
    stack_10[0] = x1; stack_10[1] = xzr;
    stack_20[0] = xzr; stack_20[1] = xzr;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40(x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    if (x0 == 1) {
        x0 = 0x39;
        stack_10[0] = x1; stack_10[1] = xzr;
        stack_20[0] = xzr; stack_20[1] = xzr;
        stack_30[0] = xzr; stack_30[1] = xzr;
        sub_2f9e40(x0, x1, x2);
        x0 = 0x39;
        stack_8 = x0;
        x0 = stack_60;
        stack_10[0] = x0; stack_10[1] = xzr;
        stack_20[0] = xzr; stack_20[1] = xzr;
        stack_30[0] = xzr; stack_30[1] = xzr;
        sub_2f9e40();
    } else {
        if (x0 != 2) {
            sub_3650f0("", 0x19);
            goto label_2fb154;
        } else {
            goto label_2fb0d8;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

