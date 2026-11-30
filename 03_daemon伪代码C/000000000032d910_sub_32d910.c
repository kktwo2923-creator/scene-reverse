// sub_32d910 at 0x32d910, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d910(int64_t x2)
{
    __asm("lsr x2, x2, #0x6");
    x3 = -1;
    x4 = xzr;
    while (true) {
        if (x2 >= 8 /* unsigned */) {
            goto label_32d9d0;
        } else {
            x27 = *(void*)(x0);
            x5 = *(void*)(x0 + (x2 << 3));
            __asm("mvn x6, x5");
            if (x6 != 0) {
                xzr = x3 + 1;
                if (xzr == 0) {
                    __asm("rbit x7, x6");
                    __asm("clz x7, x7");
                    x3 = x7 + (x2 << 6);
                }
                __asm("rbit x7, x5");
                __asm("clz x7, x7");
                x7 += x4;
                if (x1 <= x7 /* unsigned */) {
                    break;
                } else {
                    x4 = x1 - 1;
                    x7 = 1;
                    while (true) {
                        if (x4 == 0) {
                            goto label_32d9a8;
                        } else {
                            if (x7 >= x4 /* unsigned */) {
                                goto label_32d9a0;
                            } else {
                                __asm("lsr x8, x6, x7");
                                x6 &= x8;
                                if (x6 != 0) {
                                    x4 -= x7;
                                    x7 += x7;
                                    continue;
                                } else {
                                    goto label_32d998;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
label_32d9b0:
                    if (x4 < 0x40 /* unsigned */) {
                        goto label_32d9dc;
                    } else {
                        __asm("clz x4, x5");
label_32d920:
                        x2 += 1;
                        continue;
                    }
                }
            } else {
                x4 = xzr;
                goto label_32d920;
            }
        }
    }
    __asm("lsl x2, x2, #0x6");
    x0 = x2 - x4;
    x1 = x3;
    return x0;
label_32d998:
    x4 = 0x40;
    goto label_32d9b0;
label_32d9a0:
    __asm("lsr x4, x6, x4");
    x6 &= x4;
label_32d9a8:
    __asm("rbit x4, x6");
    __asm("clz x4, x4");
    goto label_32d9b0;
label_32d9d0:
    x0 = -1;
    x1 = x3;
    return x0;
label_32d9dc:
    x0 = x4 + (x2 << 6);
    x1 = x3;
    return x0;
}

