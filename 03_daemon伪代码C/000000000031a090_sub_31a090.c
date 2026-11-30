// sub_31a090 at 0x31a090, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a090(int64_t x0, int64_t x1, int64_t x2)
{
    x3 = *(void*)(x0 + 8)[0]; x4 = *(void*)(x0 + 8)[1];
    x5 = x2 - x1;
    x6 = x4 - x3;
    if (x5 <= 0) {
label_31a0f8:
        if (((x5 >> 63) & 1) == 0) {
label_31a110:
            x2 = x3 + x2;
            x1 = x2 - x1;
            *(void*)(x0 + 8) = x1;
        } else {
            x4 = x1 - x2;
            if (x3 > x4 /* unsigned */) {
                goto label_31a110;
            } else {
                *(void*)(x0 + 8) = xzr;
            }
        }
        if (x5 != 0) {
            if (x6 == 0) {
                x0 += 4;
                *(void*)(x0) = wzr;
            }
        }
        return x0;
    } else {
        if (x5 < x6 /* unsigned */) {
            goto label_31a0f8;
        } else {
            x1 = *(void*)(x0 + 0x18);
            x2 = x3 + x5;
            x2 -= x4;
            x1 += x2;
            *(void*)(x0 + 0x18) = x1;
            x1 = *(void*)(x0 + 16);
            *(void*)(x0 + 8) = x1;
            if (x6 != 0) {
                x1 = x0 + 0x40;
                x0 += 4;
                x2 = 1;
                *(void*)(x0) = w2;
                w0 = *(uint64_t*)0x6ecbc0;
                x0 += 1;
                *(void*)(x1) = w0;
            }
            return x0;
        }
    }
}

