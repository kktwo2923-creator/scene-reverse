// sub_2f3b00 at 0x2f3b00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f3b00(int64_t x1)
{
    if (x1 == 0) {
        x0 = -1;
        return x0;
    } else {
        x11 = x0;
        x5 = 0x40100401;
        __asm("dup v0.16b, w2");
        x3 = x0 & -0x20;
        __asm("dup v5.4s, w5");
        x9 = x0 & 0x1f;
        x10 = x1 & 0x1f;
        if (x9 == 0) {
            while (true) {
label_2f3b64:
                __asm("ld1 {v1.16b, v2.16b}, [x3], #0x20");
                x1 -= 0x20;
                __asm("cmeq v3.16b, v1.16b, v0.16b");
                __asm("cmeq v4.16b, v2.16b, v0.16b");
                if (x1 <= 0 /* unsigned */) {
                    break;
                } else {
                    0 |= 0;
                    __asm("addp v6.2d, v6.2d, v6.2d");
                    __asm("mov x6, v6.d[0]");
                    if (x6 != 0) break;
                    continue;
                }
                break;
            }
            0 &= 0;
            0 &= 0;
            __asm("addp v6.16b, v3.16b, v4.16b");
            __asm("addp v6.16b, v6.16b, v6.16b");
            __asm("mov x6, v6.d[0]");
            if (!(/* AboveEq */ flags)) {
label_2f3ba0:
                x4 = x10 + x9;
                x4 &= 0x1f;
                x4 -= 0x20;
                x4 = xzr - (x4 << 1);
                __asm("lsl x6, x6, x4");
                __asm("lsr x6, x6, x4");
            }
        } else {
            __asm("ld1 {v1.16b, v2.16b}, [x3], #0x20");
            x4 = x9 - 0x20;
            x1 += x4;
            __asm("cmeq v3.16b, v1.16b, v0.16b");
            __asm("cmeq v4.16b, v2.16b, v0.16b");
            0 &= 0;
            0 &= 0;
            __asm("addp v6.16b, v3.16b, v4.16b");
            __asm("addp v6.16b, v6.16b, v6.16b");
            __asm("mov x6, v6.d[0]");
            __asm("lsl x4, x9, #0x1");
            __asm("lsr x6, x6, x4");
            __asm("lsl x6, x6, x4");
            if (x1 <= 0 /* unsigned */) {
                goto label_2f3ba0;
            } else {
                if (x6 == 0) {
                    goto label_2f3b64;
                }
            }
        }
        if (x6 == 0) {
            x0 = -1;
            return x0;
        } else {
            __asm("rbit x6, x6");
            x3 -= 0x20;
            __asm("clz x6, x6");
            x0 = x3 + ((uint64_t)x6 >> 1);
            x0 -= x11;
            return x0;
        }
    }
}

