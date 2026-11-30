// sub_317790 at 0x317790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317790()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = x0 + 0x90;
    w1 = *(void*)(x1);
    if (w1 != 4) {
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w1 = *(void*)(x0 + 0xb0);
        x2 = x1 - 15;
        __asm("ubfx x2, x2, #0x0, #0x8");
        if (w2 <= 2 /* unsigned */) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = x1 - 0x12;
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 > 2 /* unsigned */) {
                x1 -= 0x15;
                __asm("ubfx x1, x1, #0x0, #0x8");
                if (w1 > 4 /* unsigned */) {
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x1 = *(void*)(x0 + 0x140);
                    if (x1 == 0) {
                        x0 = 1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        sub_30f9d0(*(void*)(x1 + 0x20));
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            } else {
                x1 = *(void*)(x0 + 0x140);
                while (true) {
                    if (x1 == 0) {
                        goto label_317874;
                    } else {
                        stack_10 = x1;
                        x0 = sub_30f9d0(*(void*)(x1 + 0x60));
                        if (((w0 >> 0) & 1) == 0) {
                            x2 = stack_10;
                            x1 = *(void*)(x2 + 0x48);
                            continue;
                        } else {
                            break;
                        }
                    }
                }
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_317874:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

