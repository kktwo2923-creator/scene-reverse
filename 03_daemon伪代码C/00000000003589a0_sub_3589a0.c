// sub_3589a0 at 0x3589a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3589a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    stack_b0 = x3;
    w6 = *(uint64_t*)0x6bd530;
    if (((w6 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x6 = x1 + 0x320;
            w7 = *(void*)(x6);
            __asm("ubfx x7, x7, #0x0, #0x8");
            if (w7 == 0) {
                x8 = 1;
                *(void*)(x6) = w8;
            }
            x8 += 0x538;
            x8 = *(uint64_t*)0x6bd538;
            if (x8 == 0) {
                if (w7 == 0) {
                    *(void*)(x6) = wzr;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_78 = x8;
                sub_36c7b0(x0, x1, x2, x3, x4, x5, x6, w7);
                x0 = stack_8;
                x3 = sp + 0x58;
                *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                *(void*)(x3 + 16) = xzr;
                __asm("asr x1, x0, #0x3f");
                x0 += ((uint64_t)x1 >> 58);
                x1 = stack_a8;
                if (x1 == 0) {
                    x9 = 2;
                    stack_58 = x9;
                } else {
                    x9 = *(void*)(x1);
                    __asm("sbfiz x9, x9, #0x1, #0x20");
                    x9 |= 1;
                    stack_58 = x9;
                }
                x1 = stack_98;
                if (x1 != 0) {
                    x9 = *(void*)(x1 + 0x98);
                    stack_60 = x9;
                }
                stack_70 = x0;
                x9 = stack_a0;
                x9 = *(void*)(x9 + 0x40);
                stack_68 = x9;
                while (true) {
label_358ad0:
                    w9 = *(uint64_t*)0x6e55b0;
                    if (((w9 >> 0) & 1) == 0) {
                        x9 = 1;
                        x10 += 0x370;
                        while (true) {
                            __asm("ldaxr w27, [x10]");
                            if (w27 != wzr) {
                                break;
                            } else {
                                __asm("stlxr w27, w9, [x10]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x11, eq");
                    } else {
                        x9 = 1;
                        x10 += 0x370;
                        w27 = wzr;
                        __asm("casal w27, w9, [x10]");
                        __asm("cset x11, eq");
                    }
                }
label_358b24:
                x9 = stack_78;
                x9 &= 1;
                x11 += 0x378;
                x9 = x11 + (x9 << 3);
                x9 = *(void*)(x9);
                if (x9 != 0) {
                    __asm("asr x2, x0, #0x6");
                    x4 = 3;
                    x8 = stack_c0;
                    sub_346120(x9, xzr, x2, x3, x4, x4, stack_b0, stack_b8);
                    x10 += 0x370;
                }
                *(void*)(x10) = wzr;
                w0 = stack_54;
                if (w0 == 0) {
                    x0 = stack_80;
                    *(void*)(x0) = wzr;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_358ac4:
    sub_36ccf0();
    x0 = stack_70;
    x3 = sp + 0x58;
    goto label_358ad0;
    if (((w11 >> 0) & 1) == 0) {
        goto label_358ac4;
    }
    goto label_358b24;
}

