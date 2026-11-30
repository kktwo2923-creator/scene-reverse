// sub_3435a0 at 0x3435a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3435a0()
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
    w3 = *(uint64_t*)0x6be530;
    if (((w3 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        x3 = *(void*)(x28 + 0x30);
        sub_359950(x0, x1, *(void*)(x3 + 0xd0));
        x3 = stack_20;
        w4 = *(void*)(x3 + 0x350);
        if (w4 == 0) {
            x0 = x3 + 0x320;
            *(void*)(x0) = wzr;
        } else {
            x0 = x4 - 1;
            *(void*)(x3 + 0x350) = w0;
        }
        x0 = *(void*)(x3 + 0x108);
        x1 = x0 - 1;
        *(void*)(x3 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
    }
    sub_343660();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

