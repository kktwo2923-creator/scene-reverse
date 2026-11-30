// sub_5c868c at 0x5c868c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c868c(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_a0[0] = x24; stack_a0[1] = x23;
    stack_b0[0] = x22; stack_b0[1] = x21;
    stack_c0[0] = x20; stack_c0[1] = x19;
    w21 = w1;
    x8 = &data_696078;
    __asm("sxtw x24, w21");
    w20 = w2;
    w19 = w0;
    x23 = x8 + (x24 << 5);
    w8 = 0x88;
    __asm("movi v0.2d, #0x0");
    w9 = *(void*)(x23 + 8);
    stack_88 = xzr;
    stack_8[0] = w9; stack_8[1] = w8;
    x8 = *(void*)(x23 + 16);
    w9 = 11;
    stack_78 = 0;
    stack_68 = 0;
    stack_10 = x8;
    __asm("cset w8, ne");
    stack_58 = 0;
    stack_48 = 0;
    stack_38 = 0;
    stack_28 = 0;
    stack_18 = 0;
    stack_28[0] = x9; stack_28[1] = x8;
    w0 = sub_5cb220(0xf1, sp + 8, -1, w19, w20, xzr);
    w22 = w0;
    if (w21 <= 1 /* unsigned */) {
        if (((w22 >> 31) & 1) != 0) {
            w8 = 4;
            stack_8 = w8;
            if (w21 == 0) {
label_5c874c:
                stack_10 = x8;
            } else {
                if (w21 == 1) {
                    w8 = 3;
                    goto label_5c874c;
                }
            }
            w0 = sub_5cb220(0xf1, sp + 8, -1, w19, w20, xzr);
            x22 = x0;
        }
    }
    if (((w22 >> 31) & 1) != 0) {
        x8 += 0xc2c;
        x8 += ((int64_t)(int32_t)w19 << 3);
        x8 += x24;
        w9 = *(void*)(x8);
        if (w9 == 0) {
            w9 = 1;
            x20 = *(void*)(x23);
            *(void*)(x8) = w9;
            w0 = sub_5cb2c0();
            sub_5cb240("mem-perf: skip %s on cpu%d (errno=%d)\n", x20, w19, *(void*)(x0));
        }
    }
    w0 = w22;
    x20 = stack_c0[0]; x19 = stack_c0[1];
    x22 = stack_b0[0]; x21 = stack_b0[1];
    x24 = stack_a0[0]; x23 = stack_a0[1];
    return w0;
}

