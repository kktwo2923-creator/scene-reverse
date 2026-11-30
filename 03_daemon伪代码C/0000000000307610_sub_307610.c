// sub_307610 at 0x307610, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307610()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_3077a8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3076cc:
    *(void*)(x0 + 0x1f58) = xzr;
    x9 = *(void*)(x0 + 0x1f60);
    if (x9 != 0) {
        stack_80 = x9;
        x9 = &sub_341c40;
        x9 += 4;
        x10 = &sub_341c00;
        x10 += 4;
        stack_60[0] = x9; stack_60[1] = x10;
        x4 = 1;
        x7 = 2;
        x8 = x7;
        sub_346120(*(void*)(x0 + 16), xzr, xzr, sp + 0x80, x4, x4, sp + 0x60);
        x9 = stack_a8;
        *(void*)(x9 + 0x1f60) = xzr;
        x0 = x9;
    }
    x9 = *(void*)(x0 + 0x1f68);
    if (x9 != 0) {
        stack_78 = x9;
        x9 = &sub_341cc0;
        x9 += 4;
        x10 = &sub_341bc0;
        x10 += 4;
        stack_50[0] = x9; stack_50[1] = x10;
        x4 = 1;
        x7 = 2;
        x8 = x7;
        sub_346120(*(void*)(x0 + 16), xzr, xzr, sp + 0x78, x4, x4, sp + 0x50);
        x9 = stack_a8;
        *(void*)(x9 + 0x1f68) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    x9 = 1;
    stack_88 = x9;
    x1 = xzr;
    while (true) {
        x27 = *(void*)(x0);
        x9 = *(void*)(x0 + 0x1f58);
        if (x1 >= x9) {
            break;
        } else {
            if (x1 >= 0x3e8 /* unsigned */) {
                goto label_30779c;
            } else {
                x9 = x0 + 0x18;
                x10 = *(void*)(x9 + (x1 << 3));
                x11 = x10 + x1;
                if (x11 > 0x3e8 /* unsigned */) {
                    goto label_307794;
                } else {
                    x12 = x1 + 1;
                    if (x12 <= x11 /* unsigned */) {
                        stack_70 = x1;
                        stack_90 = x9;
                        x11 = 0x3e7;
                        x8 = x11 - x1;
                        x10 = x1 - 0x3e7;
                        x10 = x12 & ((int64_t)x10 >> 63);
                        x4 = 1;
                        sub_346120(*(void*)(x0 + 16), xzr, xzr, sp + 0x88, x4, x4, x9 + (x10 << 3), x10 - 1);
                        x9 = stack_70;
                        x10 = stack_90;
                        x10 = *(void*)(x10 + (x9 << 3));
                        x1 = x10 + x9;
                        x0 = stack_a8;
                        continue;
                    } else {
                        goto label_3076c8;
                    }
                }
            }
        }
        break;
    }
    goto label_3076cc;
    sub_36bea0();
label_307794:
    sub_36bea0(0x3e8);
label_30779c:
    sub_36bea0(0x3e8);
    goto label_3077a8;
}

