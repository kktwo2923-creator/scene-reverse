// sub_33f7d0 at 0x33f7d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33f7d0()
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
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6bd530;
    if (((w2 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_35a260(x0);
        x2 = stack_20;
        w3 = *(void*)(x2 + 0x350);
        if (w3 == 0) {
            x1 = x2 + 0x320;
            *(void*)(x1) = wzr;
        } else {
            x1 = x3 - 1;
            *(void*)(x2 + 0x350) = w1;
        }
        x1 = *(void*)(x2 + 0x108);
        x3 = x1 - 1;
        *(void*)(x2 + 0x108) = w3;
        if (w1 == 1) {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
    }
    x0 += 0xb0;
    sub_369970();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

