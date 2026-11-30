// sub_34def0 at 0x34def0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34def0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x1 = xzr;
    while (true) {
        __asm("ubfx x2, x1, #0x0, #0x8");
        if (w2 >= 4 /* unsigned */) {
            break;
        } else {
            stack_1f = w1;
            __asm("ubfx x1, x1, #0x0, #0x8");
            stack_30 = x1;
            x2 += 0xd40;
            x0 = x2 + (x1 << 7);
            sub_30b8d0(x0);
            x1 = stack_58;
            x27 = *(void*)(x1);
            x2 = x1 + 0x8b0;
            stack_40 = x2;
            x3 = stack_30;
            x3 = x2 + (x3 << 4);
            stack_38 = x3;
            x4 = *(void*)(x3);
            while (true) {
                x0 = x4;
                if (x4 != 0) {
                    x2 = *(void*)(x4);
                    sub_34db90(x0, stack_1f, x2);
                    x1 = stack_58;
                    x2 = stack_40;
                    x3 = stack_38;
                    x4 = stack_20;
                    continue;
                } else {
                    break;
                }
                break;
            }
            w1 = stack_1f;
            __asm("ubfiz x1, x1, #0x4, #0x8");
            *(void*)(x2 + x1) = xzr;
            *(void*)(x3 + 8) = xzr;
            sub_30bda0(stack_28);
            w1 = stack_1f;
            x1 += 1;
            x0 = stack_58;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

