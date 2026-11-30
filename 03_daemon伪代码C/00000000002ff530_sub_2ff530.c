// sub_2ff530 at 0x2ff530, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2ff530()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_88 = x2;
    __asm("ubfx x4, x3, #0x0, #0x10");
    sub_2fdc20(x1, x4, *(void*)(x0 + 8), *(void*)(x0 + 6));
    x4 = stack_78;
    w5 = *(void*)(x4 + 2);
    if (w5 != 0) {
        stack_48 = x0;
        x2 = stack_80;
        x1 = xzr;
        while (true) {
            x3 = *(void*)(x4 + 0x18);
            if (x1 > x3 /* unsigned */) {
                break;
            } else {
                stack_40 = x1;
                x3 = *(void*)(x2 + 0x50);
                x5 = *(void*)(x4 + 16);
                x3 *= x1;
                stack_58 = x3;
                x3 = xzr;
                while (true) {
                    if (x3 >= 8 /* unsigned */) {
                        break;
                    } else {
                        x5 = stack_58;
                        w6 = *(void*)(x5 + x3);
                        if (((w6 >> 7) & 1) == 0) {
                            x6 = *(void*)(x2 + 0x58);
                            x6 = x3 * x6;
                            x7 = x6 + 8;
                            x8 = x7 + x5;
                            w9 = *(void*)(x2 + 0x68);
                            if (((w9 >> 2) & 1) != 0) {
                                x8 = *(void*)(x5 + x7);
                            }
                            stack_38 = x3;
                            x7 = *(void*)(x2 + 0x60);
                            x6 += x7;
                            x6 += 8;
                            x7 = x6 + x5;
                            if (((w9 >> 3) & 1) != 0) {
                                x7 = *(void*)(x5 + x6);
                            }
                            stack_50 = x8;
                            x26 = *(void*)(x2 + 0x48);
                            x3 = stack_88;
                            x0 = (*x2)(x8, *(void*)(x3 + 8), *(void*)(x26), x3, x4, x5, x6, x7);
                            sub_2fdff0(stack_48, stack_80, x0, stack_50, stack_60);
                            x0 = stack_48;
                            x1 = stack_40;
                            x2 = stack_80;
                            x3 = stack_38;
                            x4 = stack_78;
                        }
                        x3 += 1;
                        continue;
                    }
                    break;
                }
                x1 += 1;
                continue;
            }
            break;
        }
    }
    x1 = stack_88;
    w2 = *(void*)(x1 + 0x20);
    w3 = *(void*)(x0 + 6);
    x2 -= x3;
    x3 = 1;
    __asm("lsl x3, x3, x2");
    __asm("ubfx x2, x2, #0x0, #0x8");
    __asm("csel x2, x3, xzr, lo");
    x3 = xzr;
    while (true) {
        if (x3 >= x2) {
            break;
        } else {
            x5 = *(void*)(x0 + 8);
            x5 = x3 + x5;
            x6 = *(void*)(x1 + 16);
            w7 = *(uint64_t*)0x6e6aa0;
            if (w7 != 0) {
                x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x6 + (x5 << 3)));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x7;
            }
            *(void*)(x6 + (x5 << 3)) = x0;
            x3 += 1;
            continue;
        }
        break;
    }
    x0 = -1;
    *(void*)(x4 + 8) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

