// sub_32d9f0 at 0x32d9f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d9f0(int64_t x2)
{
    __asm("lsr x2, x2, #0x6");
    x3 = -1;
    x4 = -1;
    x5 = xzr;
    while (true) {
        if (x2 >= 8 /* unsigned */) {
            goto label_32daa4;
        } else {
            x27 = *(void*)(x0);
            x6 = *(void*)(x0 + (x2 << 3));
            xzr = x6 + 1;
            if (xzr != 0) {
                xzr = x3 + 1;
                if (xzr == 0) {
                    __asm("mvn x7, x6");
                    __asm("rbit x7, x7");
                    __asm("clz x7, x7");
                    x3 = x7 + (x2 << 6);
                }
                if (x5 != 0) {
                    __asm("rbit x7, x6");
                    __asm("clz x7, x7");
                    x8 = x7 + x5;
                    if (x1 <= x8 /* unsigned */) {
                        break;
                    } else {
                        if (x7 >= 0x40 /* unsigned */) {
                            x5 += 0x40;
                        } else {
                            __asm("clz x5, x6");
                            x6 = 0x40;
                            x6 -= x5;
                            x4 = x6 + (x2 << 6);
                        }
label_32da04:
                        x2 += 1;
                        continue;
                    }
                } else {
                    __asm("clz x5, x6");
                    x6 = 0x40;
                    x6 -= x5;
                    x4 = x6 + (x2 << 6);
                    goto label_32da04;
                }
            } else {
                x5 = xzr;
                goto label_32da04;
            }
        }
    }
    x0 = x4;
    x1 = x3;
    return x0;
label_32daa4:
    if (x1 <= x5 /* unsigned */) {
        x0 = x4;
        x1 = x3;
        return x0;
    } else {
        x0 = -1;
        x1 = x3;
        return x0;
    }
}

