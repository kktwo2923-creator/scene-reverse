// sub_318fa0 at 0x318fa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318fa0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319028:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = -1;
        x3 += 0xab0;
        while (true) {
            __asm("ldaxr w4, [x3]");
            x4 += x2;
            __asm("stlxr w27, w4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x2 = -1;
        x3 += 0xab0;
        __asm("ldaddal w2, w4, [x3]");
        x4 += x2;
    }
    w2 = *(uint64_t*)0x6bbaa0;
    if (w4 == w2) {
        sub_365130("", 0x1b);
        goto label_319028;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

