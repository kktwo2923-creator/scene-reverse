// sub_32cda0 at 0x32cda0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32cda0(int64_t x0, int64_t x1)
{
    x2 = *(void*)(x0 + 8);
    x3 = x1 - 1;
    x4 = x2;
    x5 = 1;
    while (true) {
        if (x3 == 0) {
            goto label_32cde4;
        } else {
            if (x5 >= x3 /* unsigned */) {
                goto label_32cddc;
            } else {
                __asm("lsr x6, x2, x5");
                x2 &= x6;
                if (x2 != 0) {
                    x3 -= x5;
                    x5 += x5;
                    continue;
                } else {
                    goto label_32cdd4;
                }
                break;
            }
            break;
        }
        break;
    }
label_32cdec:
    if (x2 < 0x40 /* unsigned */) {
        x3 = 1;
        __asm("lsl x3, x3, x1");
        x5 = *(void*)(x0 + 16);
        __asm("csel x3, x3, xzr, lo");
        x3 -= 1;
        __asm("lsl x3, x3, x2");
        x5 = x3 & x5;
        __asm("fmov d0, x5");
        __asm("cnt v0.8b, v0.8b");
        __asm("uaddlv h0, v0.8b");
        __asm("fmov x5, d0");
        __asm("bic x4, x4, x3");
        *(void*)(x0 + 8) = x4;
        x4 = *(void*)(x0 + 16);
        __asm("bic x3, x4, x3");
        *(void*)(x0 + 16) = x3;
        x3 = *(void*)(x0);
        x0 = x3 + (x2 << 13);
        __asm("lsl x1, x5, #0xd");
        return x0;
    } else {
        x0 = xzr;
        x1 = xzr;
        return x0;
    }
label_32cdd4:
    x2 = 0x40;
    goto label_32cdec;
label_32cddc:
    __asm("lsr x3, x2, x3");
    x2 &= x3;
label_32cde4:
    __asm("rbit x2, x2");
    __asm("clz x2, x2");
    goto label_32cdec;
}

