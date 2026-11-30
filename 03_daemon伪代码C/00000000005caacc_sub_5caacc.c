// sub_5caacc at 0x5caacc, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5caacc(int64_t x0, int64_t x1, int64_t x2)
{
    stack_50[0] = x24; stack_50[1] = x23;
    stack_60[0] = x22; stack_60[1] = x21;
    stack_70[0] = x20; stack_70[1] = x19;
    __asm("movi v0.2d, #0x0");
    x19 = x2;
    x20 = x0;
    stack_0[0] = 0; stack_0[1] = 0;
    stack_20[0] = 0; stack_20[1] = 0;
    if (x1 != 0) {
        x9 = sp + 0x20;
        x8 = *(void*)(x1);
        x22 = x9 + 16;
        x21 = x1;
        stack_28 = x8;
        sub_5cb6b0(x22);
        x23 = xzr;
        while (true) {
label_5cab2c:
            x8 = *(void*)(x21 + 0x18);
            __asm("lsr x8, x8, x23");
            if (((w8 >> 0) & 1) != 0) {
                sub_5cb6c0(x22, w23 + 1);
            }
        }
label_5cab48:
        w8 = *(void*)(x21 + 8);
        x1 = sp + 0x20;
        w8 &= 0xfbffffff;
        stack_20 = w8;
    }
    x8 = sp;
    __asm("csel x2, xzr, x8, eq");
    w0 = sub_5cb6d0(w20);
    wzr = w0 + 1;
    if (wzr == 0) {
        w0 = sub_5cb2c0();
        w20 = *(void*)(x0);
    } else {
        w20 = w0;
        if (x19 != 0) {
            x9 = sp;
            x23 = xzr;
            x8 = stack_8;
            w24 = 1;
            x21 = x9 + 16;
            *(void*)(x19 + 0x18) = xzr;
            *(void*)(x19) = x8;
            while (true) {
label_5caba8:
                x22 = x23 + 1;
                w0 = sub_5cb6e0(x21, w22);
                if (w0 == 1) {
                    x8 = *(void*)(x19 + 0x18);
                    __asm("lsl x9, x24, x23");
                    x8 |= x9;
                    *(void*)(x19 + 0x18) = x8;
                }
            }
label_5cabe0:
            x8 = stack_0;
            *(void*)(x19 + 8) = x8;
        }
    }
    w0 = w20;
    x20 = stack_70[0]; x19 = stack_70[1];
    x22 = stack_60[0]; x21 = stack_60[1];
    x24 = stack_50[0]; x23 = stack_50[1];
    return w0;
    x23 += 1;
    if (x23 != 0x40) {
        goto label_5cab2c;
    }
    goto label_5cab48;
    x23 = x22;
    if (x22 != 0x40) {
        goto label_5caba8;
    }
    goto label_5cabe0;
}

