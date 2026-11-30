// sub_338f70 at 0x338f70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338f70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_339030:
            stack_10[0] = w1; stack_10[1] = w2;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            w1 = stack_10[0]; w2 = stack_10[1];
            continue;
        }
    }
label_338fac:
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
    if (((w4 >> 0) & 1) != 0) {
        x1 = *(void*)(x28 + 0x30);
        x2 = *(void*)(x1 + 0x108);
        x2 += 1;
        *(void*)(x1 + 0x108) = w2;
        x27 = *(void*)(x28);
    }
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (w1 == 0) {
label_338f94:
        x3 = x1 - 10;
        if (w3 > 1 /* unsigned */) {
label_33901c:
            sub_365130("", 0x25);
            goto label_339030;
        }
    } else {
        if (w1 > 4 /* unsigned */) {
            goto label_338f94;
        }
    }
    x3 = x1 | 0x1000;
    if (w2 != w3) {
        goto label_33901c;
    }
    goto label_338fac;
}

