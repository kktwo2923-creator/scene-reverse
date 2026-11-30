// sub_3596d0 at 0x3596d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3596d0()
{
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    x3 += 1;
    *(void*)(x2 + 0x108) = w3;
    x0 = *(void*)(x28 + 0x30);
    x27 = *(void*)(x0);
    x2 = x0 + 0x320;
    w3 = *(void*)(x2);
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 0) {
        w2 = *(void*)(x0 + 0x350);
        x2 += 1;
        *(void*)(x0 + 0x350) = w2;
        x1 = *(void*)(x0 + 0x358);
        return x0;
    } else {
        x3 = 1;
        *(void*)(x2) = w3;
        x3 += 0x538;
        x1 = *(uint64_t*)0x6bd538;
        if (x1 != 0) {
            *(void*)(x0 + 0x358) = x1;
            return x0;
        } else {
            *(void*)(x2) = wzr;
            x2 = *(void*)(x0 + 0x108);
            x3 = x2 - 1;
            *(void*)(x0 + 0x108) = w3;
            if (w2 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
            x0 = xzr;
            x1 = xzr;
            return x0;
        }
    }
}

