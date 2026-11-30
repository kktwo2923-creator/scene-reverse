// sub_30afd0 at 0x30afd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30afd0()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x1 = 0x80;
    while (true) {
        x2 = *(void*)(x0);
        if (x2 == 0) {
            goto label_30b080;
        } else {
            __asm("lsr x3, x2, #0x18");
            __asm("lsl x3, x3, #0x9");
            x4 = *(void*)(x3);
            w5 = *(uint64_t*)0x6e65b0;
            if (((w5 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x27, [x0]");
                    if (x27 != x2) {
                        break;
                    } else {
                        __asm("stlxr w27, x4, [x0]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x5, eq");
            } else {
                x27 = x2;
                __asm("casal x27, x4, [x0]");
                __asm("cset x5, eq");
            }
            if (((w5 >> 0) & 1) != 0) {
                break;
            } else {
                if (w1 != 0) {
                    stack_14 = w1;
                    sub_36b8d0(x0, w1);
                    x0 = stack_28;
                    w1 = stack_14;
                }
                w2 = w1;
                x1 += ((uint64_t)x2 >> 1);
                continue;
            }
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30b080:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

