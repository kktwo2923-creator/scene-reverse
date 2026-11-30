// sub_312d30 at 0x312d30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312d30(int64_t x0, int64_t x1, int64_t x2)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    x1 = xzr - x1;
    sub_330740(x2, x1);
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = stack_20;
        x3 += 0xa98;
        while (true) {
            __asm("ldaxr x4, [x3]");
            x4 += x2;
            __asm("stlxr w27, x4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x2 = stack_20;
        x3 += 0xa98;
        __asm("ldaddal x2, x4, [x3]");
        x4 += x2;
    }
    sub_304180(stack_38, stack_40);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

