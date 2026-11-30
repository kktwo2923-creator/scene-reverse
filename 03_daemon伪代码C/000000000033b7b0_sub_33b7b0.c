// sub_33b7b0 at 0x33b7b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b7b0(int64_t x0)
{
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x0 = sub_33b5c0(1);
    x1 = stack_28;
    *(void*)(x1 + 0x168) = x0;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x0 = 1;
        x2 += 0x620;
        while (true) {
            __asm("ldaxr w3, [x2]");
            x3 += x0;
            __asm("stlxr w27, w3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x0 = 1;
        x2 += 0x620;
        __asm("ldaddal w0, w3, [x2]");
        x3 += x0;
    }
    x0 += 0x848;
    *(uint64_t*)0x6e5848 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

