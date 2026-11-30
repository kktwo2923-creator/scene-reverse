// sub_3555b0 at 0x3555b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3555b0()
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
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 16);
    if (x2 <= 1) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_38 = x0;
        x2 -= 2;
        __asm("lsr x2, x2, #0x2");
        while (true) {
            if (((x2 >> 63) & 1) == 0) {
                stack_20 = x2;
                sub_3553b0(x0, x2);
                x2 = stack_20;
                x2 -= 1;
                x0 = stack_38;
                continue;
            } else {
                break;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

