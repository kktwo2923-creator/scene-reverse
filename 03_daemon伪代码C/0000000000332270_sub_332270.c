// sub_332270 at 0x332270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x27 = 0x1fb0;
        x17 = sp - x27;
        if (x17 < 0 /* unsigned */) {
label_33235c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3322e4:
    x0 = xzr;
    x2 = xzr;
    while (true) {
        if (x0 >= x1) {
            break;
        } else {
            x3 = sp + 0x28;
            w4 = *(void*)(x3 + x0);
            while (true) {
                __asm("ubfx x5, x4, #0x0, #0x8");
                if (w5 != 0) {
                    x5 = x4 & 1;
                    x2 += x5;
                    __asm("ubfx x4, x4, #0x1, #0x7");
                    continue;
                } else {
                    break;
                }
                break;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x1 = 1;
    __asm("csel x0, x1, x2, eq");
    x27 = 0x2030;
    return x0;
    if (x17 <= x16 /* unsigned */) {
        goto label_33235c;
    }
    x27 = 0x2030;
    x20 = sp - x27;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x0 = sp + 0x28;
    x1 = 0x80;
    while (true) {
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        x1 -= 1;
        if (x1 == 0) break;
    }
    stack_8 = xzr;
    x0 = 0x2000;
    x1 = sp + 0x28;
    stack_10[0] = x0; stack_10[1] = x1;
    sub_36cd00();
    x0 = stack_20;
    if (((w0 >> 31) & 1) != 0) {
        x0 = 1;
        x27 = 0x2030;
        return x0;
    } else {
        x1 = x0;
        if (x1 > 0x2000 /* unsigned */) {
            sub_36bea0(0x2000);
            goto label_33235c;
        } else {
            goto label_3322e4;
        }
    }
}

