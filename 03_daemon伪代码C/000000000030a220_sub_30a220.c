// sub_30a220 at 0x30a220, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30a220()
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
    stack_50 = x30;
    stack_8 = x29;
    x0 += 0x740;
    sub_30b8d0();
    x1 += 0xb90;
    x1 = *(uint64_t*)0x6b9b90;
    if (x1 == 0) {
        x2 = xzr;
        x1 = xzr;
    } else {
        x1 = *(void*)(x1)[0]; x2 = *(void*)(x1)[1];
    }
    stack_18 = x2;
    stack_38 = x1;
    x0 = xzr;
    while (true) {
        if (x2 <= x0) {
            break;
        } else {
            stack_30 = x0;
            x3 = *(void*)(x1 + (x0 << 3));
            x3 = *(void*)(x3 + 0x180)[0]; x4 = *(void*)(x3 + 0x180)[1];
            stack_28 = x4;
            stack_40 = x3;
            x5 = xzr;
            while (true) {
                if (x5 < x4) {
                    stack_20 = x5;
                    sub_309d00(*(void*)(x3 + (x5 << 3)));
                    x1 = stack_20;
                    x5 = x1 + 1;
                    x0 = stack_30;
                    x1 = stack_38;
                    x2 = stack_18;
                    x3 = stack_40;
                    x4 = stack_28;
                    continue;
                } else {
                    break;
                }
                break;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x0 += 0x740;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

