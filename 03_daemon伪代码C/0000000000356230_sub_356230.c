// sub_356230 at 0x356230, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356230()
{
    x1 += 0xc08;
    x1 = *(uint64_t*)0x6bdc08;
    x2 += 0xc00;
    x2 = *(uint64_t*)0x6bdc00;
    if (x2 == x1) {
label_356268:
        x1 += 0x3a8;
        x1 = *(uint64_t*)0x6be3a8;
    } else {
        x1 += 0xbf8;
        w1 = *(uint64_t*)0x6bdbf8;
        __asm("ubfx x1, x1, #0x0, #0x8");
        if (w1 == 0) {
            x1 = xzr;
        } else {
            goto label_356268;
        }
    }
    if (x1 == 0) {
        x0 = xzr;
        return x0;
    } else {
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 += 0x3a8;
            while (true) {
                __asm("ldaxr x27, [x2]");
                if (x27 != x1) {
                    break;
                } else {
                    __asm("stlxr w27, xzr, [x2]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x3, eq");
        } else {
            x2 += 0x3a8;
            x27 = x1;
            __asm("casal x27, xzr, [x2]");
            __asm("cset x3, eq");
        }
        if (((w3 >> 0) & 1) == 0) {
            x0 = xzr;
            return x0;
        } else {
            x0 = x1;
            return x0;
        }
    }
}

