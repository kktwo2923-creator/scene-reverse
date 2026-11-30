// sub_300170 at 0x300170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_300170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    if (x1 == 0) {
        x0 += 0xba0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x1);
        if (x3 == 0) {
            x0 += 0xba0;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w3 = *(void*)(x1 + 0x22);
            if (w3 != 0) {
                sub_365030("nsistent read deadlinefindRunnable: netpoll with spinningpidleput: P has non-empty run queuefake timer executing with no...", 0x21);
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x3 = *(void*)(x1 + 0x18);
                if (x3 != 0) {
                    stack_38 = x0;
                    stack_40 = x1;
                    stack_48 = w2;
                    stack_24 = w2;
                    x26 = *(void*)(x0 + 0x48);
                    (*x2)(sp + 0x24, *(void*)(x1 + 8), *(void*)(x26));
                    x2 = stack_40;
                    x3 = *(void*)(x2 + 0x18);
                    if (x3 != 1) {
                        w1 = *(void*)(x2 + 0x21);
                        __asm("lsr x1, x0, x1");
                    } else {
                        x1 = xzr;
                    }
                    x2 = *(void*)(x2 + 16);
                    x1 = *(void*)(x2 + (x1 << 3));
                    x2 = *(void*)(x1 + 0x18);
                    x3 = x2 & ((uint64_t)x0 >> 7);
                    x4 = x0 & 0x7f;
                    x5 = stack_38;
                    w6 = stack_48;
                    x0 = xzr;
                    while (true) {
label_30027c:
                        x7 = *(void*)(x5 + 0x50);
                        x8 = *(void*)(x1 + 16);
                        x7 *= x3;
                        x8 = *(void*)(x7);
                        x9 = 0x101010101010101;
                        x10 = x9 * x4;
                        x11 = x8 ^ x10;
                        x11 -= x9;
                        __asm("eon x10, x8, x10");
                        x10 &= x11;
                        x10 &= -0x7f7f7f7f7f7f7f80;
                    }
                    x1 = *(void*)(x5 + 0x60);
                    x0 = x11 + x1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x1 = *(void*)(x1 + 16);
                    x3 = *(void*)(x1);
                    __asm("mvn x3, x3");
                    x4 = *(void*)(x0 + 0x58);
                    x1 += 8;
                    x3 &= -0x7f7f7f7f7f7f7f80;
                    while (true) {
                        if (x3 == 0) {
                            goto label_300378;
                        } else {
                            w5 = *(void*)(x1);
                            if (w2 != w5) {
label_300340:
                                x1 += x4;
                                __asm("lsr x3, x3, #0x8");
                                continue;
                            } else {
                                if (((w3 >> 7) & 1) == 0) {
                                    goto label_300340;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    x2 = *(void*)(x0 + 0x60);
                    x0 = x1 + x2;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_30026c:
    x7 = x0 + x3;
    x7 += 1;
    x3 = x7 & x2;
    x0 += 1;
    goto label_30027c;
label_3002b4:
    x11 = x10 - 1;
    x10 = x11 & x10;
    while (true) {
        if (x10 == 0) {
            goto label_3002fc;
        } else {
            x11 = *(void*)(x5 + 0x58);
            __asm("rbit x12, x10");
            __asm("clz x12, x12");
            __asm("lsr x12, x12, #0x3");
            x11 = x12 * x11;
            x11 += 8;
            w12 = *(void*)(x7 + x11);
            x11 += x7;
            if (w6 != w12) {
                goto label_3002b4;
            } else {
                break;
            }
        }
    }
    goto label_3002f8;
label_3002fc:
    __asm("mvn x7, x8, lsl #6");
    x7 &= x8;
    if ((x7 & -0x7f7f7f7f7f7f7f80) == 0) {
        goto label_30026c;
    } else {
        x0 += 0xba0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_300378:
    x0 += 0xba0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

