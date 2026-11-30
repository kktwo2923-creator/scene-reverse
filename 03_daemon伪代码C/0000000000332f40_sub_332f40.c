// sub_332f40 at 0x332f40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332f40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_332fe8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x0 = sub_367bd0(x0, x1, x2);
    if (x0 != 0) {
        x2 = *(void*)(x0 + 4);
        sub_352000(x1, x2);
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 >= 8) {
        x2 = *(void*)(x0);
        x3 = 0x2e656d69746e7572;
        if (x2 == x3) {
label_332fd8:
            sub_365130(stack_30, stack_38);
            goto label_332fe8;
        }
    }
    x0 = x28;
    if (x0 != 0) {
        x2 = *(void*)(x0 + 0x30);
        if (x2 != 0) {
            x2 = *(void*)(x2 + 0xf0);
            if (w2 != 0) {
                sub_365130(stack_30, stack_38);
                goto label_332fd8;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

