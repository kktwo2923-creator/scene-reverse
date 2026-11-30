// sub_319c30 at 0x319c30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_319c30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_319cf8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 6);
    if (((w3 >> 0) & 1) == 0) {
label_319ce4:
        sub_365130("", 0x2f);
        goto label_319cf8;
    }
    x3 = x0 + 0x38;
    x4 = *(void*)(x3);
    if (x4 <= x1) {
        stack_38 = x0;
        stack_40 = x1;
        stack_20 = x3;
        x3 = x1 - x4;
        x4 = *(void*)(x0 + 0x44);
        sub_31a090(x0, xzr, x3 * x4);
        x0 = stack_38;
        x1 = stack_40;
        x3 = stack_20;
    }
    *(void*)(x3) = x1;
    *(void*)(x0 + 6) = wzr;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w2, [x0]");
            __asm("stlxr w27, wzr, [x0]");
            if (x27 == 0) break;
        }
    } else {
        __asm("swpal wzr, w2, [x0]");
    }
    if (w2 != 1) {
        sub_365130("", 13);
        goto label_319ce4;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

