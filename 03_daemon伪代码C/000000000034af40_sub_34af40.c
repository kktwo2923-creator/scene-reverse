// sub_34af40 at 0x34af40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34af40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_c0 = x30;
    stack_8 = x29;
    stack_d8 = x2;
    x4 = *(uint64_t*)0x6e60ac;
    if (w4 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 += 0x5bf;
        w4 = *(uint64_t*)0x6e55bf;
        __asm("ubfx x4, x4, #0x0, #0x8");
        if (w4 != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = sp + 0x58;
            *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
            *(void*)(x4 + 16)[0] = xzr; *(void*)(x4 + 16)[1] = xzr;
            *(void*)(x4 + 0x20)[0] = xzr; *(void*)(x4 + 0x20)[1] = xzr;
            *(void*)(x4 + 0x30)[0] = xzr; *(void*)(x4 + 0x30)[1] = xzr;
            *(void*)(x4 + 0x40)[0] = xzr; *(void*)(x4 + 0x40)[1] = xzr;
            x4 = 0x3a6f4720;
            stack_58 = w4;
            x4 = 0x20;
            stack_5c = w4;
            x4 = 0x4a;
            __asm("csel x3, x3, x4, lt");
            x4 = sp + 0x5d;
            if (x2 != x4) {
                stack_c8 = x0;
                stack_d0 = x1;
                sub_36c0b0(x4, x2, x3);
                x0 = stack_c8;
                x1 = stack_d0;
            }
            stack_b0 = x0;
            x0 = sp + 0x58;
            stack_a8 = x0;
            x2 = stack_b0;
            x3 = 0xa7;
            stack_8 = x3;
            x3 = 0x53564d41;
            stack_10[0] = x3; stack_10[1] = xzr;
            stack_20[0] = x2; stack_20[1] = x1;
            stack_30[0] = x0; stack_30[1] = xzr;
            sub_2f9e40();
            x0 = stack_50;
            if (x0 == 0x16) {
                x0 = 1;
                x1 += 0x5bf;
                *(uint64_t*)0x6e65bf = w0;
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

