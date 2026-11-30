// sub_336b10 at 0x336b10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336b10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_336bf4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    *(void*)(x0 + 0xf0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    if (x1 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_3368c0(x0, x1, x2);
        x0 = x28;
        if (x0 == 0) {
            sub_35fbd0(stack_48, stack_50, stack_58);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(void*)(x0 + 0xe8)[0]; x4 = *(void*)(x0 + 0xe8)[1];
            if (x3 == 0) {
                sub_35fbd0(stack_48, stack_50, stack_58);
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x5 = *(void*)(x0 + 0x30);
                x5 = *(void*)(x5 + 0x10c);
                if (w5 > 0) {
                    sub_35fbd0(stack_48, stack_50, stack_58);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x5 = *(void*)(x0 + 0xf8);
                    x6 = x4 - x5;
                    x6 = x4 & ((int64_t)x6 >> 63);
                    x3 += x6;
                    x4 = x5 - x4;
                    x5 = stack_50;
                    __asm("csel x2, x5, x4, lt");
                    x1 = stack_48;
                    if (x1 != x3) {
                        stack_30 = x0;
                        sub_36c0b0(x3, x1, x2);
                        x0 = stack_30;
                        x2 = stack_28;
                    }
                    x1 = *(void*)(x0 + 0xf0)[0]; x3 = *(void*)(x0 + 0xf0)[1];
                    x1 += x2;
                    if (x3 < x1 /* unsigned */) {
                        sub_36bea0();
                        goto label_336bf4;
                    } else {
                        *(void*)(x0 + 0xf0) = x1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        }
    }
}

