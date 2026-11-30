// sub_310920 at 0x310920, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310920()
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
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    x1 = *(void*)(x0 + 16);
    stack_58 = x1;
    *(void*)(x0 + 16) = xzr;
    w2 = *(uint64_t*)0x6d8ea0;
    stack_24 = w2;
    x3 = xzr;
    x4 = xzr;
    while (true) {
        stack_40 = x4;
        if (x3 >= 0x88) {
            break;
        } else {
            x5 = x0 + 0x30;
            x6 = *(void*)(x5 + (x3 << 3));
            x7 += 0xae0;
            if (x6 != x7) {
                stack_30 = x6;
                w1 = *(void*)(x6 + 0x60);
                stack_50 = x1;
                w1 = *(void*)(x6 + 0x66);
                *(void*)(x6 + 0x66) = wzr;
                x0 += 0xdc0;
                x0 = sub_3307c0(x0, x1, x2, x3, x4, x5);
                x27 = *(void*)(x0);
                x1 = x0 + 0x40;
                x2 = stack_38;
                __asm("ubfx x3, x2, #0x1, #0x7");
                __asm("sxtb x3, w3");
                x4 = stack_50;
                x5 = stack_48;
                x4 -= x5;
                stack_28 = x4;
                x1 += (x3 << 3);
                w3 = *(uint64_t*)0x6e55b0;
                if (((w3 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x3, [x1]");
                        x3 += x4;
                        __asm("stlxr w27, x3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldaddal x4, x3, [x1]");
                    x3 += x4;
                }
                x0 += 0xdc0;
                sub_330890();
                x1 = stack_30;
                x2 = *(void*)(x1 + 0x68);
                x3 = stack_28;
                x2 = x3 * x2;
                w3 = *(uint64_t*)0x6e55b0;
                if (((w3 >> 0) & 1) == 0) {
                    x3 += 0xa88;
                    while (true) {
                        __asm("ldaxr x4, [x3]");
                        x4 += x2;
                        __asm("stlxr w27, x4, [x3]");
                        if (x27 == 0) break;
                    }
                } else {
                    x3 += 0xa88;
                    __asm("ldaddal x2, x4, [x3]");
                    x4 += x2;
                }
                w2 = *(void*)(x1 + 0x58);
                w3 = stack_24;
                x4 = x3 + 1;
                if (w2 == w4) {
                    x4 = stack_40;
                } else {
                    w2 = *(void*)(x1 + 0x32);
                    w5 = *(void*)(x1 + 0x60);
                    x2 -= x5;
                    __asm("ubfx x2, x2, #0x0, #0x10");
                    x5 = *(void*)(x1 + 0x68);
                    x6 = stack_40;
                    x4 = x2 * x5;
                }
                x2 += 0x40;
                x3 = stack_38;
                sub_311100(x2 + (x3 << 8), x1, x2, x3, x4);
                x2 = stack_38;
                x3 += 0xae0;
                x4 = stack_60;
                *(void*)(x4 + (x2 << 3)) = x3;
                x0 = stack_78;
                x1 = stack_58;
                x3 = x2;
                x7 += 0xae0;
                x4 = stack_40;
                w2 = stack_24;
            }
            x3 += 1;
            continue;
        }
        break;
    }
    *(void*)(x0 + 0x18)[0] = xzr; *(void*)(x0 + 0x18)[1] = xzr;
    x0 += 0xdc0;
    x0 = sub_3307c0();
    x27 = *(void*)(x0);
    x1 = x0 + 0x28;
    x2 = stack_78;
    x3 = *(void*)(x2 + 0x28);
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x4, [x1]");
            x4 += x3;
            __asm("stlxr w27, x4, [x1]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x3, x4, [x1]");
        x4 += x3;
    }
    *(void*)(x2 + 0x28) = xzr;
    x0 += 0xdc0;
    sub_330890();
    x1 = stack_78;
    x1 += 0x470;
    x2 = 0x11;
    while (true) {
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
        x2 -= 1;
        if (x2 == 0) break;
    }
    x0 += 0x960;
    sub_320c20(x0, stack_40, stack_58);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

