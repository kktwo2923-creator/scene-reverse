// sub_3360e0 at 0x3360e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3360e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3361ac:
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_11;
            continue;
        }
    }
label_33613c:
    sub_338e20(x0, x1, x1 & -0x1001);
    w0 = stack_2f;
    if (((w0 >> 0) & 1) != 0) {
        sub_338b90(stack_30, xzr, 1);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    if (((w1 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_2f = w2;
        x27 = *(void*)(x0);
        x3 = x0 + 0x90;
        w1 = *(void*)(x3);
        x4 = 0x1001;
        if (w1 == w4) {
            goto label_33613c;
        } else {
            x4 = 0x1003;
            x4 = x1 - x4;
            if (w4 <= 1 /* unsigned */) {
                goto label_33613c;
            } else {
                x4 = 0x100a;
                if (w1 != w4) {
                    w2 = *(void*)(x3);
                    x27 = *(void*)(x28);
                    x2 = x28 + 0x90;
                    sub_365130("up kfuncs: %wkernel member %s: %wprogram %s not foundperf event close: %wpath cannot be emptyread sample size: %wSHF_OS_...", 0x13, *(void*)(x2));
                    goto label_3361ac;
                } else {
                    goto label_33613c;
                }
            }
        }
    }
}

