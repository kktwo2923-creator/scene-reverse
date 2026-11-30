// sub_3188a0 at 0x3188a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3188a0()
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
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6e5630;
    x3 = *(uint64_t*)0x6e563c;
    if (w2 <= w3) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x28 + 0x30);
        x3 = *(void*)(x2 + 0x108);
        x3 += 1;
        x2 = *(void*)(x28 + 0x30);
        x0 += 0x620;
        sub_305790(x0, 1, x2, w3);
        x2 = stack_28;
        x3 = *(void*)(x2 + 0x108);
        x4 = x3 - 1;
        *(void*)(x2 + 0x108) = w4;
        if (w3 == 1) {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
        stack_30 = x0;
        while (true) {
            x1 = *(uint64_t*)0x6e5630;
            x2 = *(uint64_t*)0x6e563c;
            if (w1 <= w2) {
                break;
            } else {
                x1 = *(void*)(x28 + 0x30);
                x2 = *(void*)(x1 + 0x108);
                x2 += 1;
                x1 = *(void*)(x28 + 0x30);
                x0 += 0x7e0;
                x0 = sub_30e0a0(x0, x1, w2);
                x1 = &sub_318a20;
                *(void*)(x0) = x1;
                w1 = *(uint64_t*)0x6e5aa0;
                if (w1 != 0) {
                    sub_36bbc0();
                    x1 = stack_30;
                    *(void*)(x25) = x1;
                } else {
                    x1 = stack_30;
                }
                sub_340bc0(x0, x1);
                x1 = stack_20;
                x2 = *(void*)(x1 + 0x108);
                x3 = x2 - 1;
                *(void*)(x1 + 0x108) = w3;
                if (w2 == 1) {
                    w2 = *(void*)(x28 + 0xb1);
                    if (((w2 >> 0) & 1) != 0) {
                        x2 = -0x522;
                        *(void*)(x28 + 16) = x2;
                    }
                }
                sub_306850(stack_30, xzr);
                x2 = *(uint64_t*)0x6e563c;
                x2 += 1;
                *(uint64_t*)0x6e563c = w2;
                x0 = stack_30;
                continue;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

