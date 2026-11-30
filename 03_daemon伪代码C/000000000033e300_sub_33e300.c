// sub_33e300 at 0x33e300, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e300()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33e438:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
    x0 += 0x5a0;
    sub_30b8d0();
    x0 = sub_345400(xzr);
    if (x0 == 0) {
        x0 += 0x5a0;
        sub_30bda0();
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_10 = x0;
        x0 += 0x5a0;
        sub_30bda0();
        x0 = stack_10;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_40 = x3;
    x2 = xzr;
    while (true) {
        if (x1 <= x2) {
            goto label_33e3b4;
        } else {
            x5 = x2 & 0x1f;
            __asm("ubfx x6, x2, #0x5, #0x1b");
            x7 = *(void*)(x0 + (x2 << 3));
            x8 = 1;
            __asm("lsl x5, x8, x5");
            if (x4 <= x6 /* unsigned */) {
                goto label_33e430;
            } else {
                x6 = x3 + (x6 << 2);
                w6 = *(void*)(x6);
                if ((w6 & w5) == 0) {
                    while (true) {
                        x27 = *(void*)(x7);
                        x5 = x7 + 0x190;
                        w5 = *(void*)(x5);
                        x6 = x7 + 0x194;
                        w9 = *(void*)(x6);
                        x10 = x7 + 0x998;
                        x10 = *(void*)(x10);
                        w6 = *(void*)(x6);
                        if (w6 == w9) break;
                    }
                    if (w9 != w5) {
                        x5 = xzr;
                    } else {
                        __asm("cset x5, eq");
                    }
                    x5 ^= 1;
                } else {
                    x5 = xzr;
                }
                if (((w5 >> 0) & 1) == 0) {
                    x2 += 1;
                    continue;
                } else {
                    break;
                }
            }
        }
    }
    goto label_33e3b0;
label_33e3b4:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33e430:
    sub_36bea0();
    goto label_33e438;
}

