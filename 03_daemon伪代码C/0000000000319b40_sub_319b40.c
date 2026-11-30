// sub_319b40 at 0x319b40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319b40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319c00:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        }
    }
label_319bac:
    stack_30 = w1;
    sub_319e10(x0, x2);
    w2 = stack_30;
    x3 = stack_28;
    *(void*)(x3 + 5) = w2;
    x2 = 1;
    *(void*)(x3 + 6) = w2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        while (true) {
            __asm("ldaxr w27, [x0]");
            if (w27 != wzr) {
                break;
            } else {
                __asm("stlxr w27, w3, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x4, eq");
    } else {
        x3 = 1;
        w27 = wzr;
        __asm("casal w27, w3, [x0]");
        __asm("cset x4, eq");
    }
    if (((w4 >> 0) & 1) == 0) {
label_319bec:
        sub_365130("", 0x2f);
        goto label_319c00;
    }
    w3 = *(void*)(x0 + 5);
    x3 ^= x1;
    if (((w3 >> 0) & 1) == 0) {
        sub_365130("transitioning GC to the same state as before?", 0x2d);
        goto label_319bec;
    }
    goto label_319bac;
}

