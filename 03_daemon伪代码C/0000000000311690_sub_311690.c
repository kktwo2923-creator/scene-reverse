// sub_311690 at 0x311690, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311690()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x4e0;
        if (x17 <= x16 /* unsigned */) {
label_3118ac:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    return x0;
    x20 = sp - 0x560;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x1 = sp + 0x30;
    x2 = 0x12;
    while (true) {
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        x2 -= 1;
        if (x2 == 0) break;
    }
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    *(void*)(x1 + 0x20)[0] = xzr; *(void*)(x1 + 0x20)[1] = xzr;
    stack_4e0 = xzr;
    stack_2f = wzr;
    stack_4e8 = xzr;
    x1 = &sub_3118c0;
    stack_528 = x1;
    x1 = sp + 0x4e8;
    x2 = sp + 0x4e0;
    x27 = sp + 0x530;
    *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x2;
    x1 = sp + 0x2f;
    x2 = sp + 0x30;
    x27 = sp + 0x540;
    *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x2;
    sub_311b40(sp + 0x528);
    x1 = stack_4e0;
    if (x1 > 0) {
        if (x1 <= 0x32 /* unsigned */) {
            stack_520 = x1;
            x2 = sp + 0x30;
            x0 = xzr;
            x3 = xzr;
            while (true) {
                if (x0 >= x1) {
                    break;
                } else {
                    stack_518 = x0;
                    stack_4f0 = x3;
                    stack_550 = x2;
                    x4 = *(void*)(x2 + 8)[0]; x5 = *(void*)(x2 + 8)[1];
                    stack_510 = x4;
                    w6 = *(void*)(x5 + 16);
                    if (w6 != 2) {
                        sub_329240(x4, *(void*)(x5 + 0x30));
                    } else {
                        sub_329240(x4, xzr);
                    }
                    stack_4f8 = x0;
                    x1 = stack_4f0;
                    x2 = stack_510;
                    if (x1 != x2) {
                        sub_35cf60(*(void*)(x0 + 0x30));
                        x0 = stack_4f8;
                    }
                    x0 = sub_367bd0(*(void*)(x0 + 0x28));
                    if (x0 != 0) {
                        x4 = stack_4f8;
                        sub_367d50(x0, x1, *(void*)(x4 + 0x28), 1);
                        x4 = stack_500;
                        sub_352000(stack_508, *(void*)(x4 + 4));
                        x4 = stack_500;
                        w5 = *(void*)(x4);
                        x4 = *(void*)(x4 + 4);
                        x6 = 0x7cd0b7fd;
                        w4 = w6 * w4;
                        sub_351f50(stack_508, x4 ^ x5);
                    }
                    x1 = stack_4f8;
                    x0 = sub_367bd0(*(void*)(x1 + 0x20));
                    if (x0 != 0) {
                        x4 = stack_4f8;
                        sub_367d50(x0, x1, *(void*)(x4 + 0x20), 1);
                        x4 = stack_500;
                        sub_352000(stack_508, *(void*)(x4 + 4));
                        x4 = stack_500;
                        w5 = *(void*)(x4);
                        x4 = *(void*)(x4 + 4);
                        x6 = 0x7cd0b7fd;
                        w4 *= w6;
                        sub_351f50(stack_508, x4 ^ x5);
                    }
                    x4 = stack_550;
                    x2 = x4 + 0x18;
                    x4 = stack_518;
                    x0 = x4 + 1;
                    x1 = stack_520;
                    x3 = stack_510;
                    continue;
                }
                break;
            }
            sub_365130("", 0x38);
        }
        sub_36bea0(0x32);
        goto label_3118ac;
    }
    return x0;
}

