// sub_34b7d0 at 0x34b7d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34b7d0()
{
    w1 = *(uint64_t*)0x697346;
    if (((w1 >> 0) & 1) != 0) {
        x0 = x28;
        return x0;
    } else {
        x1 = *(uint64_t*)0x6e58b0;
        x2 = *(void*)(x0 + 8);
        x2 = *(void*)(x2 + 0x1b8);
        if (x2 < x1 /* unsigned */) {
            x0 = x28;
            return x0;
        } else {
            x1 = *(uint64_t*)0x6e58b8;
            if (x2 >= x1 /* unsigned */) {
                x0 = x28;
                return x0;
            } else {
                x1 = sp;
                __asm("lsr x2, x1, #0x1a");
                if (x2 < 0x400000 /* unsigned */) {
                    x3 = *(uint64_t*)0x6d8f78;
                    x27 = *(void*)(x3);
                    x2 = *(void*)(x3 + (x2 << 3));
                    if (x2 == 0) {
                        x2 = xzr;
                    } else {
                        __asm("lsr x3, x1, #0xa");
                        x3 &= 0xfff8;
                        x2 = *(void*)(x2 + x3);
                    }
                } else {
                    x2 = xzr;
                }
                if (x2 == 0) {
                    x3 = xzr;
                } else {
                    x3 = x2 + 0x63;
                    w3 = *(void*)(x3);
                    __asm("ubfx x3, x3, #0x0, #0x8");
                    __asm("cset x3, eq");
                }
                if (((w3 >> 0) & 1) == 0) {
                    x0 = xzr;
                    return x0;
                } else {
                    x3 = *(void*)(x2 + 0x18);
                    if (x1 <= x3 /* unsigned */) {
                        x0 = xzr;
                        return x0;
                    } else {
                        x2 = *(void*)(x2 + 0x70);
                        if (x1 >= x2 /* unsigned */) {
                            x0 = xzr;
                            return x0;
                        } else {
                            x0 = *(void*)(x3);
                            return x0;
                        }
                    }
                }
            }
        }
    }
}

