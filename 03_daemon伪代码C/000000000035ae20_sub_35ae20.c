// sub_35ae20 at 0x35ae20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ae20()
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
    stack_50 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 += 0xbc0;
    sub_30b8d0(x0, x1);
    x1 = stack_38;
    x0 = xzr;
    while (true) {
        if (x0 >= 2) {
            break;
        } else {
            stack_18 = x0;
            x27 = *(void*)(x1);
            x2 = x1 + 0x328;
            x2 += (x0 << 4);
            stack_40 = x2;
            x3 = *(void*)(x2)[0]; x4 = *(void*)(x2)[1];
            stack_28[0] = x3; stack_28[1] = x4;
            x3 = xzr;
            while (true) {
                if (x3 >= 2) {
                    break;
                } else {
                    x4 = sp + 0x28;
                    x5 = *(void*)(x4 + (x3 << 3));
                    if (x5 != 0) {
                        sub_358220(x5, x0, x2, x3);
                        x2 = stack_20;
                        x3 = stack_40;
                        *(void*)(x3 + (x2 << 3)) = xzr;
                        x0 = stack_18;
                        x1 = stack_38;
                        x3 = x2;
                        x4 = sp + 0x28;
                        x2 = stack_40;
                    }
                    x3 += 1;
                    continue;
                }
                break;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x0 += 0xbc0;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

