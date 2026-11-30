// sub_30f480 at 0x30f480, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f480()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    w3 = *(void*)(x0 + 0x62);
    if (((w3 >> 0) & 1) != 0) {
label_30f4cc:
        w3 = *(void*)(x0 + 0x65);
        if (((w3 >> 0) & 1) != 0) {
label_30f4d4:
            sub_30f560();
            if (x1 != 0) {
                __asm("lsl x1, x1, #0x3");
                sub_36bf00();
            }
            x0 = stack_28;
        }
    } else {
        __asm("ubfx x4, x3, #0x1, #0x7");
        if (w4 != 1) {
            if (((w3 >> 0) & 1) != 0) {
                goto label_30f4cc;
            } else {
                x3 = *(void*)(x0 + 0x68);
                if (x3 <= 0x200 /* unsigned */) {
                    goto label_30f4d4;
                } else {
                    goto label_30f4cc;
                }
            }
        } else {
            sub_30f560();
            x2 = xzr;
            while (true) {
                if (x1 > x2) {
                    x3 = -1;
                    *(void*)(x0 + (x2 << 3)) = x3;
                    x2 += 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            x0 = stack_28;
        }
    }
    x3 = *(void*)(x0 + 0x68);
    x3 -= 16;
    if (x3 <= 0x1f0 /* unsigned */) {
        w3 = *(void*)(x0 + 0x64);
        x4 = *(void*)(x0 + 0x18);
        x5 = 0x1f80;
        __asm("cset x2, ne");
        sub_31dcb0(x4 + x5, *(void*)(x0 + 0x62));
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

