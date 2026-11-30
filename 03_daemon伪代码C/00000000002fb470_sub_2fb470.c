// sub_2fb470 at 0x2fb470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb568:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    sub_2fb650(x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    if (x0 == 1) {
        sub_2fb590(x1, x1, x2);
        if (x1 != 0) {
            x27 += 0xa80;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            __asm("fmov d0, xzr");
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (((x0 >> 63) & 1) != 0) {
                __asm("fmov d0, xzr");
                x0 = xzr;
                x1 = xzr;
                x2 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_18 = x0;
                sub_2fb590(stack_20);
                if (x1 == 0) {
                    x3 = stack_18;
                    __asm("scvtf d1, x3");
                    __asm("scvtf d2, x0");
                    __asm("fdiv d0, d1, d2");
                    x0 = 1;
                    x1 = xzr;
                    x2 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x27 += 0xa80;
                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                    __asm("fmov d0, xzr");
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    } else {
        if (x0 != 2) {
            sub_3650f0("", 0x19);
            goto label_2fb568;
        } else {
            sub_2fb650(x1);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

