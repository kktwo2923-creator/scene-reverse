// sub_3446f0 at 0x3446f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3446f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x27 += 0x6d0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_28 = x2;
    stack_30 = x1;
    x0 = xzr;
    x3 = xzr;
    while (true) {
        if (x0 >= x2) {
            break;
        } else {
            x4 = *(void*)(x1 + (x0 << 3));
            w5 = *(void*)(x4 + 4);
            if (w5 == 1) {
                stack_20 = x0;
                x0 = sub_344790(x4, x1, x2, w3);
                w1 = stack_1f;
                x3 = x0 | x1;
                x0 = stack_20;
                x1 = stack_30;
                x2 = stack_28;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

