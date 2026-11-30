// sub_30edc0 at 0x30edc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30edc0(int64_t x1, int64_t x3, int64_t x4, int64_t x5)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_60 = x3;
    x6 = x1 + x4;
    if (x5 <= x6 /* unsigned */) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x3 == 0) {
            __asm("lsr x4, x4, #0x3");
            x6 = 1;
            __asm("lsl x7, x6, x4");
            x8 = x1 + 0x200;
            __asm("csel x4, x7, xzr, lo");
            x4 = xzr - x4;
            x4 = x2 & x4;
            if (x5 < x8 /* unsigned */) {
                x5 = x1 - x5;
                x5 += 0x200;
                __asm("lsr x7, x5, #0x3");
                __asm("lsl x6, x6, x7");
                x8 = 0x40;
                x5 = x8 - ((uint64_t)x5 >> 3);
                __asm("csel x6, x6, xzr, lo");
                x6 -= 1;
                __asm("lsl x6, x6, x5");
                __asm("csel x5, x6, xzr, lo");
                __asm("bic x4, x4, x5");
            }
            x2 = x4;
            x3 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x7 = *(void*)(x3);
            if (x4 < x7 /* unsigned */) {
                x8 = x4 & -0x200;
                x4 = x1 + x8;
label_30ee1c:
                stack_70 = x5;
                stack_30 = x3;
                x8 = x4 - x0;
                x9 = *(void*)(x3 + 8);
                if (x9 > x8 /* unsigned */) {
                    w7 = *(void*)(x3 + 0x14);
                    if (((w7 >> 4) & 1) != 0) {
                        stack_28 = x8;
                        stack_18 = x0;
                        x0 = sub_35d100(x3, x1, x2, x3, x4, x5, x6);
                        x3 = stack_30;
                        x4 = stack_20;
                        x5 = stack_70;
                        x6 = stack_10;
                        x8 = stack_28;
                        x7 = x0;
                        x0 = stack_18;
                    } else {
                        x7 = *(void*)(x3 + 0x20);
                    }
                    x9 = x6 - x4;
                    __asm("lsr x9, x9, #0x3");
                    x10 = 1;
                    __asm("lsl x11, x10, x9");
                    x7 += ((uint64_t)x8 >> 6);
                    x7 = *(void*)(x7);
                    __asm("csel x8, x11, xzr, lo");
                    x8 = xzr - x8;
                    x6 = x7 & x8;
label_30ef04:
                    x7 = x4 + 0x200;
                    if (x5 < x7 /* unsigned */) {
                        x5 = x4 - x5;
                        x5 += 0x200;
                        __asm("lsr x7, x5, #0x3");
                        x8 = 1;
                        __asm("lsl x8, x8, x7");
                        x9 = 0x40;
                        x5 = x9 - ((uint64_t)x5 >> 3);
                        __asm("csel x7, x8, xzr, lo");
                        x7 -= 1;
                        __asm("lsl x7, x7, x5");
                        __asm("csel x5, x7, xzr, lo");
                        __asm("bic x6, x6, x5");
                    }
                    x1 = x4;
                    x2 = x6;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x4 = x7 + x0;
                    w6 = *(void*)(x3 + 0x14);
                    if (((w6 >> 4) & 1) != 0) {
                        x0 = sub_35d100(x3, x1, x2, x3, x4);
                        x3 = stack_30;
                        x4 = stack_28;
                        x5 = stack_70;
                        x6 = x0;
                    } else {
                        x6 = *(void*)(x3 + 0x20);
                    }
                    x27 = *(void*)(x6);
                    if (x5 <= x4 /* unsigned */) {
                        x0 = xzr;
                        x1 = xzr;
                        x2 = xzr;
                        x3 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x6 = *(void*)(x6);
                        x0 = x4;
                        goto label_30ef04;
                    }
                }
            } else {
                x8 = x1 - x0;
                x8 = x4 + x8;
                if (x7 == 0) {
                    sub_333200();
                } else {
                    __asm("udiv x8, x8, x7");
                    x8 *= x7;
                    x0 += x8;
                    x4 -= x8;
                    x4 &= -0x200;
                    x4 = x0 + x4;
                    goto label_30ee1c;
                }
            }
        }
    }
}

