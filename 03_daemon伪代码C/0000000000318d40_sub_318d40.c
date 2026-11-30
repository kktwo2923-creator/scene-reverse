// sub_318d40 at 0x318d40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318d40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_318eb0:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_318d94:
    x2 = 0x1258;
    sub_31c960(x3 + x2, 7);
    sub_339050(stack_38, 4, 2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x3 = *(void*)(x26 + 8)[1];
    sub_339430(x0, 2, 0x1d, x3);
    x3 = stack_30;
    x27 = *(void*)(x3);
    x4 = *(void*)(x3 + 0x1240);
    if (x4 == 1) {
        x2 = 0x1258;
        x0 = x3 + x2;
        sub_31c960(x0, 3);
        x2 = stack_38;
        w3 = *(void*)(x2 + 0xb1);
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3457f0(stack_30);
            stack_18[0] = x0; stack_18[1] = x1;
            stack_28 = w2;
            if (x0 != 0) {
                x0 += 0x5a0;
                sub_30b8d0();
                x1 = stack_28;
                x2 = stack_18[0]; x3 = stack_18[1];
                if (x3 != 0) {
                    x4 = x3;
                    *(void*)(x3 + 0xa0) = xzr;
                    x3 = *(uint64_t*)0x6bd608;
                    if (x3 == 0) {
                        *(uint64_t*)0x6bd600 = x2;
                    } else {
                        *(void*)(x3 + 0xa0) = x2;
                    }
                    *(uint64_t*)0x6bd608 = x4;
                    x2 = *(uint64_t*)0x6bd610;
                    x1 = x2 + x1;
                    *(uint64_t*)0x6bd610 = w1;
                }
                stack_18[0] = xzr; stack_18[1] = xzr;
                stack_28 = wzr;
                x0 += 0x5a0;
                sub_30bda0();
            }
        }
        sub_31c960(stack_40, 2);
    } else {
        if (x4 == 2) {
            x2 = 0x1258;
            sub_31c960(x3 + x2, 11);
        } else {
            if (x4 != 3) {
                sub_365130("", 0x2b);
                goto label_318eb0;
            } else {
                goto label_318d94;
            }
        }
    }
    sub_339050(stack_38, 4, 2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

