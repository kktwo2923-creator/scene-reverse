// sub_30b2c0 at 0x30b2c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b2c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b37c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_30b2ec:
    if (x1 == 0) {
        x1 = xzr;
    } else {
        x2 = *(void*)(x0 + 16);
        x1 += x2;
    }
    x2 = *(void*)(x1);
    if (x2 == 0) {
        x2 = xzr;
    } else {
        x3 = *(void*)(x0 + 16);
        x2 = x3 + x2;
    }
    x3 = *(void*)(x1 + 8);
    x4 = x3;
    if (x3 == 0) {
        x0 = xzr;
    } else {
        x0 = *(void*)(x0 + 16);
        x0 = x3 + x0;
    }
    if (x2 != 0) {
        *(void*)(x2 + 8) = x4;
    }
    if (x0 != 0) {
        x2 = *(void*)(x1);
        *(void*)(x0) = x2;
    }
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0);
    if (x1 == x2) {
        sub_30b1f0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x0 + 8);
        if (((w2 >> 0) & 1) == 0) {
            sub_365130("", 0x1f);
            goto label_30b37c;
        } else {
            goto label_30b2ec;
        }
    }
}

