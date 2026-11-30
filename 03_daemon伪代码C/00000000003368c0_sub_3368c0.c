// sub_3368c0 at 0x3368c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3368c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_336a14:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_33690c:
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x117);
    x3 = x2 - 1;
    __asm("ubfx x2, x2, #0x0, #0x8");
    *(void*)(x1 + 0x117) = w3;
    if (w2 == 1) {
        x0 += 0x810;
        sub_30bda0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    sub_336a30(x0, x1, x2);
    x0 += 0x61c;
    w0 = *(uint64_t*)0x6e561c;
    if (w0 == 0) {
        x3 = stack_50;
        x4 = stack_58;
        x5 = stack_48;
        x0 = xzr;
        while (true) {
            if (x3 <= x0) {
                break;
            } else {
                x6 = *(uint64_t*)0x6e5808;
                if (x6 > 0x200 /* unsigned */) {
                    goto label_336a08;
                } else {
                    x7 = x6 - 0x200;
                    x7 = x6 & ((int64_t)x7 >> 63);
                    x8 = 0x200;
                    x6 = x8 - x6;
                    x9 += 0xb40;
                    x7 += x9;
                    if (x3 < x0 /* unsigned */) {
                        goto label_336a04;
                    } else {
                        x10 = x3 - x0;
                        x11 = x0 - x4;
                        x11 = x0 & ((int64_t)x11 >> 63);
                        x1 = x5 + x11;
                        __asm("csel x2, x10, x6, lt");
                        if (x1 != x7) {
                            stack_30 = x0;
                            sub_36c0b0(x7, x1, x2);
                            x0 = stack_30;
                            x2 = stack_28;
                            x3 = stack_50;
                            x4 = stack_58;
                            x5 = stack_48;
                            x8 = 0x200;
                            x9 += 0xb40;
                        }
                        x6 = *(uint64_t*)0x6e5808;
                        x6 = x2 + x6;
                        __asm("asr x7, x6, #0x3f");
                        x7 = x6 + ((uint64_t)x7 >> 55);
                        x7 &= -0x200;
                        x6 -= x7;
                        *(uint64_t*)0x6e5808 = x6;
                        x0 = x2 + x0;
                        continue;
                    }
                    break;
                }
                break;
            }
            break;
        }
    }
    goto label_33690c;
label_336a04:
    sub_36bea0();
label_336a08:
    sub_36bea0(0x200);
    goto label_336a14;
}

