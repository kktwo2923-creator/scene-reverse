// sub_5caf80 at 0x5caf80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5caf80(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    x8 = x1;
    __asm("sbcs xzr, x1, x3");
    if (x0 >= x2 /* unsigned */) {
        if (x3 == 0) {
            if (x8 >= x2 /* unsigned */) {
                __asm("udiv x1, x8, x2");
                __asm("clz x10, x2");
                __asm("mvn w9, w10");
                __asm("lsr x12, x0, #0x1");
                __asm("lsl x11, x2, x10");
                __asm("lsl x13, x0, x10");
                __asm("lsr x9, x12, x9");
                __asm("lsr x12, x11, #0x20");
                x14 = x11 & 0xffffffff;
                __asm("lsr x15, x13, #0x20");
                x13 &= 0xffffffff;
                x8 = x1 * x2;
                __asm("lsl x8, x8, x10");
                x9 = x8 | x9;
                __asm("udiv x8, x9, x12");
                x16 = x8 * x12;
                return sub_5cb140(); /* tail call */
            } else {
                __asm("clz x10, x2");
                __asm("lsr x12, x0, #0x1");
                __asm("mvn w9, w10");
                __asm("lsl x11, x2, x10");
                __asm("lsl x8, x8, x10");
                __asm("lsr x9, x12, x9");
                __asm("lsr x12, x11, #0x20");
                x9 = x8 | x9;
                __asm("lsl x13, x0, x10");
                x14 = x11 & 0xffffffff;
                __asm("lsr x15, x13, #0x20");
                __asm("udiv x8, x9, x12");
                x13 &= 0xffffffff;
                x16 = x8 * x12;
                while (true) {
                    __asm("lsr x17, x8, #0x20");
                    if (x17 != 0) {
label_5cb080:
                        x16 += x12;
                        x8 -= 1;
                        __asm("lsr x17, x16, #0x20");
                        if (x17 != 0) break;
                        continue;
                    } else {
                        x17 = x8 * x14;
                        x0 = x15 | (x16 << 32);
                        if (x17 > x0 /* unsigned */) {
                            goto label_5cb080;
                        } else {
                            break;
                        }
                        break;
                    }
                    break;
                }
                x9 = x15 | (x9 << 32);
                x15 = x8 * x11;
                __asm("udiv x9, x15, x12");
                x16 = x9 * x12;
                while (true) {
                    __asm("lsr x17, x9, #0x20");
                    if (x17 != 0) {
label_5cb0bc:
                        x16 += x12;
                        x9 -= 1;
                        __asm("lsr x17, x16, #0x20");
                        if (x17 != 0) break;
                        continue;
                    } else {
                        x17 = x9 * x14;
                        x0 = x13 | (x16 << 32);
                        if (x17 > x0 /* unsigned */) {
                            goto label_5cb0bc;
                        } else {
                            break;
                        }
                        break;
                    }
                    break;
                }
                return sub_5cb194(x0, xzr); /* tail call */
            }
        } else {
            __asm("clz x10, x3");
            __asm("clz x12, x8");
            x9 = xzr;
            w11 = w10 - w12;
            if (w11 >= 0) {
                __asm("mvn w13, w11");
                __asm("lsr x14, x2, #0x1");
                __asm("lsl x15, x3, x11");
                __asm("lsl x16, x2, x11");
                __asm("lsr x13, x14, x13");
                x11 = x15 | x13;
                __asm("mvn w13, w10");
                __asm("csel x10, x16, x11, ne");
                __asm("csel x11, xzr, x16, ne");
                w12 = w13 + w12;
                while (true) {
                    __asm("mvn x13, x0");
                    __asm("mvn x14, x8");
                    xzr = x11 + x13;
                    __asm("adc x13, x10, x14");
                    __asm("csel x14, x11, xzr, ne");
                    __asm("csel x15, x10, xzr, ne");
                    x0 -= x14;
                    __asm("extr x11, x10, x11, #0x1");
                    __asm("extr x9, x9, x13, #0x3f");
                    __asm("sbc x8, x8, x15");
                    __asm("lsr x10, x10, #0x1");
                    w12 += 1;
                    if (w12 >= 0 /* unsigned */) break;
                }
            }
            if (x4 != 0) {
                *(void*)(x4)[0] = x0; *(void*)(x4)[1] = x8;
            }
            x1 = xzr;
            x0 = x9;
            return x0;
        }
    } else {
        x9 = xzr;
        if (x4 == 0) {
            x1 = xzr;
            x0 = x9;
            return x0;
        } else {
            x1 = xzr;
            *(void*)(x4)[0] = x0; *(void*)(x4)[1] = x8;
            x0 = x9;
            return x0;
        }
    }
}

