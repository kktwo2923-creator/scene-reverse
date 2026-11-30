// sub_5c79c0 at 0x5c79c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c79c0(int64_t x0)
{
    stack_90 = x21;
    stack_a0[0] = x20; stack_a0[1] = x19;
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
    if (w8 >= 1) {
        x10 = xzr;
        w11 = 1;
        x12 = sp;
        while (true) {
label_5c7a24:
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
label_5c7a54:
    x0 = sub_5cb370(x0, 0x80, sp);
    w21 = w0;
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 0x18) = w21;
    x20 = stack_a0[0]; x19 = stack_a0[1];
    x21 = stack_90;
    return x0;
    x10 += 1;
    if (x8 != x10) {
        goto label_5c7a24;
    }
    goto label_5c7a54;
}

