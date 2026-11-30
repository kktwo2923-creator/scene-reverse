// sub_3394c0 at 0x3394c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3394c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33957c:
            stack_10[0] = w1; stack_10[1] = w2;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            w1 = stack_10[0]; w2 = stack_10[1];
            continue;
        }
    }
label_3394ec:
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x27 = *(void*)(x28);
    while (true) {
label_339508:
        x27 = *(void*)(x0);
        x1 = x0 + 0x90;
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = 2;
            x3 = 0x1009;
            while (true) {
                __asm("ldaxr w27, [x1]");
                if (w27 != w2) {
                    break;
                } else {
                    __asm("stlxr w27, w3, [x1]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            x2 = 2;
            x3 = 0x1009;
            __asm("sxtw x27, w2");
            __asm("casal w27, w3, [x1]");
            __asm("cset x4, eq");
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (w1 != 2) {
label_339568:
        sub_365130("", 16);
        goto label_33957c;
    }
    x3 = 0x1009;
    if (w2 != w3) {
        goto label_339568;
    }
    goto label_3394ec;
    if (((w4 >> 0) & 1) == 0) {
        goto label_339508;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

