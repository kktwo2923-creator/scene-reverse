// sub_351f50 at 0x351f50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_351f50(int64_t x0, int64_t x1)
{
    stack_20 = x30;
    stack_8 = x29;
    w2 = w1;
    x3 = *(void*)(x0 + 0xb0);
    x4 = *(void*)(x0 + 0x150)[0]; x5 = *(void*)(x0 + 0x150)[1];
    x3 = x2 + x3;
    if (x5 <= 1) {
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = xzr;
        while (true) {
            if (x1 >= x5) {
                break;
            } else {
                x6 = x4;
                x7 = *(void*)(x4)[0]; x8 = *(void*)(x4)[1];
                if (x2 < x7 /* unsigned */) {
label_351fb4:
                    x9 = x5 - 1;
                    if (x1 != x9) {
label_351f8c:
                        x4 = x6 + 0x18;
                        x1 += 1;
                        continue;
                    } else {
                        if (x2 != x8) {
                            goto label_351f8c;
                        } else {
                            goto label_351fc8;
                        }
                        break;
                    }
                    break;
                } else {
                    if (x2 < x8 /* unsigned */) {
                        goto label_351fc8;
                    } else {
                        goto label_351fb4;
                    }
                    break;
                }
                break;
            }
            break;
        }
label_351fd4:
        x2 = *(void*)(x0 + 0xb8);
        if (x3 <= x2 /* unsigned */) {
            x0 = x3;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_365130("", 0x21);
            __halt(); /* stops here */
        }
    }
label_351fc8:
    x4 = *(void*)(x4 + 16);
    x2 = x4 + x2;
    x3 = x2 - x7;
    goto label_351fd4;
}

