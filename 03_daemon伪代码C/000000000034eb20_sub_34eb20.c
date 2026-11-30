// sub_34eb20 at 0x34eb20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34eb20(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0 + 0x28);
    x3 = *(void*)(x1);
    if (x3 <= x2 /* unsigned */) {
        x3 = *(void*)(x1 + 8);
        if (x3 > x2 /* unsigned */) {
            x3 = *(void*)(x1 + 16);
            x2 += x3;
            *(void*)(x0 + 0x28) = x2;
        }
    }
    x0 = *(void*)(x0 + 0x28);
    while (true) {
        if (x0 == 0) {
            break;
        } else {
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
            x2 = *(void*)(x0 + 8);
            x3 = *(void*)(x1);
            if (x3 <= x2 /* unsigned */) {
                x3 = *(void*)(x1 + 8);
                if (x3 > x2 /* unsigned */) {
                    x3 = *(void*)(x1 + 16);
                    x2 += x3;
                    *(void*)(x0 + 8) = x2;
                }
            }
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
            x0 = *(void*)(x0 + 0x20);
            continue;
        }
        break;
    }
    return x0;
}

