// sub_312ca0 at 0x312ca0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312ca0(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_48 = x2;
    x2 = x0;
    sub_330740(x1, x2, x2, x3);
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x0 = stack_38;
        x3 += 0xa98;
        while (true) {
            __asm("ldaxr x4, [x3]");
            x4 += x0;
            __asm("stlxr w27, x4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x0 = stack_38;
        x3 += 0xa98;
        __asm("ldaddal x0, x4, [x3]");
        x4 += x0;
    }
    sub_312f40(x0, stack_48, stack_50);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

