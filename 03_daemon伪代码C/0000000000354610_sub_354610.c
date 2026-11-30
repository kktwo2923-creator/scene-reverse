// sub_354610 at 0x354610, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354610()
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
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(void*)(x1 + 8)[0]; x3 = *(void*)(x1 + 8)[1];
    if (x3 != 0) {
        stack_48 = x0;
        stack_50 = x1;
        stack_28 = x3;
        x4 = xzr;
        while (true) {
            if (x4 >= x3) {
                break;
            } else {
                x5 = *(void*)(x2);
                x27 = *(void*)(x5);
                w6 = *(uint64_t*)0x6e6aa0;
                if (w6 != 0) {
                    sub_36bbc0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + 0x48));
                    *(void*)(x25) = x6;
                }
                *(void*)(x5 + 0x48) = xzr;
                w6 = *(void*)(x5 + 9);
                if (((w6 >> 2) & 1) == 0) {
                    stack_30 = x2;
                    x2 = x6 & -3;
                    sub_3537c0(x0, x5, w2, x3, x4);
                    x0 = stack_48;
                    x1 = stack_50;
                    x2 = stack_30;
                    x3 = stack_28;
                    x4 = stack_20;
                } else {
                    x6 &= -8;
                    *(void*)(x5 + 9) = w6;
                }
                x2 += 16;
                x4 += 1;
                continue;
            }
            break;
        }
        *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
        w2 = *(uint64_t*)0x6e5aa0;
        if (w2 != 0) {
            sub_36bbc0(x0, x1, *(void*)(x1 + 8));
            *(void*)(x25) = x2;
        }
        *(void*)(x1 + 8) = xzr;
        x2 = x1 + 0x24;
        x3 = x1 + 0x30;
        x4 = x1 + 0x38;
        x1 += 0x20;
        *(void*)(x2) = wzr;
        *(void*)(x3) = xzr;
        *(void*)(x4) = xzr;
        *(void*)(x1) = wzr;
        x1 = *(void*)(x0 + 16);
        x0 += 0x20;
        *(void*)(x0) = w1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

