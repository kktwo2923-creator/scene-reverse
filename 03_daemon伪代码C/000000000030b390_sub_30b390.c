// sub_30b390 at 0x30b390, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b390()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b3fc:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    sub_3321e0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        x1 = 1;
        while (true) {
            __asm("ldaxr w2, [x0]");
            __asm("stlxr w27, w1, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x1 = 1;
        __asm("swpal w1, w2, [x0]");
    }
    if (w2 != 0) {
        sub_365130("", 0x1a);
        goto label_30b3fc;
    }
    sub_3321e0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

