// sub_30eaf0 at 0x30eaf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30eaf0(int64_t x0)
{
    stack_30 = x30;
    stack_8 = x29;
    w4 = *(void*)(x0 + 0x62);
    if (((w4 >> 0) & 1) != 0) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x0 + 0x68);
        if (x5 <= 0x200 /* unsigned */) {
            x0 = sub_30f5d0(x0, x1);
            x1 = stack_40;
            x2 = x0;
            x3 = xzr;
            x0 = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("ubfx x4, x4, #0x1, #0x7");
            if (w4 == 0) {
                x4 = x0 + 0x98;
                x4 = *(void*)(x4);
                if (x4 == 0) {
                    x0 = xzr;
                    x1 = xzr;
                    x2 = xzr;
                    x3 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
label_30eb38:
                    w5 = *(void*)(x4 + 0x14);
                    if (((w5 >> 4) & 1) != 0) {
                        stack_20 = x4;
                        x0 = sub_35d100(x4, x1);
                        x1 = stack_18;
                        x4 = stack_20;
                        x5 = x0;
                    } else {
                        x5 = *(void*)(x4 + 0x20);
                    }
                    x2 = *(void*)(x5);
                    x0 = x1;
                    x3 = x4;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                x4 = x1;
                x5 = *(void*)(x1);
                x1 = x4 + 8;
                x4 = x5;
                goto label_30eb38;
            }
        }
    }
}

