// sub_3003b0 at 0x3003b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3003b0()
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
label_30049c:
        x0 += 0xba0;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x1);
        if (x3 == 0) {
            goto label_30049c;
        } else {
            w3 = *(void*)(x1 + 0x22);
            if (w3 != 0) {
                sub_365030("nsistent read deadlinefindRunnable: netpoll with spinningpidleput: P has non-empty run queuefake timer executing with no...", 0x21);
                x0 = xzr;
                x1 = xzr;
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
                        w3 = *(void*)(x2 + 0x21);
                        __asm("lsr x3, x0, x3");
                    } else {
                        x3 = xzr;
                    }
                    x2 = *(void*)(x2 + 16);
                    x2 = *(void*)(x2 + (x3 << 3));
                    x3 = *(void*)(x2 + 0x18);
                    x4 = x3 & ((uint64_t)x0 >> 7);
                    x5 = x0 & 0x7f;
                    x6 = stack_38;
                    w7 = stack_48;
                    x0 = xzr;
                    while (true) {
label_3004c4:
                        x8 = *(void*)(x6 + 0x50);
                        x9 = *(void*)(x2 + 16);
                        x8 *= x4;
                        x9 = *(void*)(x8);
                        x10 = 0x101010101010101;
                        x11 = x10 * x5;
                        x12 = x9 ^ x11;
                        x12 -= x10;
                        __asm("eon x11, x9, x11");
                        x11 &= x12;
                        x11 &= -0x7f7f7f7f7f7f7f80;
                    }
                    x2 = *(void*)(x6 + 0x60);
                    x0 = x12 + x2;
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x3 = *(void*)(x1 + 16);
                    x4 = *(void*)(x3);
                    __asm("mvn x4, x4");
                    x5 = *(void*)(x0 + 0x58);
                    x3 += 8;
                    x4 &= -0x7f7f7f7f7f7f7f80;
                    while (true) {
                        if (x4 == 0) {
                            goto label_3005cc;
                        } else {
                            w6 = *(void*)(x3);
                            if (w2 != w6) {
label_300590:
                                x3 += x5;
                                __asm("lsr x4, x4, #0x8");
                                continue;
                            } else {
                                if (((w4 >> 7) & 1) == 0) {
                                    goto label_300590;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    x2 = *(void*)(x0 + 0x60);
                    x0 = x3 + x2;
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_3004b4:
    x8 = x0 + x4;
    x8 += 1;
    x4 = x8 & x3;
    x0 += 1;
    goto label_3004c4;
label_3004fc:
    x12 = x11 - 1;
    x11 = x12 & x11;
    while (true) {
        if (x11 == 0) {
            goto label_300544;
        } else {
            x12 = *(void*)(x6 + 0x58);
            __asm("rbit x13, x11");
            __asm("clz x13, x13");
            __asm("lsr x13, x13, #0x3");
            x12 = x13 * x12;
            x12 += 8;
            w13 = *(void*)(x8 + x12);
            x12 += x8;
            if (w7 != w13) {
                goto label_3004fc;
            } else {
                break;
            }
        }
    }
    goto label_300540;
label_300544:
    __asm("mvn x8, x9, lsl #6");
    x8 &= x9;
    if ((x8 & -0x7f7f7f7f7f7f7f80) == 0) {
        goto label_3004b4;
    } else {
        x0 += 0xba0;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_3005cc:
    x0 += 0xba0;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

