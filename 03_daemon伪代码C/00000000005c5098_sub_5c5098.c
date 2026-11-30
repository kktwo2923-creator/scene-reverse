// sub_5c5098 at 0x5c5098, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c5098(int64_t x0)
{
    stack_110 = 0;
    stack_128 = x28;
    stack_130[0] = x22; stack_130[1] = x21;
    stack_140[0] = x20; stack_140[1] = x19;
    w19 = w0;
    x20 = sp + 0x88;
    x8 = *(uint64_t*)0x6e2d00;
    if (x8 == 0) {
        x0 = sub_5cb230(0x27);
        __asm("lsl x9, x0, #0x6");
        x10 = x9 + x0;
        *(uint64_t*)0x6e2d08 = x9;
        *(void*)(x22 + 0xd00) = x10;
    }
    __asm("movi v1.2d, #0x0");
    0 = *(uint64_t*)0xf3110;
    0 = *(uint64_t*)0xf3060;
    w9 = 0x401;
    *(void*)(x20 + 8) = 0;
    0 = *(uint64_t*)0xf3160;
    *(void*)(x20 + 0x40)[0] = 0; *(void*)(x20 + 0x40)[1] = 0;
    *(void*)(x20 + 0x60)[0] = 0; *(void*)(x20 + 0x60)[1] = 0;
    *(void*)(x20 + 0x30) = 0;
    stack_88 = 0;
    stack_108 = xzr;
    stack_b0 = x9;
    *(void*)(x20 + 0x18) = 0;
    x0 = sub_5cb220(0xf1, sp + 0x88, -1, w19, -1, 8);
    x20 = x0;
    if (((w20 >> 31) & 1) != 0) {
        sub_5cb240("r", w19);
    } else {
        __asm("movi v0.2d, #0x0");
        w8 = 1;
        stack_80 = xzr;
        stack_20[0] = 0; stack_20[1] = 0;
        stack_40[0] = 0; stack_40[1] = 0;
        stack_60[0] = 0; stack_60[1] = 0;
        stack_10 = 0;
        stack_0 = 0;
        stack_8 = x8;
        stack_28 = x8;
        x0 = sub_5cb220(0xf1, sp, -1, w19, w20, 8);
        x21 = x0;
        if (((w21 >> 31) & 1) != 0) {
            sub_5cb240("l/runtime/atomic.(*Int32).CompareAndSwap", w19);
            w21 = wzr;
        }
        x0 = sub_5cb250(xzr, *(void*)(x22 + 0xd00), 3, 1, w20, xzr);
        xzr = x0 + 1;
        if (xzr == 0) {
            sub_5cb240(".Init64", w19);
            if (w21 != 0) {
                sub_5cb270(w21);
            }
            sub_5cb270(w20);
        } else {
            __asm("sbfiz x10, x19, #0x3, #0x20");
            x8 += 0xd10;
            x11 = *(void*)(x22 + 0xd00);
            x12 += 0xd90;
            x9 = *(uint64_t*)0x6e2d08;
            *(void*)(x8 + x10) = x0;
            x8 += 0xe10;
            __asm("sbfiz x19, x19, #0x2, #0x20");
            *(void*)(x8 + x10) = xzr;
            x8 = x11 - x9;
            x8 = x0 + x8;
            x9 += 0xe90;
            *(void*)(x12 + x10) = x8;
            x8 += 0xf90;
            *(void*)(x9 + x10) = xzr;
            x9 += 0xf10;
            *(void*)(x8 + x10) = xzr;
            x8 += 16;
            *(void*)(x9 + x10) = xzr;
            x9 += 0x190;
            *(void*)(x8 + x10) = xzr;
            x8 += 0x90;
            *(void*)(x9 + x10) = xzr;
            *(void*)(x8 + x10) = xzr;
            x8 += 0x110;
            *(void*)(x8 + x10) = xzr;
            x8 += 0x210;
            *(void*)(x8 + x19) = w21;
            sub_5cb260(w20, 0x2400, 1);
            x8 += 0x250;
            *(void*)(x8 + x19) = w20;
        }
    }
    x20 = stack_140[0]; x19 = stack_140[1];
    x22 = stack_130[0]; x21 = stack_130[1];
    x28 = stack_128;
    0 = stack_110;
    return x0;
}

