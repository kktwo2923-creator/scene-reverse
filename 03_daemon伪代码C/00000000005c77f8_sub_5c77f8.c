// sub_5c77f8 at 0x5c77f8, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c77f8(int64_t x0)
{
    stack_110[0] = x28; stack_110[1] = x21;
    stack_120[0] = x20; stack_120[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    w8 = *(void*)(x19 + 16);
    x20 = x0;
    __asm("movi v0.2d, #0x0");
    w0 = *(void*)(x19);
    x9 = *(void*)(x19 + 8);
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    stack_40[0] = 0; stack_40[1] = 0;
    stack_60[0] = 0; stack_60[1] = 0;
    stack_80[0] = 0; stack_80[1] = 0;
    stack_a0[0] = 0; stack_a0[1] = 0;
    stack_c0[0] = 0; stack_c0[1] = 0;
    stack_e0[0] = 0; stack_e0[1] = 0;
    if (w8 >= 1) {
        x10 = xzr;
        w11 = 1;
        x12 = sp + 0x80;
        while (true) {
label_5c786c:
            w13 = *(void*)(x9 + (x10 << 2));
            if (w13 == 1) {
                if (x10 <= 0x3ff /* unsigned */) {
                    __asm("lsr x13, x10, #0x3");
                    __asm("lsl x15, x11, x10");
                    x13 &= 0x1ffffffffffffff8;
                    x14 = *(void*)(x12 + x13);
                    x14 |= x15;
                    *(void*)(x12 + x13) = x14;
                }
            }
        }
    }
label_5c789c:
    x0 = sub_5cb380(x0, 0x80, sp);
    wzr = w0 + 1;
    if (wzr == 0) {
        w21 = -1;
    } else {
        x0 = sub_5cb390(sp + 0x80, sp, 0x80);
        __asm("cset w21, eq");
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x18) = w21;
    x20 = stack_120[0]; x19 = stack_120[1];
    x28 = stack_110[0]; x21 = stack_110[1];
    return x0;
    x10 += 1;
    if (x8 != x10) {
        goto label_5c786c;
    }
    goto label_5c789c;
}

