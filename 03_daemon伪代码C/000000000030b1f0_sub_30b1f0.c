// sub_30b1f0 at 0x30b1f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b1f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b2a4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30b248:
    if (x3 == 0) {
        x1 = xzr;
    } else {
        x1 = *(void*)(x0 + 16);
        x1 += x3;
    }
    *(void*)(x1) = xzr;
    x0 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0);
    if (x2 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w3 = *(void*)(x0 + 8);
        if (((w3 >> 0) & 1) == 0) {
label_30b290:
            sub_365130("", 0x1f);
            goto label_30b2a4;
        } else {
            if (x2 == 0) {
                x3 = xzr;
            } else {
                x3 = *(void*)(x0 + 16);
                x3 += x2;
            }
            x4 = *(void*)(x3 + 8);
            *(void*)(x0) = x4;
            *(void*)(x3 + 8) = xzr;
            x3 = *(void*)(x0);
            if (x3 == 0) {
                x0 = x2;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                w4 = *(void*)(x0 + 8);
                if (((w4 >> 0) & 1) == 0) {
                    sub_365130("", 0x1f);
                    goto label_30b290;
                } else {
                    goto label_30b248;
                }
            }
        }
    }
}

