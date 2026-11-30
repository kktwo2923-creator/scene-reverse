// sub_32eb60 at 0x32eb60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32eb60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    __asm("csel x1, x1, xzr, ge");
    w2 = *(void*)(x0 + 0x31);
    if (((w2 >> 0) & 1) != 0) {
        x2 = *(void*)(x0 + 0x28);
        x1 += x2;
        *(void*)(x0 + 0x28) = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_10 = x1;
        x2 = *(void*)(x0 + 0x20);
        if (x2 <= 0) {
label_32eca0:
            sub_32ecf0(x0);
            x1 = stack_10;
            x2 = stack_28;
            *(void*)(x2 + 0x20) = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x1 == 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x3 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x3 + 0x668);
                x5 = 0x5f89e29b87429bd1;
                x4 -= x5;
                x6 = -0x18fc812e5f4bd725;
                x7 = x4 ^ x6;
                __asm("umulh x8, x4, x7");
                x7 = x4 * x7;
                x7 ^= x8;
                *(void*)(x3 + 0x668) = x4;
                x3 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x3 + 0x668);
                x4 -= x5;
                x8 = x4 ^ x6;
                __asm("umulh x9, x4, x8");
                x8 = x4 * x8;
                x8 ^= x9;
                x7 = x8 ^ (x7 << 31);
                __asm("udiv x8, x7, x2");
                x7 = x8 * x2;
                *(void*)(x3 + 0x668) = x4;
                x3 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x3 + 0x668);
                x4 -= x5;
                x8 = x4 ^ x6;
                __asm("umulh x9, x4, x8");
                x8 = x4 * x8;
                x8 ^= x9;
                *(void*)(x3 + 0x668) = x4;
                x3 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x3 + 0x668);
                x4 -= x5;
                x5 = x4 ^ x6;
                __asm("umulh x6, x4, x5");
                x5 = x4 * x5;
                x5 ^= x6;
                x5 ^= (x8 << 31);
                __asm("udiv x6, x5, x1");
                x5 = x6 * x1;
                *(void*)(x3 + 0x668) = x4;
                if (x5 < x7 /* unsigned */) {
                    x2 = *(void*)(x0 + 0x28);
                    x1 += x2;
                    *(void*)(x0 + 0x28) = x1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x3 = *(void*)(x0 + 0x28);
                    x2 += x3;
                    *(void*)(x0 + 0x28) = x2;
                    goto label_32eca0;
                }
            }
        }
    }
}

