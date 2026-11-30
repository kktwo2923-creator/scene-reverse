// sub_355910 at 0x355910, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355910()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3559f4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_355954:
    x1 = x2 - 1;
    *(void*)(x0 + 12) = w1;
    if (w2 == 1) {
        w1 = *(void*)(x0 + 9);
        if (((w1 >> 0) & 1) != 0) {
            if (((w1 >> 2) & 1) == 0) {
                x1 |= 4;
                *(void*)(x0 + 9) = w1;
                x1 = *(void*)(x0 + 0x48);
                x27 = *(void*)(x1);
                x1 += 0x24;
                w2 = *(uint64_t*)0x6e55b0;
                if (((w2 >> 0) & 1) == 0) {
                    x2 = 1;
                    while (true) {
                        __asm("ldaxr w3, [x1]");
                        x3 += x2;
                        __asm("stlxr w27, w3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    x2 = 1;
                    __asm("ldaddal w2, w3, [x1]");
                    x3 += x2;
                }
            }
        }
    }
    w1 = *(void*)(x0 + 9);
    x2 = x0 + 8;
    sub_30bda0(x0, w1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x0 = *(void*)(x0 + 0x20);
    stack_20 = x0;
    x27 = *(void*)(x0);
    sub_30b8d0();
    x0 = stack_20;
    w1 = *(void*)(x0 + 10);
    if (((w1 >> 0) & 1) == 0) {
label_3559dc:
        sub_365130("", 0x15);
        goto label_3559f4;
    }
    w2 = *(void*)(x0 + 12);
    if (w2 == 0) {
        goto label_3559dc;
    }
    goto label_355954;
}

