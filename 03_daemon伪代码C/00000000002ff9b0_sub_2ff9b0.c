// sub_2ff9b0 at 0x2ff9b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2ff9b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    if (x1 == 0) {
label_2ffabc:
        w3 = *(void*)(x0 + 0x68);
        if (((w3 >> 1) & 1) != 0) {
            sub_2fd020(*(void*)(x0 + 0x30), x2);
        } else {
            x0 = xzr;
            x1 = xzr;
        }
        if (x0 != 0) {
            sub_364d90(*(void*)(x0 + 8));
label_2ffb00:
            x7 = x1 + x4;
            x7 += 1;
            x4 = x7 & x3;
            x1 += 1;
label_2ffb10:
            stack_30 = x1;
            stack_38 = x4;
            x7 = *(void*)(x6 + 0x50);
            x8 = *(void*)(x2 + 16);
            x7 *= x4;
            x8 = 0x101010101010101;
            x9 = x8 * x5;
            stack_60 = x7;
            x7 = *(void*)(x7);
            x10 = x7 ^ x9;
            x10 -= x8;
            __asm("eon x7, x7, x9");
            x7 &= x10;
            x7 &= -0x7f7f7f7f7f7f7f80;
            while (true) {
                if (x7 == 0) {
                    goto label_2ffbe8;
                } else {
                    stack_40 = x7;
                    x9 = *(void*)(x6 + 0x58);
                    x10 = stack_60;
                    __asm("rbit x11, x7");
                    __asm("clz x11, x11");
                    __asm("lsr x11, x11, #0x3");
                    x9 = x11 * x9;
                    x9 += 8;
                    x11 = x9 + x10;
                    stack_50 = x11;
                    w12 = *(void*)(x6 + 0x68);
                    if (((w12 >> 2) & 1) == 0) {
                        x9 = x11;
                    } else {
                        x9 = *(void*)(x10 + x9);
                    }
                    x2 = *(void*)(x6 + 0x30);
                    x26 = *(void*)(x2 + 0x18);
                    x0 = (*x2)(x0, x9, *(void*)(x26));
                    if (((w0 >> 0) & 1) == 0) {
                        x9 = stack_40;
                        x10 = x9 - 1;
                        x7 = x9 & x10;
                        x0 = stack_88;
                        x1 = stack_30;
                        x2 = stack_58;
                        x3 = stack_48;
                        x4 = stack_38;
                        x5 = stack_28;
                        x6 = stack_78;
                        x8 = 0x101010101010101;
                        continue;
                    } else {
                        break;
                    }
                }
            }
            x2 = stack_78;
            x3 = *(void*)(x2 + 0x60);
            x4 = stack_50;
            x5 = x3 + x4;
            w2 = *(void*)(x2 + 0x68);
            if (((w2 >> 3) & 1) != 0) {
                x5 = *(void*)(x4 + x3);
            }
            x0 = x5;
            x1 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 += 0xba0;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x3 = *(void*)(x1);
        if (x3 == 0) {
            goto label_2ffabc;
        } else {
            stack_78 = x0;
            stack_80 = x1;
            stack_88 = x2;
            w3 = *(void*)(x1 + 0x22);
            if (w3 != 0) {
                sub_365030("", 0x21);
                x0 = stack_78;
                x1 = stack_80;
                x2 = stack_88;
            }
            x26 = *(void*)(x0 + 0x48);
            (*x3)(x2, *(void*)(x1 + 8), x2, *(void*)(x26));
            x2 = stack_80;
            x3 = *(void*)(x2 + 0x18);
            if (x3 == 0) {
                x4 = x0;
                sub_2fc4e0(x2, stack_78, x4, stack_88);
                if (((w2 >> 0) & 1) == 0) {
                    x0 += 0xba0;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x0 = x1;
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                if (x3 != 1) {
                    w3 = *(void*)(x2 + 0x21);
                    __asm("lsr x3, x0, x3");
                } else {
                    x3 = xzr;
                }
                x2 = *(void*)(x2 + 16);
                x2 = *(void*)(x2 + (x3 << 3));
                stack_58 = x2;
                x3 = *(void*)(x2 + 0x18);
                stack_48 = x3;
                x4 = x3 & ((uint64_t)x0 >> 7);
                x5 = x0 & 0x7f;
                stack_28 = x5;
                x6 = stack_78;
                x0 = stack_88;
                x1 = xzr;
                goto label_2ffb10;
            }
        }
    }
label_2ffbe8:
    x7 = stack_60;
    x7 = *(void*)(x7);
    __asm("mvn x9, x7, lsl #6");
    x7 = x9 & x7;
    if ((x7 & -0x7f7f7f7f7f7f7f80) == 0) {
        goto label_2ffb00;
    } else {
        x0 += 0xba0;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

