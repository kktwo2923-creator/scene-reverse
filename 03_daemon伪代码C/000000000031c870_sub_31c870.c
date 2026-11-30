// sub_31c870 at 0x31c870, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31c870()
{
    w2 = *(uint64_t*)0x6bbae1;
    if (((w2 >> 0) & 1) == 0) {
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = 1;
            x3 += 0xa98;
            while (true) {
                __asm("ldaxr w4, [x3]");
                x4 += x2;
                __asm("stlxr w27, w4, [x3]");
                if (x27 == 0) break;
            }
        } else {
            x2 = 1;
            x3 += 0xa98;
            __asm("ldaddal w2, w4, [x3]");
            x4 += x2;
        }
        x0 = x4 - 1;
        x2 += 0xa9c;
        w2 = *(uint64_t*)0x6bba9c;
        __asm("cset x1, hi");
        return x0;
    } else {
        x2 += 0xa98;
        w3 = *(uint64_t*)0x6bba98;
        x4 += 0xa9c;
        w4 = *(uint64_t*)0x6bba9c;
        while (true) {
            if (w4 <= w3 /* unsigned */) {
                goto label_31c94c;
            } else {
                x5 = x3 + 1;
                w6 = *(uint64_t*)0x6e55b0;
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x2]");
                        if (w27 != w3) {
                            break;
                        } else {
                            __asm("stlxr w27, w5, [x2]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    __asm("sxtw x27, w3");
                    __asm("casal w27, w5, [x2]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) == 0) {
                    w3 = *(void*)(x2);
                    continue;
                } else {
                    break;
                }
            }
        }
        x0 = x3;
        x1 = 1;
        return x0;
    }
label_31c94c:
    x0 = xzr;
    x1 = xzr;
    return x0;
}

