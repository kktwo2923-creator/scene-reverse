// sub_34ea80 at 0x34ea80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34ea80(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0 + 0x50);
    x3 = *(void*)(x1);
    if (x3 <= x2 /* unsigned */) {
        x3 = *(void*)(x1 + 8);
        if (x3 > x2 /* unsigned */) {
            x3 = *(void*)(x1 + 16);
            x2 += x3;
            *(void*)(x0 + 0x50) = x2;
        }
    }
    x2 = *(void*)(x0 + 0x60);
    x3 = *(void*)(x1);
    if (x3 <= x2 /* unsigned */) {
        x3 = *(void*)(x1 + 8);
        if (x3 > x2 /* unsigned */) {
            x3 = *(void*)(x1 + 16);
            x3 += x2;
            *(void*)(x0 + 0x60) = x3;
        }
    }
    x3 = *(void*)(x0 + 0x38);
    x3 -= 8;
    if (x2 == x3) {
        x3 = *(void*)(x0 + 0x60);
        x2 = *(void*)(x2);
        *(void*)(x3) = x2;
        x0 = *(void*)(x0 + 0x60);
        x2 = *(void*)(x0);
        x3 = *(void*)(x1);
        if (x3 <= x2 /* unsigned */) {
            x3 = *(void*)(x1 + 8);
            if (x3 > x2 /* unsigned */) {
                x1 = *(void*)(x1 + 16);
                x1 = x2 + x1;
                *(void*)(x0) = x1;
            }
        }
    }
    return x0;
}

