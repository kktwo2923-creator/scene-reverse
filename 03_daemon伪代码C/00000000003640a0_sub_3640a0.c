// sub_3640a0 at 0x3640a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3640a0()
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
    stack_30 = x30;
    stack_8 = x29;
    x4 += 0x7d0;
    x4 = *(uint64_t*)0x6e67d0;
    if (x4 > 0) {
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x668);
        x7 = 0x5f89e29b87429bd1;
        x6 -= x7;
        x8 = -0x18fc812e5f4bd725;
        x9 = x6 ^ x8;
        __asm("umulh x10, x6, x9");
        x9 = x6 * x9;
        x9 ^= x10;
        *(void*)(x5 + 0x668) = x6;
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x668);
        x6 -= x7;
        x7 = x6 ^ x8;
        __asm("umulh x8, x6, x7");
        x7 = x6 * x7;
        x7 ^= x8;
        x7 ^= (x9 << 31);
        *(void*)(x5 + 0x668) = x6;
        __asm("udiv x27, x7, x4");
        x5 = x27 * x4;
        if (x5 == 0) {
            __asm("csel x0, x0, xzr, ge");
            sub_32e6c0(x0, x4, x1 + 1, 3);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

