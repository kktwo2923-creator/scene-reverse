// sub_309450 at 0x309450, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_309450()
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
    __asm("fcmp d0, #0.0");
    if (0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("fcmp d0, d0");
        if (0 != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("fsub d1, d0, d0");
            __asm("fcmp d1, d1");
            if (0 != 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                __asm("fcmp d0, #0.0");
                if (0 >= 0) {
                    sub_3094f0();
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    __asm("fneg d0, d0");
                    sub_3094f0();
                    __asm("fcmp d1, #0.0");
                    if (0 != 0) {
                        __asm("fmov d1, #1.0");
                        __asm("fadd d0, d0, d1");
                    }
                    __asm("fneg d0, d0");
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

