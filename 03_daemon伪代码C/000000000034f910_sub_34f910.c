// sub_34f910 at 0x34f910, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34f910()
{
    x0 = *(uint64_t*)0x6e60f4;
    if (w0 == 0) {
        return x0;
    } else {
        x27 += 0x6d0;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        x2 = xzr;
        x3 = xzr;
        x4 = xzr;
        while (true) {
            if (x2 < x1) {
                x5 = *(void*)(x0 + (x2 << 3));
                x27 = *(void*)(x5);
                x27 = x5 + 0x5c0;
                x27 += 0x3000;
                x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
                x27 = x5 + 0x5c0;
                x27 += 0x3000;
                *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
                x4 += x6;
                x3 += x7;
                x2 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
        if (x3 == 0) {
            x0 = 0x800;
            *(uint64_t*)0x697388 = w0;
            return x0;
        } else {
            __asm("udiv x0, x4, x3");
            x0 += 0x3a0;
            x1 = *(uint64_t*)0x697490;
            __asm("csel x0, x1, x0, lo");
            x1 = 0x800;
            __asm("csel x0, x1, x0, lo");
            x1 = xzr;
            while (true) {
                x2 = 1;
                __asm("lsl x3, x2, x1");
                __asm("csel x3, x3, xzr, lo");
                if (w3 < w0) {
                    x1 += 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            *(uint64_t*)0x697388 = w3;
            return x0;
        }
    }
}

