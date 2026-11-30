// sub_326510 at 0x326510, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_326510(int64_t x0)
{
    __asm("lsr x1, x0, #0x1a");
    if (x1 < 0x400000 /* unsigned */) {
        x2 = *(uint64_t*)0x6d9f78;
        x27 = *(void*)(x2);
        x1 = *(void*)(x2 + (x1 << 3));
        if (x1 == 0) {
            x1 = xzr;
        } else {
            __asm("lsr x2, x0, #0xa");
            x2 &= 0xfff8;
            x1 = *(void*)(x1 + x2);
        }
    } else {
        x1 = xzr;
    }
    if (x1 == 0) {
        x2 = 1;
    } else {
        x2 = x1 + 0x63;
        w2 = *(void*)(x2);
        __asm("ubfx x2, x2, #0x0, #0x8");
        __asm("cset x2, ne");
    }
    if (((w2 >> 0) & 1) != 0) {
        x0 = xzr;
        return x0;
    } else {
        x2 = *(void*)(x1 + 0x18);
        if (x0 < x2 /* unsigned */) {
            x0 = xzr;
            return x0;
        } else {
            x2 = *(void*)(x1 + 0x70);
            if (x0 < x2 /* unsigned */) {
                x0 = x1;
                return x0;
            } else {
                x0 = xzr;
                return x0;
            }
        }
    }
}

