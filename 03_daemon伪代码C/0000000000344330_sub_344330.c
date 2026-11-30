// sub_344330 at 0x344330, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344330()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    w5 = *(void*)(x0 + 4);
    if (w5 != 1) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x4 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x0 + 0x30);
        if (x5 == 0) {
            x0 = xzr;
            x1 = xzr;
            x2 = xzr;
            x3 = xzr;
            x4 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x6 = *(void*)(x5 + 0xb8);
            if (x6 == 0) {
                x0 = xzr;
                x1 = xzr;
                x2 = xzr;
                x3 = xzr;
                x4 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x7 = x6 + 0x90;
                w7 = *(void*)(x7);
                x1 = x7 & -0x1001;
                x8 = x1 | 8;
                if (w8 != 11) {
                    x0 = xzr;
                    x1 = xzr;
                    x2 = xzr;
                    x3 = xzr;
                    x4 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    stack_48 = x0;
                    stack_28 = x6;
                    x2 = x7 | 0x1000;
                    x0 = sub_338f70(x6, w1, w2, x3, x4, x5);
                    if (((w0 >> 0) & 1) == 0) {
                        x0 = xzr;
                        x1 = xzr;
                        x2 = xzr;
                        x3 = xzr;
                        x4 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x0 = stack_28;
                        x5 = *(void*)(x0 + 0x30);
                        x1 = stack_30;
                        if (x1 != x5) {
label_3443c8:
                            sub_338e20(x0, stack_24, stack_20);
                            x0 = xzr;
                            x1 = xzr;
                            x2 = xzr;
                            x3 = xzr;
                            x4 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x5 = *(void*)(x5 + 0xd0);
                            x2 = stack_48;
                            if (x2 == x5) {
                                w3 = stack_20;
                                x4 = 1;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                goto label_3443c8;
                            }
                        }
                    }
                }
            }
        }
    }
}

