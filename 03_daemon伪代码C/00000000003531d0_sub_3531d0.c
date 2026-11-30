// sub_3531d0 at 0x3531d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3531d0(int64_t x0)
{
    x1 = *(void*)(x0 + 0x80);
    if (x1 > 0) {
        x0 = xzr;
        return x0;
    } else {
        x1 = *(void*)(x0 + 0x88);
        if (x1 <= 0) {
            x1 += 1;
            *(void*)(x0 + 0x88) = x1;
            x1 = x0 + 0x40;
            x2 = x0 + 0x38;
            x1 = *(void*)(x1);
            x2 = *(void*)(x2);
            if (x2 != 0) {
                if (x1 == 0) {
label_353220:
                    x1 = x2;
                } else {
                    if (x2 <= x1) {
                        goto label_353220;
                    }
                }
            }
            if (x1 <= 0) {
label_353240:
                x1 = *(void*)(x0 + 0x60);
                if (x1 == 0) {
                    x0 = *(void*)(x0 + 0x58);
                    return x0;
                } else {
                    x0 = x1;
                    return x0;
                }
            } else {
                x2 = *(void*)(x0 + 0x50);
                if (x1 > x2) {
                    goto label_353240;
                } else {
                    x0 = *(void*)(x0 + 0x58);
                    return x0;
                }
            }
        } else {
            x0 = xzr;
            return x0;
        }
    }
}

