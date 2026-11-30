// sub_3094f0 at 0x3094f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3094f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8 = 0;
            sub_369b70(x0, x1, x2, x30);
            0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    __asm("fmov d2, #1.0");
    __asm("fcmp d0, d2");
    if (0 >= 0) {
        __asm("fmov x0, d0");
        __asm("ubfx x1, x0, #0x34, #0xb");
        x2 = x1 - 0x3ff;
        if (x2 < 0x34 /* unsigned */) {
            x2 = 0x433;
            x1 = x2 - x1;
            x2 = 1;
            __asm("lsl x2, x2, x1");
            __asm("csel x1, x2, xzr, lo");
            x1 = xzr - x1;
            x0 &= x1;
        }
        __asm("fmov d2, x0");
        __asm("fsub d1, d0, d2");
        __asm("fmov d0, d2");
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("fcmp d0, #0.0");
        if (0 < 0) {
            __asm("fneg d0, d0");
            sub_3094f0();
            __asm("fneg d0, d0");
            __asm("fneg d1, d1");
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (/* Ne */ flags) {
                __asm("fmov d1, d0");
                __asm("fmov d0, xzr");
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                __asm("fmov d1, d0");
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

