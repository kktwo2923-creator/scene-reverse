// sub_2f36a0 at 0x2f36a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_2f36a0(int64_t x3)
{
    x2 = x3;
    x11 = xzr;
    if (x1 != 0) {
        if (x1 >= 0x20 /* unsigned */) {
            x9 = x0 & 0x1f;
            if (x9 != 0) {
                x3 = x0 & -0x20;
                x3 += 0x20;
                while (true) {
                    w5 = *(void*)(x0);
                    __asm("cinc x11, x11, eq");
                    x1 -= 1;
                    if (x3 == x0) break;
                }
            }
            x9 = x1 & -0x20;
            if (x9 == 0) {
                while (true) {
label_2f36c0:
                    w5 = *(void*)(x0);
                    x1 -= 1;
                    __asm("cinc x11, x11, eq");
                    if (x1 == 0) break;
                }
            } else {
                x3 = x9 + x0;
                x5 = 1;
                __asm("dup v5.16b, w5");
                x1 -= x9;
                __asm("dup v0.16b, w2");
                0 ^= 0;
                0 ^= 0;
                while (true) {
                    __asm("ld1 {v1.16b, v2.16b}, [x0], #0x20");
                    __asm("cmeq v3.16b, v1.16b, v0.16b");
                    __asm("cmeq v4.16b, v2.16b, v0.16b");
                    0 &= 0;
                    0 &= 0;
                    __asm("addp v6.16b, v3.16b, v4.16b");
                    __asm("uaddlv h7, v6.16b");
                    0 += 0;
                    if (x3 == x0) break;
                }
                __asm("mov x6, v8.d[0]");
                x11 += x6;
                if (x1 != 0) {
                    goto label_2f36c0;
                }
            }
        } else {
            goto label_2f36c0;
        }
    }
    x0 = x11;
    return w5;
}

