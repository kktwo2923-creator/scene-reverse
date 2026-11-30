// sub_355dc0 at 0x355dc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355dc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_b0 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    x3 = x0 + 0x1a8;
    x4 = x0 + 0x198;
    x5 = -0x5555555555555555;
    __asm("umulh x6, x1, x5");
    x7 = x6 & -2;
    x6 = x7 + ((uint64_t)x6 >> 1);
    x6 = x1 - x6;
    x6 = x4 + (x6 << 2);
    xzr = x1 + 1;
    x7 = 4;
    __asm("csinc x7, x7, x1, eq");
    x8 = x7 & 1;
    *(void*)(x3 + (x8 << 3)) = xzr;
    __asm("umulh x3, x7, x5");
    x5 = x3 & -2;
    x3 = x5 + ((uint64_t)x3 >> 1);
    x3 = x7 - x3;
    x3 = x4 + (x3 << 2);
    *(void*)(x3) = wzr;
    w3 = *(void*)(x6);
    if (w3 != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_a0 = x2;
        x2 = sp + 0x50;
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
        *(void*)(x2 + 0x20) = xzr;
        stack_50 = x0;
        x3 = -1;
        stack_60 = x3;
        x3 = &sub_355f50;
        stack_80[0] = x3; stack_80[1] = x0;
        stack_90[0] = x2; stack_90[1] = x1;
        x0 = sp + 0x80;
        sub_3699f0(x0);
        x0 = stack_58;
        if (x0 != 0) {
            x5 = stack_a0;
            x0 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
            x1 = x6 + 1;
            x2 = *(void*)(x5 + 16);
            if (x2 < x1 /* unsigned */) {
                x4 += 0x4a0;
                sub_366eb0(x0, x1, x2, 1);
                x5 = stack_a0;
                *(void*)(x5 + 16) = x2;
                w6 = *(uint64_t*)0x6e5aa0;
                if (w6 != 0) {
                    x0 = sub_36bbd0(x0, x1, x2, *(void*)(x5));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
                }
                *(void*)(x5) = x0;
            }
            *(void*)(x5 + 8) = x1;
            __asm("lsl x3, x1, #0x3");
            x3 += (x3 << 2);
            x3 -= 0x28;
            x1 = x0 + x3;
            w3 = *(uint64_t*)0x6e5aa0;
            if (w3 != 0) {
                x0 += 0x4a0;
                sub_30e8e0(x0, x1, sp + 0x50);
                x1 = stack_78;
            }
            x0 = stack_50[0]; x2 = stack_50[1];
            x3 = stack_60[0]; x4 = stack_60[1];
            x5 = stack_70;
            *(void*)(x1)[0] = x0; *(void*)(x1)[1] = x2;
            *(void*)(x1 + 16)[0] = x3; *(void*)(x1 + 16)[1] = x4;
            *(void*)(x1 + 0x20) = x5;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

