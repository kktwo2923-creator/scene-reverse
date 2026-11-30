// sub_3489a0 at 0x3489a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3489a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_348ab0:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_348a00:
    x1 = x0 + 0x2c;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w2, [x1]");
            x2 += x3;
            __asm("stlxr w27, w2, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal w3, w2, [x1]");
        x2 += x3;
    }
    if (w2 == 0) {
        sub_30b8d0(x0);
        x0 = stack_28;
        x1 = *(void*)(x0 + 0x20);
        if (x1 != 0) {
            sub_30b390(x1 + 0x158);
            x0 = stack_28;
        }
        sub_30bda0();
    }
label_348a64:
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
    x27 = *(void*)(x0);
    x2 = x0 + 0x28;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = -1;
        while (true) {
            __asm("ldaxr w4, [x2]");
            x4 += x3;
            __asm("stlxr w27, w4, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x3 = -1;
        __asm("ldaddal w3, w4, [x2]");
        x4 += x3;
    }
    if (((w4 >> 31) & 1) != 0) {
        x2 = x4 | 0x40000000;
        wzr = w2 + 1;
        if (wzr == 0) {
            sub_365130("", 0x1b);
            goto label_348ab0;
        } else {
            goto label_348a00;
        }
    }
    goto label_348a64;
}

