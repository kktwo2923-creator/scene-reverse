// sub_309e80 at 0x309e80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_309e80(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0);
    x2 -= 1;
    x3 = *(void*)(x1)[0]; x4 = *(void*)(x1)[1];
    w3 = *(void*)(x3 + 16);
    w4 = *(void*)(x4 + 16);
    x3 ^= x4;
    x3 &= x2;
    x4 = 1;
    while (true) {
        x5 = x0 + 16;
        x6 = *(void*)(x5 + (x3 << 3));
        x5 += (x3 << 3);
        if (x1 == x6) {
            goto label_309ee0;
        } else {
            if (x6 != 0) {
                x5 = x3 + x4;
                x3 = x5 & x2;
                x4 += 1;
                continue;
            } else {
                break;
            }
        }
    }
    *(void*)(x5) = x1;
    x1 = *(void*)(x0 + 8);
    x1 += 1;
    *(void*)(x0 + 8) = x1;
    return;
label_309ee0:
    return;
}

