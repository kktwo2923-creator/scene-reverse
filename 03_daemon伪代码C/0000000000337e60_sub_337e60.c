// sub_337e60 at 0x337e60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337e60()
{
    stack_20 = x30;
    stack_8 = x29;
    stack_10 = x28;
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 += 0xb40;
        while (true) {
            __asm("ldaxr x27, [x1]");
            if (x27 != xzr) {
                break;
            } else {
                __asm("stlxr w27, x28, [x1]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x2, eq");
    } else {
        x1 += 0xb40;
        x27 = xzr;
        __asm("casal x27, x28, [x1]");
        __asm("cset x2, eq");
    }
    if (((w2 >> 0) & 1) != 0) {
        sub_369aa0();
        sub_36bb90();
        x1 += 0xb40;
    }
    x0 = *(void*)(x1);
    x1 = stack_10;
    if (x0 == x1) {
        sub_36bb90();
    }
    x0 = 0x64;
    sub_36c560(w0);
    sub_36bb90();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

