// sub_347060 at 0x347060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347060()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    sub_36c7b0(x0, x1, x2);
    x0 = stack_8;
    x1 = stack_30;
    x2 = stack_28;
    x3 = stack_38;
    while (true) {
        if (x1 == 0) {
            break;
        } else {
            x4 = -0x5f89e29b87429bd1;
            x0 ^= x4;
            x4 = -0x18fc812e5f4bd725;
            x0 *= x4;
            if (x1 >= 8) {
                x5 = x1;
                x1 = 8;
            } else {
                x5 = x1;
            }
            x6 = xzr;
            while (true) {
                if (x1 > x6) {
                    w7 = *(void*)(x2 + x6);
                    __asm("lsl x8, x6, #0x3");
                    __asm("lsr x8, x0, x8");
                    x7 ^= x8;
                    *(void*)(x2 + x6) = w7;
                    x6 += 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            x6 = x1 - x3;
            x6 = x1 & ((int64_t)x6 >> 63);
            x3 -= x1;
            x2 += x6;
            x1 = x5 - x1;
            __asm("ror x0, x0, #0x20");
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

