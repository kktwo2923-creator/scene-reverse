// sub_33c680 at 0x33c680, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c680()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33c7a8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_33c700:
    x0 = sub_3435a0();
    stack_20 = x0;
    x0 += 0x5a0;
    sub_30b8d0();
    x0 = 3;
    x1 = stack_20;
    sub_36c7b0(w0);
    x0 = stack_8;
    x1 = stack_20;
    *(void*)(x1 + 0x35d8) = x0;
    x0 = *(uint64_t*)0x6bd68c;
    x1 = x0 - 1;
    *(uint64_t*)0x6bd68c = w1;
    if (w0 == 1) {
        x0 += 0x690;
        sub_30b390();
    }
    x0 += 0x5a0;
    sub_30bda0();
    sub_33bcf0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 += 0x688;
    w2 = *(uint64_t*)0x6bd688;
    __asm("ubfx x2, x2, #0x0, #0x8");
    if (w2 == 0) {
label_33c794:
        sub_365130("", 0x1b);
        goto label_33c7a8;
    }
    x2 = *(void*)(x28 + 0x30);
    w3 = *(void*)(x2 + 0x114);
    if (((w3 >> 0) & 1) != 0) {
        *(void*)(x2 + 0x114) = wzr;
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = -1;
            x3 += 0x5f4;
            while (true) {
                __asm("ldaxr w4, [x3]");
                x4 += x2;
                __asm("stlxr w27, w4, [x3]");
                if (x27 == 0) break;
            }
        } else {
            x2 = -1;
            x3 += 0x5f4;
            __asm("ldaddal w2, w4, [x3]");
            x4 += x2;
        }
        if (((w4 >> 31) & 1) != 0) {
            sub_365130("", 0x1c);
            goto label_33c794;
        }
    }
    goto label_33c700;
}

