// sub_2fbf40 at 0x2fbf40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fbf40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fc144:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_80 = x3;
    if (x2 == 0) {
        x0 += 0x580;
        x0 = sub_30e0a0();
        x2 = x0;
    }
    x0 = sub_365cc0(x0, x1, x2);
    x1 = stack_50;
    *(void*)(x1 + 8) = x0;
    x0 = stack_70;
    if (x0 <= 8 /* unsigned */) {
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("lsl x3, x0, #0x3");
        x4 = 0x2492492492492493;
        __asm("umulh x4, x4, x3");
        x3 -= x4;
        x3 = x4 + ((uint64_t)x3 >> 1);
        if (x0 > ((uint64_t)x3 >> 2) /* unsigned */) {
            x0 = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("lsr x3, x3, #0x2");
            x4 = x3 + 0x3ff;
            __asm("lsr x4, x4, #0xa");
            x4 -= 1;
            __asm("clz x4, x4");
            x5 = 0x40;
            x4 = x5 - x4;
            x5 = 1;
            __asm("lsl x2, x5, x4");
            x4 = 0x400;
            __asm("umulh x4, x4, x2");
            if (x4 != 0) {
                x0 = x1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                __asm("lsl x4, x2, #0xa");
                x5 = stack_68;
                x6 = *(void*)(x5 + 0x50);
                x7 = x6 * x4;
                __asm("umulh x4, x4, x6");
                if (x4 != 0) {
                    x0 = x1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x4 = stack_80;
                    if (x4 < x7 /* unsigned */) {
                        x0 = x1;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        stack_30 = x3;
                        stack_40 = x2;
                        __asm("rbit x3, x2");
                        __asm("clz x3, x3");
                        *(void*)(x1 + 0x20) = w3;
                        x4 = 0x40;
                        x3 = x4 - x3;
                        x0 += 0xd00;
                        x0 = sub_366de0(x0, x2, x2, w3);
                        stack_48 = x0;
                        x1 = xzr;
                        while (true) {
                            x4 = stack_40;
                            if (x1 >= x4) {
                                break;
                            } else {
                                stack_38 = x1;
                                x5 = stack_30;
                                __asm("udiv x4, x5, x4");
                                x5 = stack_50;
                                sub_2fdc20(stack_68, x4, x1, *(void*)(x5 + 0x20));
                                w4 = *(uint64_t*)0x6e6aa0;
                                if (w4 != 0) {
                                    x4 = stack_38;
                                    x5 = stack_48;
                                    x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5 + (x4 << 3)));
                                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x6;
                                } else {
                                    x4 = stack_38;
                                    x5 = stack_48;
                                }
                                *(void*)(x5 + (x4 << 3)) = x0;
                                x1 = x4 + 1;
                                x0 = x5;
                                continue;
                            }
                            break;
                        }
                        if (x4 == 0) {
                            sub_36bea0();
                            goto label_2fc144;
                        } else {
                            w1 = *(uint64_t*)0x6e6aa0;
                            if (w1 != 0) {
                                x1 = stack_50;
                                x0 = sub_36bbd0(x0, x1, *(void*)(x1 + 16));
                                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                            } else {
                                x1 = stack_50;
                            }
                            *(void*)(x1 + 16) = x0;
                            *(void*)(x1 + 0x18) = x4;
                            x0 = x1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                }
            }
        }
    }
}

