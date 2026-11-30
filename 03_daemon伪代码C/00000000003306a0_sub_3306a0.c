// sub_3306a0 at 0x3306a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3306a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_330714:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        while (true) {
            __asm("ldaxr x3, [x0]");
            x3 += x2;
            __asm("stlxr w27, x3, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        __asm("ldaddal x2, x3, [x0]");
        x3 += x2;
    }
    if (w3 == 0) {
        sub_365130("tus in readywirep: invalid p stateassembly checks failedstack not a power of 2minpc or maxpc invalidargument list too lo...", 0x16);
        goto label_330714;
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

