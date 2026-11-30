// sub_32f190 at 0x32f190, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f190()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_50 = x1;
    x27 = *(void*)(x0);
    x5 = x0 + 0x90;
    w5 = *(void*)(x5);
    if (w5 == 6) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w5 == 11) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            stack_48 = x0;
            stack_68 = x4;
            stack_60 = x3;
            stack_58 = x2;
            stack_50 = x1;
            while (true) {
                x5 = x0 + 0x17c;
                w6 = *(void*)(x5);
                if (w6 == 2) {
                    break;
                } else {
                    if (w6 == 1) {
                        x26 = x4;
                        (*x0)(*(void*)(x4));
                        x0 = stack_48;
                        x1 = stack_50;
                        x2 = stack_58;
                        x3 = stack_60;
                        x4 = stack_68;
                        x5 = -0x522;
                        x7 = 1;
                        continue;
                    } else {
                        x6 = *(void*)(x28 + 0x30);
                        x7 = *(void*)(x6 + 0x108);
                        x7 += 1;
                        *(void*)(x6 + 0x108) = w7;
                        x6 = *(void*)(x28 + 0x30);
                        w7 = *(uint64_t*)0x6e65b0;
                        if (((w7 >> 0) & 1) == 0) {
                            x7 = 1;
                            while (true) {
                                __asm("ldaxr w27, [x5]");
                                if (w27 != wzr) {
                                    break;
                                } else {
                                    __asm("stlxr w27, w7, [x5]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x8, eq");
                        } else {
                            x7 = 1;
                            w27 = wzr;
                            __asm("casal w27, w7, [x5]");
                            __asm("cset x8, eq");
                        }
                        if (((w8 >> 0) & 1) != 0) {
                            sub_32f340(x0, x1, x2, x3, x4, x5, x6);
                            x4 = 2;
                            x5 = stack_30;
                            *(void*)(x5) = w4;
                            x0 = stack_48;
                            x1 = stack_50;
                            x2 = stack_58;
                            x3 = stack_60;
                            x4 = stack_68;
                            x6 = stack_28;
                            x7 = 1;
                        }
                        x5 = *(void*)(x6 + 0x108);
                        x8 = x5 - 1;
                        *(void*)(x6 + 0x108) = w8;
                        if (w5 != 1) {
label_32f2d4:
                            x5 = -0x522;
                            continue;
                        } else {
                            w5 = *(void*)(x28 + 0xb1);
                            if (((w5 >> 0) & 1) == 0) {
                                goto label_32f2d4;
                            } else {
                                x5 = -0x522;
                                *(void*)(x28 + 16) = x5;
                                continue;
                            }
                        }
                    }
                }
                break;
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

