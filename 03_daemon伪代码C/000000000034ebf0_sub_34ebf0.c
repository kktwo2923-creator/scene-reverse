// sub_34ebf0 at 0x34ebf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34ebf0(int64_t x0)
{
    x0 = *(void*)(x0 + 0x140);
    while (true) {
        if (x0 == 0) {
            break;
        } else {
            x2 = *(void*)(x0 + 0x20);
            x3 = *(void*)(x1);
            if (x3 <= x2 /* unsigned */) {
                x3 = *(void*)(x1 + 8);
                if (x3 > x2 /* unsigned */) {
                    x3 = *(void*)(x1 + 16);
                    x2 += x3;
                    *(void*)(x0 + 0x20) = x2;
                }
            }
            x2 = *(void*)(x0 + 0x18);
            x3 = *(void*)(x1);
            if (x3 <= x2 /* unsigned */) {
                x3 = *(void*)(x1 + 8);
                if (x3 > x2 /* unsigned */) {
                    x3 = *(void*)(x1 + 16);
                    x2 += x3;
                    *(void*)(x0 + 0x18) = x2;
                }
            }
            x0 = *(void*)(x0 + 0x48);
            continue;
        }
        break;
    }
    return x0;
}

