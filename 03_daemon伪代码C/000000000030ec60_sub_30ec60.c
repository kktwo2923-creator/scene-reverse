// sub_30ec60 at 0x30ec60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ec60(int64_t x3, int64_t x4)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_50 = x3;
    stack_58 = x4;
    stack_20 = x3;
    while (true) {
        if (x2 != 0) {
            goto label_30ed9c;
        } else {
            if (x3 == 0) {
                goto label_30ed7c;
            } else {
                x5 = x1 + 0x200;
                x6 = *(void*)(x3 + 8);
                x6 += x0;
                if (x5 < x6 /* unsigned */) {
                    x1 = x0;
                    x0 = x5;
                } else {
                    x6 = *(void*)(x3);
                    x0 = x6 + x0;
                    x1 = x0;
                }
                if (x4 <= x0 /* unsigned */) {
                    break;
                } else {
                    w5 = *(void*)(x3 + 0x14);
                    if (((w5 >> 4) & 1) != 0) {
                        stack_10 = x0;
                        x0 = sub_35d100(x3, x1);
                        x1 = stack_18;
                        x3 = stack_20;
                        x4 = stack_58;
                        x5 = x0;
                        x0 = stack_10;
                    } else {
                        x5 = *(void*)(x3 + 0x20);
                    }
                    x6 = x0 - x1;
                    x7 = x0 + 0x200;
                    x5 += ((uint64_t)x6 >> 6);
                    x5 = *(void*)(x5);
                    if (x4 >= x7 /* unsigned */) {
                        x8 = 1;
                        x10 = 0x40;
                    } else {
                        x6 = x0 - x4;
                        x6 += 0x200;
                        __asm("lsr x7, x6, #0x3");
                        x8 = 1;
                        __asm("lsl x9, x8, x7");
                        x10 = 0x40;
                        x6 = x10 - ((uint64_t)x6 >> 3);
                        __asm("csel x7, x9, xzr, lo");
                        x7 -= 1;
                        __asm("lsl x7, x7, x6");
                        __asm("csel x6, x7, xzr, lo");
                        __asm("bic x5, x5, x6");
                    }
                    x2 = x5;
                    x6 = x0;
                    x0 = x1;
                    x1 = x6;
                    continue;
                }
            }
        }
    }
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30ed7c:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30ed9c:
    __asm("rbit x5, x2");
    __asm("clz x5, x5");
    x6 = x2 - 1;
    x2 = x6 & x2;
    x4 = x1 + (x5 << 3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

