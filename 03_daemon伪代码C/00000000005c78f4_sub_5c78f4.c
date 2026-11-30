// sub_5c78f4 at 0x5c78f4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c78f4(int64_t x0)
{
    stack_90[0] = x22; stack_90[1] = x21;
    stack_a0[0] = x20; stack_a0[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    __asm("movi v0.2d, #0x0");
    x20 = x0;
    x21 = *(void*)(x19 + 8);
    w22 = *(void*)(x19 + 16);
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    x0 = sub_5cb380(*(void*)(x19), 0x80, sp);
    wzr = w0 + 1;
    if (wzr == 0) {
        w21 = -1;
    } else {
        if (w22 >= 1) {
            x8 = xzr;
            x9 = sp;
            while (true) {
label_5c7980:
                if (x8 <= 0x3ff /* unsigned */) {
                    __asm("lsr x10, x8, #0x3");
                    x10 &= 0x1ffffffffffffff8;
                    x10 = *(void*)(x9 + x10);
                    __asm("lsr x10, x10, x8");
                    w10 &= 1;
                } else {
                    w10 = wzr;
                }
            }
        }
label_5c7990:
        w21 = wzr;
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x18) = w21;
    x20 = stack_a0[0]; x19 = stack_a0[1];
    x22 = stack_90[0]; x21 = stack_90[1];
    return x0;
    *(void*)(x21 + (x8 << 2)) = w10;
    x8 += 1;
    if (x22 != x8) {
        goto label_5c7980;
    }
    goto label_5c7990;
}

