// sub_319040 at 0x319040, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319040()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319158:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3190a8:
    if (/* Ne */ flags) {
        x0 = xzr;
    } else {
        x1 += 0x820;
        x1 = *(uint64_t*)0x6bc820;
        if (x1 != 0) {
            x0 = 1;
        } else {
            x1 += 0xa98;
            w1 = *(uint64_t*)0x6bca98;
            x2 += 0xa9c;
            w2 = *(uint64_t*)0x6bca9c;
            if (w2 > w1 /* unsigned */) {
                x0 = 1;
            } else {
                x27 += 0x9d8;
                x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                x0 = xzr;
                while (true) {
                    if (x0 >= x2) {
                        break;
                    } else {
                        x3 = x1 + (x0 << 2);
                        w3 = *(void*)(x3);
                        if (w3 == 0) {
                            x0 += 1;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    break;
                }
                if (/* Ge */ flags) {
                    x0 = xzr;
                } else {
                    x0 = 1;
                }
            }
        }
        x0 ^= 1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        x3 += 0xab0;
        while (true) {
            __asm("ldaxr w4, [x3]");
            x4 += x2;
            __asm("stlxr w27, w4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        x3 += 0xab0;
        __asm("ldaddal w2, w4, [x3]");
        x4 += x2;
    }
    w2 = *(uint64_t*)0x6bcaa0;
    if (w4 > w2 /* unsigned */) {
        sub_365130("", 0x17);
        goto label_319158;
    }
    goto label_3190a8;
}

