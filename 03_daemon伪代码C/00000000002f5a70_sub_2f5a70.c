// sub_2f5a70 at 0x2f5a70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f5a70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    if (x1 == 0) {
        sub_2f58b0(x0, x1, 10, xzr);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 >= 0x13) {
            sub_2f58b0(x0, x1, 10, xzr);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w3 = *(void*)(x0);
            if (w3 == 0x2d) {
label_2f5aac:
                x4 = x1 - 1;
                x5 = xzr - x4;
                __asm("asr x5, x5, #0x3f");
                x5 &= 1;
                x5 = x0 + x5;
                if (x1 != 1) {
label_2f5af0:
                    x0 = xzr;
                    x1 = xzr;
                    while (true) {
                        if (x0 >= x4) {
                            goto label_2f5b64;
                        } else {
                            w6 = *(void*)(x5 + x0);
                            x6 -= 0x30;
                            __asm("ubfx x7, x6, #0x0, #0x8");
                            if (w7 <= 9 /* unsigned */) {
                                x7 = x1 + x1;
                                x7 += (x7 << 2);
                                __asm("ubfx x6, x6, #0x0, #0x8");
                                x1 = x6 + x7;
                                x0 += 1;
                                continue;
                            } else {
                                break;
                            }
                        }
                    }
                    x0 = xzr;
                    x1 += 0x9c0;
                    x2 += 0xb98;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x0 = xzr;
                    x1 += 0x9c0;
                    x2 += 0xb98;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                if (w3 != 0x2b) {
                    x4 = x1;
                    x5 = x0;
                    goto label_2f5af0;
                } else {
                    goto label_2f5aac;
                }
            }
        }
    }
label_2f5b64:
    __asm("cneg x0, x1, eq");
    x1 = xzr;
    x2 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

