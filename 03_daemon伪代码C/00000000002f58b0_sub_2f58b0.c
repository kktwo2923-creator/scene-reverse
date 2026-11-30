// sub_2f58b0 at 0x2f58b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f58b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    if (x1 == 0) {
        x0 = xzr;
        x1 += 0x9c0;
        x2 += 0xb98;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(void*)(x0);
        if (w4 != 0x2b) {
            if (w4 != 0x2d) {
                x4 = xzr;
            } else {
                x1 -= 1;
                x4 = xzr - x1;
                __asm("asr x4, x4, #0x3f");
                x4 &= 1;
                x0 += x4;
                x4 = 1;
            }
        } else {
            x1 -= 1;
            x4 = xzr - x1;
            __asm("asr x4, x4, #0x3f");
            x4 &= 1;
            x0 += x4;
            x4 = xzr;
        }
        sub_2f5580(x0, x1, x2, x3, w4);
        if (x1 == 0) {
            x3 += 0x9c0;
label_2f599c:
            x4 = stack_70;
            x5 = 0x40;
            __asm("csel x4, x5, x4, eq");
            x4 -= 1;
            x5 = 1;
            __asm("lsl x5, x5, x4");
            __asm("csel x4, x5, xzr, lo");
            w1 = stack_2f;
            if (((w1 >> 0) & 1) != 0) {
label_2f59d4:
                if (x0 <= x4 /* unsigned */) {
label_2f59f8:
                    __asm("cneg x0, x0, ne");
                    x1 = xzr;
                    x2 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x0 = xzr - x4;
                    x1 = x3;
                    x2 += 0xb90;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                if (x0 >= x4 /* unsigned */) {
                    x0 = x4 - 1;
                    x1 = x3;
                    x2 += 0xb90;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    if (((w1 >> 0) & 1) == 0) {
                        goto label_2f59f8;
                    } else {
                        goto label_2f59d4;
                    }
                }
            }
        } else {
            x3 += 0x9c0;
            if (x1 == x3) {
                stack_38 = x1;
                stack_30 = x0;
                x1 += 0xb90;
                x0 = sub_303b70(x3, x1, x2);
                x3 = x0 ^ 1;
                x0 = stack_30;
                x1 = stack_38;
                x2 = stack_40;
                x4 = x3;
                x3 += 0x9c0;
            } else {
                x4 = 1;
            }
            if (((w4 >> 0) & 1) == 0) {
                goto label_2f599c;
            } else {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

