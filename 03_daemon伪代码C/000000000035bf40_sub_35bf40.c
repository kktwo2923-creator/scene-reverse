// sub_35bf40 at 0x35bf40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35bf40(int64_t x0, int64_t x6)
{
    stack_90 = x30;
    stack_8 = x29;
    stack_98 = x0;
    __asm("ubfx x9, x6, #0x0, #0x8");
    if (w9 == 0) {
        sub_365130("", 0x2f);
        __halt(); /* stops here */
    } else {
        stack_b8 = x4;
        stack_c9 = w7;
        if (x8 != 0) {
            stack_50[0] = x4; stack_50[1] = x5;
            __asm("ubfx x9, x6, #0x0, #0x8");
            stack_60[0] = x9; stack_60[1] = x8;
            x6 = 4;
            sub_357b10(x0, x1, x2, x3, 0x30, sp + 0x50, x6, x6);
        } else {
            stack_70 = x4;
            __asm("ubfx x8, x6, #0x0, #0x8");
            stack_78[0] = x5; stack_78[1] = x8;
            x6 = 3;
            sub_357b10(x0, x1, x2, x3, 0x19, sp + 0x70, x6, x6);
        }
        w4 = stack_c9;
        if (((w4 >> 0) & 1) != 0) {
            x8 = stack_b8;
            stack_48 = x8;
            x6 = 1;
            sub_357b10(x0, x1, x2, x3, 0x22, sp + 0x48, x6, x6);
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

