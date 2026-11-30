// sub_30b130 at 0x30b130, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b130()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b1d4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_30b17c:
    if (x2 == 0) {
        x2 = xzr;
    } else {
        x3 = *(void*)(x0 + 16);
        x2 += x3;
    }
    x3 = x1;
    *(void*)(x2) = x1;
    *(void*)(x0) = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 8);
    if (((w2 >> 0) & 1) == 0) {
label_30b1c0:
        sub_365130("", 0x1f);
        goto label_30b1d4;
    }
    if (x1 == 0) {
        x2 = xzr;
    } else {
        x2 = *(void*)(x0 + 16);
        x2 = x1 + x2;
    }
    x3 = *(void*)(x0);
    *(void*)(x2 + 8) = x3;
    x2 = *(void*)(x0);
    if (x2 == 0) {
        x3 = x1;
    } else {
        w3 = *(void*)(x0 + 8);
        if (((w3 >> 0) & 1) == 0) {
            sub_365130("", 0x1f);
            goto label_30b1c0;
        } else {
            goto label_30b17c;
        }
    }
    *(void*)(x0) = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

