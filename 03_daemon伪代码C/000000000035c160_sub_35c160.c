// sub_35c160 at 0x35c160, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c160(int64_t x0, int64_t x5)
{
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    __asm("ubfx x8, x5, #0x0, #0x8");
    if (w8 == 0) {
        sub_365130("eiver  using value obtained using unexported fieldreflect: slice length out of range in SetLen所有(%d个)文件都存在，无需传输\ncan't ad...", 0x2a);
    } else {
        stack_98 = x4;
        stack_a1 = w6;
        __asm("ubfx x8, x5, #0x0, #0x8");
        stack_58[0] = x4; stack_58[1] = x8;
        x6 = 2;
        sub_357b10(x0, x1, x2, x3, 13, sp + 0x58, x6, x6);
        w4 = stack_a1;
        if (((w4 >> 0) & 1) != 0) {
            x8 = stack_98;
            stack_50 = x8;
            x6 = 1;
            sub_357b10(x0, x1, x2, x3, 0x1f, sp + 0x50, x6, x6);
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

