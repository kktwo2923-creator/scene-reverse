// sub_308180 at 0x308180, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_308180()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_308280:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3081ac:
    stack_20 = x4;
    stack_60 = x1;
    stack_58 = x0;
    x2 = xzr;
    while (true) {
        if (x2 >= x4) {
            goto label_308258;
        } else {
            x5 = x3;
            x3 = *(void*)(x3)[0]; x6 = *(void*)(x3)[1];
            if (x1 >= x6) {
label_3081c0:
                x3 = x5 + 16;
                x2 += 1;
                continue;
            } else {
                w7 = *(void*)(x3 + x1);
                if (w7 != 0x3d) {
                    goto label_3081c0;
                } else {
                    stack_38 = x2;
                    stack_40 = x3;
                    x0 = sub_2f3790(x3, x0, x1, x3, x4, x5, x6);
                    if (((w0 >> 0) & 1) != 0) {
                        break;
                    } else {
                        x0 = stack_58;
                        x1 = stack_60;
                        x2 = stack_38;
                        x4 = stack_20;
                        x5 = stack_30;
                        goto label_3081c0;
                    }
                }
            }
        }
    }
    x2 = stack_28;
    x3 = stack_60;
    x2 -= x3;
    x1 = x2 - 1;
    x2 = xzr - x1;
    x3 += 1;
    x2 = x3 & ((int64_t)x2 >> 63);
    x3 = stack_40;
    x0 = x3 + x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x27 += 0x650;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    if (x3 == 0) {
        sub_365130("", 0x16);
        goto label_308280;
    }
    goto label_3081ac;
label_308258:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

