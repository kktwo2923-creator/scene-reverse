// sub_338e20 at 0x338e20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338e20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_338f54:
            stack_10[0] = w1; stack_10[1] = w2;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            w1 = stack_10[0]; w2 = stack_10[1];
            continue;
        }
    }
label_338eb0:
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x3 = 0x1001;
    x3 = x1 - x3;
    if (w3 > 3 /* unsigned */) {
        x3 = 0x1009;
        x3 = x1 - x3;
        if (w3 > 2 /* unsigned */) {
label_338f1c:
            x27 = *(void*)(x0);
            x2 = x0 + 0x90;
            w2 = *(void*)(x2);
            x27 = *(void*)(x28);
            x2 = x28 + 0x90;
            sub_365130("", 0x37, *(void*)(x2));
            goto label_338f54;
        }
    }
    x3 = x1 & -0x1001;
    if (w2 != w3) {
        x4 = xzr;
    } else {
        x27 = *(void*)(x0);
        x3 = x0 + 0x90;
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w27, [x3]");
                if (w27 != w1) {
                    break;
                } else {
                    __asm("stlxr w27, w2, [x3]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x4, eq");
        } else {
            __asm("sxtw x27, w1");
            __asm("casal w27, w2, [x3]");
            __asm("cset x4, eq");
        }
    }
    if (((w4 >> 0) & 1) == 0) {
        x27 = *(void*)(x0);
        x2 = x0 + 0x90;
        w2 = *(void*)(x2);
        x27 = *(void*)(x28);
        x2 = x28 + 0x90;
        sub_365130("", 0x34, *(void*)(x2));
        goto label_338f1c;
    }
    goto label_338eb0;
}

