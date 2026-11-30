// sub_347360 at 0x347360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x1 = xzr;
    while (true) {
        if (x1 >= 0x14) {
            goto label_3473d4;
        } else {
            stack_18 = x1;
            x26 = x0;
            x0 = (*x1)(x0, *(void*)(x0));
            if (w0 == 11) {
                x0 = stack_18;
                x0 += 1;
                stack_20 = x0;
                x1 = 0x3e8;
                w0 *= w1;
                sub_36c560(w0);
                x0 = stack_38;
                x1 = stack_20;
                continue;
            } else {
                break;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3473d4:
    x0 = 11;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

