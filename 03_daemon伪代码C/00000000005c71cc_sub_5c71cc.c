// sub_5c71cc at 0x5c71cc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c71cc(int64_t x2)
{
    __asm("movi v0.2d, #0x0");
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    if (w2 >= 1) {
        x8 = xzr;
        w9 = w2;
        w10 = 1;
        x11 = sp;
        while (true) {
label_5c7214:
            w12 = *(void*)(x1 + (x8 << 2));
            if (w12 == 1) {
                if (x8 <= 0x3ff /* unsigned */) {
                    __asm("lsr x12, x8, #0x3");
                    __asm("lsl x14, x10, x8");
                    x12 &= 0x1ffffffffffffff8;
                    x13 = *(void*)(x11 + x12);
                    x13 |= x14;
                    *(void*)(x11 + x12) = x13;
                }
            }
        }
    }
    sub_5cb370(x0, 0x80, sp);
    return x0;
    x8 += 1;
    if (x9 != x8) {
        goto label_5c7214;
    }
    sub_5cb370(x0, 0x80, sp);
    return x0;
}

