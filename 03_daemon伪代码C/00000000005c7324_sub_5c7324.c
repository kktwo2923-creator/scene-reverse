// sub_5c7324 at 0x5c7324, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c7324(int64_t x1, int64_t x2)
{
    stack_90[0] = x20; stack_90[1] = x19;
    __asm("movi v0.2d, #0x0");
    w20 = w2;
    x19 = x1;
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    w0 = sub_5cb380(x0, 0x80, sp);
    wzr = w0 + 1;
    if (wzr != 0) {
        if (w20 >= 1) {
            x8 = xzr;
            w9 = w20;
            x10 = sp;
            while (true) {
label_5c73a0:
                if (x8 <= 0x3ff /* unsigned */) {
                    __asm("lsr x11, x8, #0x3");
                    x11 &= 0x1ffffffffffffff8;
                    x11 = *(void*)(x10 + x11);
                    __asm("lsr x11, x11, x8");
                    w11 &= 1;
                } else {
                    w11 = wzr;
                }
            }
        }
label_5c73b0:
        w0 = wzr;
    }
    x20 = stack_90[0]; x19 = stack_90[1];
    return w0;
    *(void*)(x19 + (x8 << 2)) = w11;
    x8 += 1;
    if (x9 != x8) {
        goto label_5c73a0;
    }
    goto label_5c73b0;
}

