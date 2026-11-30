// sub_30fb50 at 0x30fb50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30fb50(int64_t x0, int64_t x1, int64_t x2, int64_t x3, int64_t x4)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_50 = x1;
    stack_58 = x2;
    __asm("ubfx x5, x3, #0x3, #0x3");
    x6 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x6 + 0xd0);
    stack_30 = x6;
    x27 = *(void*)(x6);
    x7 = 1;
    __asm("lsl x5, x7, x5");
    x3 = x4 + ((uint64_t)x3 >> 6);
    x4 = xzr;
    while (true) {
        if (x2 <= x4 /* unsigned */) {
            break;
        } else {
            __asm("ubfx x7, x5, #0x0, #0x8");
            if (w7 != 0) {
label_30fbc4:
                w7 = *(void*)(x3);
                x7 &= x5;
                __asm("ubfx x7, x7, #0x0, #0x8");
                if (w7 != 0) {
                    stack_10 = x4;
                    stack_28 = x3;
                    stack_f = w5;
                    x7 = x4 + x0;
                    stack_20 = x7;
                    if (x1 != 0) {
                        x8 = x4 + x1;
                        x27 = x6 + 0x550;
                        x27 += 0x2000;
                        x9 = *(void*)(x27)[0]; x10 = *(void*)(x27)[1];
                        x9 += 16;
                        if (x10 < x9 /* unsigned */) {
                            stack_18 = x8;
                            sub_330a60();
                            x0 = stack_48;
                            x1 = stack_50;
                            x2 = stack_58;
                            x3 = stack_28;
                            x4 = stack_10;
                            w5 = stack_f;
                            x6 = stack_30;
                            x7 = stack_20;
                            x8 = stack_18;
                        }
                        x9 = *(void*)(x6 + 0x2550);
                        x10 = x9;
                        x10 += 16;
                        *(void*)(x6 + 0x2550) = x10;
                        x7 = *(void*)(x7);
                        *(void*)(x9) = x7;
                        x7 = *(void*)(x8);
                        *(void*)(x9 + 8) = x7;
                    } else {
                        x27 = x6 + 0x550;
                        x27 += 0x2000;
                        x8 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
                        x8 += 8;
                        if (x9 < x8 /* unsigned */) {
                            sub_330a60();
                            x0 = stack_48;
                            x1 = stack_50;
                            x2 = stack_58;
                            x3 = stack_28;
                            x4 = stack_10;
                            w5 = stack_f;
                            x6 = stack_30;
                            x7 = stack_20;
                        }
                        x8 = *(void*)(x6 + 0x2550);
                        x9 = x8;
                        x9 += 8;
                        *(void*)(x6 + 0x2550) = x9;
                        x7 = *(void*)(x7);
                        *(void*)(x8) = x7;
                    }
                }
                x5 += x5;
            } else {
                w7 = *(void*)(x3 + 1);
                x3 += 1;
                if (w7 != 0) {
                    x5 = 1;
                    goto label_30fbc4;
                } else {
                    x4 += 0x38;
                }
            }
            x4 += 8;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

