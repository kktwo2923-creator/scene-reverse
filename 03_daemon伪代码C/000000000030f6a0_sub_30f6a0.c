// sub_30f6a0 at 0x30f6a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f6a0(int64_t x3)
{
    stack_20 = x30;
    stack_8 = x29;
    w4 = *(void*)(x3 + 0x14);
    if (((w4 >> 4) & 1) != 0) {
        stack_28 = x0;
        stack_40 = x3;
        x0 = sub_35d100(x3, x1, x2);
        x1 = stack_30;
        x2 = stack_38;
        x3 = stack_40;
        x4 = x0;
        x0 = stack_28;
    } else {
        x4 = *(void*)(x3 + 0x20);
    }
    x27 = *(void*)(x4);
    x3 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
    if (x3 == 8) {
        __asm("lsr x2, x2, #0x3");
        x3 = 1;
        __asm("lsl x4, x3, x2");
        __asm("csel x2, x4, xzr, lo");
        x2 -= 1;
    } else {
        x4 = *(void*)(x4);
        x6 = x3;
        x7 = x4;
        while (true) {
            if (x2 > x3 /* unsigned */) {
                __asm("lsr x8, x3, #0x3");
                __asm("lsl x9, x7, x8");
                x3 += x6;
                x5 += x6;
                __asm("csel x8, x9, xzr, lo");
                x4 |= x8;
                continue;
            } else {
                break;
            }
            break;
        }
        x3 = 1;
        x2 = x4;
    }
    x4 = *(void*)(x0 + 0x68);
    x6 = *(void*)(x0 + 0x18);
    x7 = x4 - 16;
    x8 = 0x1f80;
    x8 += x6;
    if (x7 <= 0x1f0 /* unsigned */) {
        x7 = 0x1f00;
        x8 = x7 + x6;
    }
    x1 -= x6;
    __asm("ubfx x6, x1, #0x3, #0x6");
    x7 = x6 + ((uint64_t)x4 >> 3);
    __asm("lsr x9, x1, #0x3");
    __asm("lsr x1, x1, #0x9");
    if (x7 <= 0x40 /* unsigned */) {
        __asm("lsr x4, x4, #0x3");
        __asm("lsl x3, x3, x4");
        __asm("lsl x2, x2, x9");
        x1 = x8 + (x1 << 3);
        x6 = *(void*)(x1);
        __asm("csel x3, x3, xzr, lo");
        x3 -= 1;
        __asm("lsl x3, x3, x9");
        __asm("bic x3, x6, x3");
        x2 = x3 | x2;
        *(void*)(x1) = x2;
    } else {
        x4 = 0x40;
        x4 -= x6;
        x6 = x7 - 0x40;
        x7 = x1 + 1;
        x10 = -1;
        __asm("lsr x10, x10, x4");
        __asm("lsl x9, x2, x9");
        __asm("lsl x3, x3, x6");
        __asm("lsr x2, x2, x4");
        x1 = x8 + (x1 << 3);
        x11 = *(void*)(x1);
        x7 = x8 + (x7 << 3);
        __asm("csel x3, x3, xzr, lo");
        x3 = xzr - x3;
        __asm("csel x4, x10, xzr, lo");
        __asm("csel x2, x2, xzr, lo");
        x4 = x11 & x4;
        x4 |= x9;
        *(void*)(x1) = x4;
        x1 = *(void*)(x7);
        x1 = x3 & x1;
        x1 |= x2;
        *(void*)(x7) = x1;
    }
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

