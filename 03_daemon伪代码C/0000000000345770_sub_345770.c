// sub_345770 at 0x345770, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345770(int64_t x1)
{
    x2 = *(void*)(x1);
    if (x2 == 0) {
        return x0;
    } else {
        x27 = *(void*)(x0);
        x2 = x0 + 0x190;
        w2 = *(void*)(x2);
        w3 = *(void*)(x0 + 0x194);
        while (true) {
            x4 = *(void*)(x1);
            if (x4 == 0) {
                break;
            } else {
                x5 = x3 - x2;
                if (w5 >= 0x100 /* unsigned */) {
                    break;
                } else {
                    if (x4 != 0) {
                        x5 = *(void*)(x4 + 0xa0);
                        *(void*)(x1) = x5;
                        if (x5 == 0) {
                            *(void*)(x1 + 8) = xzr;
                        }
                        x5 = *(void*)(x1 + 16);
                        x5 -= 1;
                        *(void*)(x1 + 16) = w5;
                    }
                    x5 = x0 + 0x198;
                    x6 = x3 & 0xff;
                    *(void*)(x5 + (x6 << 3)) = x4;
                    x3 += 1;
                    continue;
                }
                break;
            }
            break;
        }
        x0 += 0x194;
        *(void*)(x0) = w3;
        return x0;
    }
}

