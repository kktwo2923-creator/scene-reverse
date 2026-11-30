// sub_33e780 at 0x33e780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33e824:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    sub_3652d0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    w3 = *(void*)(x2 + 0x114);
    if (((w3 >> 0) & 1) == 0) {
label_33e810:
        sub_365130("", 0x1f);
        goto label_33e824;
    }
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
        sub_365130("", 0x21);
        goto label_33e810;
    }
    sub_3652d0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

