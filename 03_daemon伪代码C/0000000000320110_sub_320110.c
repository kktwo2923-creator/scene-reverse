// sub_320110 at 0x320110, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320110()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 = sub_320db0(x0, x1, x2);
    *(uint64_t*)0x6e79c0 = x0;
    x1 = stack_48;
    x2 = *(void*)(x1 + 0xe0);
    x3 = stack_50;
    x2 = x3 - x2;
    if (x2 <= 0) {
        x0 = stack_58;
        __asm("fmov d0, #0.25");
    } else {
        x0 = stack_58;
        x3 = x2 * x0;
        __asm("scvtf d0, x3");
        x3 = x1 + 0xc0;
        x3 = *(void*)(x3);
        __asm("scvtf d1, x3");
        __asm("fdiv d0, d1, d0");
        __asm("fmov d1, #0.25");
        __asm("fadd d0, d0, d1");
    }
    x3 = x1 + 0x68;
    x4 = *(void*)(x3);
    x5 = *(void*)(x1 + 0x58);
    if (x4 <= x5 /* unsigned */) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x2 <= 0) {
            __asm("fmov d1, xzr");
        } else {
            x0 = x2 * x0;
            __asm("scvtf d1, x0");
            x0 = x1 + 0xd8;
            x0 = *(void*)(x0);
            __asm("scvtf d2, x0");
            __asm("fdiv d1, d2, d1");
        }
        __asm("fadd d1, d0, d1");
        __asm("fmov d2, #1.0");
        __asm("fsub d0, d2, d0");
        x0 = x1 + 0xa0;
        x2 = x1 + 0xa8;
        x4 = x1 + 0xb0;
        x5 = *(void*)(x0);
        x6 = *(void*)(x2);
        x5 += x6;
        x6 = *(void*)(x4);
        x5 += x6;
        __asm("scvtf d2, x5");
        __asm("fmul d0, d0, d2");
        x5 = *(void*)(x3);
        x6 = *(void*)(x1 + 0x58);
        x5 -= x6;
        __asm("ucvtf d2, x5");
        __asm("fmul d1, d2, d1");
        __asm("fdiv d0, d1, d0");
        *(void*)(x1 + 0x20) = 0;
        x5 = xzr;
        while (true) {
            if (x5 >= 4) {
                break;
            } else {
                x6 = x1 + 0x28;
                0 = *(void*)(x6 + (x5 << 3));
                0 = *(void*)(x1 + 0x20);
                __asm("fcmp d2, d1");
                if (0 < 0) {
                    *(void*)(x1 + 0x20) = 0;
                }
                x5 += 1;
                continue;
            }
            break;
        }
        x5 = *(void*)(x1 + 0x30)[0]; x6 = *(void*)(x1 + 0x30)[1];
        x7 = *(void*)(x1 + 0x40);
        *(void*)(x1 + 0x28)[0] = x5; *(void*)(x1 + 0x28)[1] = x6;
        *(void*)(x1 + 0x38) = x7;
        *(void*)(x1 + 0x40) = 0;
        x5 = *(uint64_t*)0x6e70c0;
        if (w5 > 0) {
            sub_336a30(x0, x1, x2, x3, x4);
            x0 = stack_48;
            x1 = x0 + 0x80;
            x0 += 0x90;
            x2 = stack_28;
            x2 = *(void*)(x2);
            x2 = stack_20;
            x2 = *(void*)(x2);
            x2 = stack_18;
            x2 = *(void*)(x2);
            x1 = *(void*)(x1);
            x0 = *(void*)(x0);
            x0 = stack_30;
            x0 = *(void*)(x0);
            x0 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x0 + 0x117);
            x2 = x1 - 1;
            __asm("ubfx x1, x1, #0x0, #0x8");
            *(void*)(x0 + 0x117) = w2;
            if (w1 == 1) {
                x0 += 0x810;
                sub_30bda0();
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

