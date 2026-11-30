// sub_31a140 at 0x31a140, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a140()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31a278:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w3 = *(uint64_t*)0x6e65b0;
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
label_31a264:
        sub_365130("", 0x28);
        goto label_31a278;
    }
    sub_319e10(x0, x1, w2);
    x2 = stack_38;
    x3 = stack_28;
    *(void*)(x3 + 0x44) = w2;
    x4 = 0x3b9aca00;
    x2 *= x4;
    *(void*)(x3 + 16) = x2;
    x4 = *(void*)(x3 + 8);
    if (x4 <= x2 /* unsigned */) {
        if (!(/* AboveEq */ flags)) {
            x2 = x3 + 4;
            *(void*)(x2) = wzr;
        }
    } else {
        *(void*)(x3 + 8) = x2;
        x2 = x3 + 0x40;
        x4 = x3 + 4;
        x5 = 1;
        *(void*)(x4) = w5;
        w4 = *(uint64_t*)0x6ecbc0;
        x4 += 1;
        *(void*)(x2) = w4;
    }
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w2, [x3]");
            __asm("stlxr w27, wzr, [x3]");
            if (x27 == 0) break;
        }
    } else {
        __asm("swpal wzr, w2, [x3]");
    }
    if (w2 != 1) {
        sub_365130("", 13);
        goto label_31a264;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

