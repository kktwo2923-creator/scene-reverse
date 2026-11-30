// sub_5c8840 at 0x5c8840, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c8840(int64_t x0)
{
    stack_110 = 0;
    stack_128 = x28;
    stack_130[0] = x22; stack_130[1] = x21;
    stack_140[0] = x20; stack_140[1] = x19;
    w19 = w0;
    x20 = sp + 0x88;
    x8 = *(uint64_t*)0x6e4cb8;
    if (x8 == 0) {
        x0 = sub_5cb230(0x27);
        __asm("lsl x9, x0, #0x6");
        x10 = x9 + x0;
        *(uint64_t*)0x6e4cc0 = x9;
        *(void*)(x22 + 0xcb8) = x10;
    }
    __asm("movi v1.2d, #0x0");
    0 = *(uint64_t*)0xf2110;
    0 = *(uint64_t*)0xf2060;
    w9 = 0x401;
    *(void*)(x20 + 8) = 0;
    0 = *(uint64_t*)0xf2160;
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
        sub_5cb240("Cannot open perf fd! CPU: %d\n", w19);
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
            sub_5cb240("Cannot open instructions perf fd! CPU: %d\n", w19);
            w21 = wzr;
        }
        x0 = sub_5cb250(xzr, *(void*)(x22 + 0xcb8), 3, 1, w20, xzr);
        xzr = x0 + 1;
        if (xzr == 0) {
            sub_5cb240("Cannot mmap perf ring! CPU: %d\n", w19);
            if (w21 != 0) {
                sub_5cb270(w21);
            }
            sub_5cb270(w20);
        } else {
            __asm("sbfiz x10, x19, #0x3, #0x20");
            x8 += 0xcc8;
            x11 = *(void*)(x22 + 0xcb8);
            x12 += 0xd48;
            x9 = *(uint64_t*)0x6e4cc0;
            *(void*)(x8 + x10) = x0;
            x8 += 0xdc8;
            __asm("sbfiz x19, x19, #0x2, #0x20");
            *(void*)(x8 + x10) = xzr;
            x8 = x11 - x9;
            x8 = x0 + x8;
            x9 += 0xe48;
            *(void*)(x12 + x10) = x8;
            x8 += 0xf48;
            *(void*)(x9 + x10) = xzr;
            x9 += 0xec8;
            *(void*)(x8 + x10) = xzr;
            x8 += 0xfc8;
            *(void*)(x9 + x10) = xzr;
            x9 += 0x148;
            *(void*)(x8 + x10) = xzr;
            x8 += 0x48;
            *(void*)(x9 + x10) = xzr;
            *(void*)(x8 + x10) = xzr;
            x8 += 0xc8;
            *(void*)(x8 + x10) = xzr;
            x8 += 0x1c8;
            *(void*)(x8 + x19) = w21;
            sub_5cb260(w20, 0x2400, 1);
            x8 += 0x208;
            *(void*)(x8 + x19) = w20;
        }
    }
    x20 = stack_140[0]; x19 = stack_140[1];
    x22 = stack_130[0]; x21 = stack_130[1];
    x28 = stack_128;
    0 = stack_110;
    return x0;
}

