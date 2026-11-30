// sub_2f2130 at 0x2f2130, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f2130()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f21e8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_2f215c:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        goto label_2f215c;
    } else {
        x1 = xzr;
        x2 = xzr;
        while (true) {
            __asm("lsl x3, x1, #0x3");
            x4 = x1 + 1;
            w4 = *(void*)(x0 + x4);
            x3 -= x1;
            if (((x3 >> 63) & 1) != 0) {
                goto label_2f21e0;
            } else {
                x5 = x4 & 0x7f;
                __asm("lsl x5, x5, x3");
                __asm("csel x3, x5, xzr, lo");
                x2 = x3 + x2;
                if (((w4 >> 7) & 1) != 0) {
                    x1 += 1;
                    continue;
                } else {
                    break;
                }
            }
        }
        x3 = x1 + 2;
        x0 += x3;
        if (((x2 >> 63) & 1) != 0) {
label_2f21dc:
            sub_35e910();
label_2f21e0:
            sub_3331a0();
            goto label_2f21e8;
        } else {
            x3 = x0;
            x3 = xzr - x3;
            if (x3 < x2 /* unsigned */) {
                sub_35e910();
                goto label_2f21dc;
            } else {
                sub_5a5440(x0, x2);
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

