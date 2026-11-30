// sub_321270 at 0x321270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3212f8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x0 = 0x7fffffffffffffff;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    sub_308180("", 10);
    if (x1 == 0) {
        x0 = 0x7fffffffffffffff;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 != 3) {
label_3212d0:
            sub_351170();
            if (((w1 >> 0) & 1) == 0) {
                sub_365130("", 0x3f);
                goto label_3212f8;
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            w2 = *(void*)(x0);
            x3 = 0x666f;
            if (w2 != w3) {
                goto label_3212d0;
            } else {
                w2 = *(void*)(x0 + 2);
                if (w2 != 0x66) {
                    goto label_3212d0;
                } else {
                    x0 = 0x7fffffffffffffff;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

