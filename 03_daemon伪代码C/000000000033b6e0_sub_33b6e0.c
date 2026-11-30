// sub_33b6e0 at 0x33b6e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b6e0()
{
    stack_20 = x30;
    stack_8 = x29;
    sub_33b5c0(xzr);
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x2 = 1;
        x3 += 0x66c;
        while (true) {
            __asm("ldaxr w4, [x3]");
            x4 += x2;
            __asm("stlxr w27, w4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        x3 += 0x66c;
        __asm("ldaddal w2, w4, [x3]");
        x4 += x2;
    }
    x2 = *(void*)(x0 + 0x168);
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = -1;
        x4 += 0x620;
        while (true) {
            __asm("ldaxr w5, [x4]");
            x5 += x3;
            __asm("stlxr w27, w5, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x3 = -1;
        x4 += 0x620;
        __asm("ldaddal w3, w5, [x4]");
        x5 += x3;
    }
    x3 += 0x848;
    *(uint64_t*)0x6e5848 = x2;
    x2 = *(void*)(x0 + 0x168);
    __asm("cset x2, ne");
    x1 = x2 ^ 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

