// sub_3411e0 at 0x3411e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3411e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x1a0;
        if (x17 <= x16 /* unsigned */) {
label_3413e4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = xzr;
    return x0;
    x20 = sp - 0x220;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x3 = *(uint64_t*)0x6e70e4;
    if (w3 <= 0) {
        x0 = xzr;
        return x0;
    } else {
        x4 = *(void*)(x0 + 0x98);
        if (x4 != 0) {
            stack_228 = x0;
            x4 = *(void*)(x0 + 0x128);
            if (x4 == 0) {
                x5 = xzr;
                x4 = xzr;
            } else {
                x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
            }
            stack_1c8 = x5;
            stack_1d8 = x4;
            x4 = x5 + 1;
            __asm("csinc x3, x3, x5, lt");
            __asm("sxtw x2, w3");
            stack_1d0 = x2;
            x0 += 0xec0;
            sub_366de0(x0, x2);
            x3 = stack_1d0;
            if (x3 < 1 /* unsigned */) {
                sub_36bea0();
                goto label_3413e4;
            } else {
                stack_1e8 = x0;
                x2 = x3 - 1;
                x5 = xzr - x2;
                __asm("asr x5, x5, #0x3f");
                x6 = 0x28;
                x5 &= x6;
                x0 += 0xec0;
                sub_3637f0(x0, x0 + x5, x2, stack_1d8, stack_1c8);
                x2 = sp + 0x30;
                x5 = 6;
                while (true) {
                    *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                    *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                    *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                    *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                    x5 -= 1;
                    if (x5 == 0) break;
                }
                *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                x3 = 0x32;
                x0 = sub_357610(stack_228, xzr, sp + 0x30, x3, x3);
                stack_1c0 = x0;
                x1 = x0;
                x0 += 0x320;
                x0 = sub_366de0(x0, x1, x1);
                x5 = stack_1c0;
                x6 = 0x32;
                __asm("csel x6, x6, x5, gt");
                x1 = sp + 0x30;
                if (x0 != x1) {
                    __asm("lsl x2, x6, #0x3");
                    sub_36c0b0(x0);
                    x0 = stack_1e0;
                    x5 = stack_1c0;
                }
                x2 = sp + 0x1f0;
                *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
                *(void*)(x2 + 0x20) = xzr;
                stack_1f0 = x0;
                stack_1f8[0] = x5; stack_1f8[1] = x5;
                x3 = stack_228;
                x4 = *(void*)(x3 + 0x98);
                stack_208 = x4;
                x3 = *(void*)(x3 + 0x120);
                stack_210 = x3;
                w3 = *(uint64_t*)0x6e6aa0;
                if (w3 != 0) {
                    x0 += 0xec0;
                    sub_30e8e0(x0, stack_1e8);
                }
                x1 = stack_1f0[0]; x2 = stack_1f0[1];
                x27 = sp + 0x200;
                x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                x5 = stack_210;
                x6 = stack_1e8;
                *(void*)(x6)[0] = x1; *(void*)(x6)[1] = x2;
                *(void*)(x6 + 16)[0] = x3; *(void*)(x6 + 16)[1] = x4;
                x0 = "uct { key uint16; elem kUdQrHeiH6.O6gzCuIkn8y2 }";
                x0 = sub_30e0a0(x0, x1, x2, x3, x4, x5);
                x1 = stack_1d0;
                *(void*)(x0 + 8)[0] = x1; *(void*)(x0 + 8)[1] = x1;
                w1 = *(uint64_t*)0x6e6aa0;
                if (w1 != 0) {
                    sub_36bbc0();
                    x1 = stack_1e8;
                    *(void*)(x25) = x1;
                } else {
                    x1 = stack_1e8;
                }
                *(void*)(x0) = x1;
                return x0;
            }
        } else {
            x0 = xzr;
            return x0;
        }
    }
}

