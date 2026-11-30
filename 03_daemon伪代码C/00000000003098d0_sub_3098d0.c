// sub_3098d0 at 0x3098d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3098d0(int64_t x1)
{
    if (((x1 >> 63) & 1) == 0) {
        __asm("clz x2, x1");
        x3 = 0x40;
        x2 = x3 - x2;
        x3 = x2 - 8;
        __asm("csel x3, x3, xzr, ge");
        x4 = 9;
        __asm("csel x2, x4, x2, lt");
        if (x3 < 0x28 /* unsigned */) {
            x27 = *(void*)(x0);
            x2 -= 3;
            __asm("lsr x1, x1, x2");
            __asm("csel x1, x1, xzr, lo");
            x1 &= 3;
            x1 += (x3 << 2);
            x0 += (x1 << 3);
            w1 = *(uint64_t*)0x6e55b0;
            if (((w1 >> 0) & 1) == 0) {
                x1 = 1;
                while (true) {
                    __asm("ldaxr x2, [x0]");
                    x2 += x1;
                    __asm("stlxr w27, x2, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                x1 = 1;
                __asm("ldaddal x1, x2, [x0]");
                x2 += x1;
            }
            return x0;
        } else {
            x27 = *(void*)(x0);
            x0 += 0x508;
            w1 = *(uint64_t*)0x6e55b0;
            if (((w1 >> 0) & 1) == 0) {
                x1 = 1;
                while (true) {
                    __asm("ldaxr x2, [x0]");
                    x2 += x1;
                    __asm("stlxr w27, x2, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                x1 = 1;
                __asm("ldaddal x1, x2, [x0]");
                x2 += x1;
            }
            return x0;
        }
    } else {
        x27 = *(void*)(x0);
        x0 += 0x500;
        w1 = *(uint64_t*)0x6e55b0;
        if (((w1 >> 0) & 1) == 0) {
            x1 = 1;
            while (true) {
                __asm("ldaxr x2, [x0]");
                x2 += x1;
                __asm("stlxr w27, x2, [x0]");
                if (x27 == 0) break;
            }
        } else {
            x1 = 1;
            __asm("ldaddal x1, x2, [x0]");
            x2 += x1;
        }
        return x0;
    }
}

