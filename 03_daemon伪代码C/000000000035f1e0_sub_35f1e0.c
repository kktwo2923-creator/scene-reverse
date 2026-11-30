// sub_35f1e0 at 0x35f1e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35f1e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0);
    if (((w2 >> 0) & 1) == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_38 = x0;
        stack_40 = x1;
        x2 = *(void*)(x0 + 0x68);
        while (true) {
            w3 = *(void*)(x2 + 2);
            if (((w3 >> 0) & 1) != 0) {
label_35f28c:
                w3 = *(void*)(x2 + 16);
                if (w3 != 0) {
                    x2 += x3;
                    continue;
                } else {
                    break;
                }
            } else {
                w3 = *(void*)(x2 + 8)[0]; w4 = *(void*)(x2 + 8)[1];
                w5 = *(void*)(x1 + 16);
                if (w5 != w3) {
                    goto label_35f28c;
                } else {
                    stack_20 = x2;
                    x1 = *(void*)(x0 + 0x20);
                    x27 = *(void*)(x1);
                    w2 = *(void*)(x2 + x4);
                    x0 = x1 + x2;
                    x0 = sub_3513d0(x0);
                    x1 = stack_40;
                    x2 = *(void*)(x1)[0]; x3 = *(void*)(x1)[1];
                    if (x0 != x3) {
label_35f284:
                        x0 = stack_38;
                        x2 = stack_20;
                        goto label_35f28c;
                    } else {
                        x0 = sub_2f3790(x2, stack_18, x3);
                        if (((w0 >> 0) & 1) != 0) {
                            goto label_35f298;
                        } else {
                            x1 = stack_40;
                            goto label_35f284;
                        }
                    }
                }
            }
        }
        x0 = -1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_35f298:
    x1 = stack_20;
    w1 = *(void*)(x1 + 4);
    x0 = x1 & 0x7fff;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

