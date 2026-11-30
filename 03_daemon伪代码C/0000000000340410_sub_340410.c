// sub_340410 at 0x340410, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340410()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 = sub_3405e0(*(void*)(x26 + 8));
    if (x0 != 0) {
        sub_343450();
        w1 = *(uint64_t*)0x6be530;
        if (((w1 >> 0) & 1) != 0) {
            sub_3596d0();
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            sub_3598b0(x0, x1);
            sub_35a7d0(stack_30, stack_28, 1);
            sub_35a150(stack_30, stack_28);
            x2 = stack_30;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x0 = x2 + 0x320;
                *(void*)(x0) = wzr;
            } else {
                x0 = x3 - 1;
                *(void*)(x2 + 0x350) = w0;
            }
            x0 = *(void*)(x2 + 0x108);
            x1 = x0 - 1;
            *(void*)(x2 + 0x108) = w1;
            if (w0 == 1) {
                w0 = *(void*)(x28 + 0xb1);
                if (((w0 >> 0) & 1) != 0) {
                    x0 = -0x522;
                    *(void*)(x28 + 16) = x0;
                }
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

