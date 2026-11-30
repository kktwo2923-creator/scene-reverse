// sub_3281b0 at 0x3281b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3281b0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    stack_48 = w2;
    w3 = *(uint64_t*)0x6be531;
    if (((w3 >> 0) & 1) != 0) {
        w3 = *(uint64_t*)0x6be530;
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            w2 = stack_48;
            x3 = x1;
            x4 = x0;
            x0 = stack_38;
            x1 = stack_40;
        } else {
            x3 = xzr;
            x4 = xzr;
        }
        if (x3 != 0) {
            stack_20 = x4;
            sub_356530(x4, x3, x1);
            x3 = stack_20;
            w4 = *(void*)(x3 + 0x350);
            if (w4 == 0) {
                x1 = x3 + 0x320;
                *(void*)(x1) = wzr;
            } else {
                x1 = x4 - 1;
                *(void*)(x3 + 0x350) = w1;
            }
            x1 = *(void*)(x3 + 0x108);
            x2 = x1 - 1;
            *(void*)(x3 + 0x108) = w2;
            if (w1 == 1) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
            x0 = stack_38;
            x1 = stack_40;
            w2 = stack_48;
        }
    }
    x2 = 1;
    x27 = *(void*)(x0);
    sub_30b8d0(x0, x1, w2);
    sub_3282f0(stack_38, stack_40, stack_48);
    sub_30bda0(stack_38);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

