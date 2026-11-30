// sub_5c725c at 0x5c725c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c725c(int64_t x2)
{
    stack_110 = x28;
    __asm("movi v0.2d, #0x0");
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    stack_80[0] = 0; stack_80[1] = 0;
    stack_a0[0] = 0; stack_a0[1] = 0;
    stack_c0[0] = 0; stack_c0[1] = 0;
    stack_e0[0] = 0; stack_e0[1] = 0;
    if (w2 >= 1) {
        x8 = xzr;
        w9 = w2;
        w10 = 1;
        x11 = sp + 0x80;
        while (true) {
label_5c72b8:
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
label_5c72e8:
    w0 = sub_5cb380(x0, 0x80, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
        w0 = sub_5cb390(sp + 0x80, sp, 0x80);
        __asm("cset w0, eq");
    }
    x28 = stack_110;
    return w0;
    x8 += 1;
    if (x9 != x8) {
        goto label_5c72b8;
    }
    goto label_5c72e8;
}

