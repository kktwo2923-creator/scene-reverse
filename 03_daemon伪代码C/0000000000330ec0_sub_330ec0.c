// sub_330ec0 at 0x330ec0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330ec0(int64_t x0, int64_t x2)
{
    x27 = *(void*)(x0);
    x0 += 0x18;
    x3 = x2 & 0xfffff;
    w4 = *(void*)(x0);
    if (x2 == 0) {
        while (true) {
label_330ee4:
            __asm("cset x5, ne");
            x5 ^= x1;
            if (((w5 >> 0) & 1) == 0) {
                goto label_330f50;
            } else {
                x5 = x4 ^ 2;
                w6 = *(uint64_t*)0x6e55b0;
                if (((w6 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x0]");
                        if (w27 != w4) {
                            break;
                        } else {
                            __asm("stlxr w27, w5, [x0]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x6, eq");
                } else {
                    __asm("sxtw x27, w4");
                    __asm("casal w27, w5, [x0]");
                    __asm("cset x6, eq");
                }
                if (((w6 >> 0) & 1) != 0) {
                    goto label_330f50;
                } else {
                    w4 = *(void*)(x0);
                    if (x2 == 0) {
                        continue;
                    } else {
                        __asm("ubfx x5, x4, #0x10, #0x10");
                        if (w5 != w3) break;
                        continue;
                    }
                }
            }
        }
        return x0;
    } else {
        __asm("ubfx x5, x4, #0x10, #0x10");
        if (w5 == w3) {
            goto label_330ee4;
        } else {
            return x0;
        }
    }
label_330f50:
    return x0;
}

