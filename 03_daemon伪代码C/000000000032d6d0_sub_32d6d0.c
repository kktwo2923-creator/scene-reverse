// sub_32d6d0 at 0x32d6d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d6d0()
{
    x1 = xzr;
    x2 = xzr;
    x3 = -1;
    x4 = xzr;
    while (true) {
        if (x1 >= 8) {
            break;
        } else {
            x27 = *(void*)(x0);
            x5 = *(void*)(x0 + (x1 << 3));
            if (x5 != 0) {
                __asm("rbit x6, x5");
                __asm("clz x6, x6");
                x6 += x2;
                __asm("clz x2, x5");
                xzr = x3 + 1;
                __asm("csel x3, x6, x3, eq");
                __asm("csel x4, x6, x4, lo");
            } else {
                x2 += 0x40;
            }
            x1 += 1;
            continue;
        }
        break;
    }
    xzr = x3 + 1;
    if (xzr == 0) {
        x0 = 0x8000040000200;
        return x0;
    } else {
        __asm("csel x1, x2, x4, lo");
        if (x1 >= 0x3e /* unsigned */) {
            if (x1 != 0x200000) {
                x3 &= 0x1fffff;
                x1 &= 0x1fffff;
                x1 = x3 | (x1 << 21);
                x2 &= 0x1fffff;
                x1 |= (x2 << 42);
            } else {
                x1 = -0x8000000000000000;
            }
            x0 = x1;
            return x0;
        } else {
            x4 = xzr;
            while (true) {
                if (x4 >= 8) {
                    break;
                } else {
                    x27 = *(void*)(x0);
                    x5 = *(void*)(x0 + (x4 << 3));
                    __asm("rbit x6, x5");
                    __asm("clz x6, x6");
                    __asm("lsr x5, x5, x6");
                    x6 = x5 + 1;
                    if ((x5 & x6) != 0) {
                        x6 = 1;
                        x7 = x1;
                        while (true) {
                            if (x7 == 0) {
label_32d800:
                                __asm("mvn x7, x5");
                                __asm("rbit x7, x7");
                                __asm("clz x7, x7");
                                __asm("lsr x5, x5, x7");
                                __asm("rbit x7, x5");
                                __asm("clz x7, x7");
                                __asm("lsr x5, x5, x7");
                                x8 = x5 + 1;
                                x1 = x7 + x1;
                                if ((x5 & x8) != 0) {
                                    continue;
                                } else {
                                    goto label_32d82c;
                                }
                                break;
                            } else {
                                if (x6 >= x7 /* unsigned */) {
                                    __asm("lsr x7, x5, x7");
                                    x5 |= x7;
                                    x7 = x5 + 1;
                                    if ((x5 & x7) == 0) {
                                        break;
                                    } else {
                                        goto label_32d800;
                                    }
                                    break;
                                } else {
                                    __asm("lsr x8, x5, x6");
                                    x5 |= x8;
                                    x8 = x5 + 1;
                                    if ((x5 & x8) != 0) {
                                        x7 -= x6;
                                        x6 += x6;
                                        continue;
                                    } else {
                                        goto label_32d7e8;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                    }
label_32d788:
                    x4 += 1;
                    continue;
                }
                break;
            }
            if (x1 != 0x200000) {
                x3 &= 0x1fffff;
                x1 &= 0x1fffff;
                x1 = x3 | (x1 << 21);
                x2 &= 0x1fffff;
                x1 |= (x2 << 42);
            } else {
                x1 = -0x8000000000000000;
            }
            x0 = x1;
            return x0;
        }
    }
label_32d7e8:
    goto label_32d788;
label_32d82c:
    goto label_32d788;
}

