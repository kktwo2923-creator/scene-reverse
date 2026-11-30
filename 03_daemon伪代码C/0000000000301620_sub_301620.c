// sub_301620 at 0x301620, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_301620()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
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
    stack_90 = x30;
    stack_8 = x29;
    stack_a8 = x2;
    if (x1 == 0) {
        x0 += 0xba0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x1);
        if (x4 == 0) {
            x0 += 0xba0;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w4 = *(void*)(x1 + 0x22);
            if (w4 != 0) {
                sub_365030("", 0x21);
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x4 = *(void*)(x1 + 0x18);
                if (x4 <= 0) {
                    x4 = x0;
                    x0 = sub_2fd780(x1, x4);
                    if (x0 == 0) {
                        x0 += 0xba0;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    stack_98 = x0;
                    stack_a0 = x1;
                    stack_b0 = x3;
                    stack_a8 = x2;
                    stack_78[0] = x2; stack_78[1] = x3;
                    x26 = *(void*)(x0 + 0x48);
                    (*x2)(sp + 0x78, *(void*)(x1 + 8), *(void*)(x26));
                    x2 = stack_a0;
                    x3 = *(void*)(x2 + 0x18);
                    if (x3 != 1) {
                        w3 = *(void*)(x2 + 0x21);
                        __asm("lsr x3, x0, x3");
                    } else {
                        x3 = xzr;
                    }
                    x4 = *(void*)(x2 + 16);
                    x3 = *(void*)(x4 + (x3 << 3));
                    stack_70 = x3;
                    x4 = *(void*)(x3 + 0x18);
                    stack_50 = x4;
                    x5 = x4 & ((uint64_t)x0 >> 7);
                    x6 = x0 & 0x7f;
                    stack_30 = x6;
                    x2 = stack_b0;
                    x7 = stack_98;
                    x0 = xzr;
                    while (true) {
label_301758:
                        stack_40 = x0;
                        stack_38 = x5;
                        x8 = *(void*)(x7 + 0x50);
                        x9 = *(void*)(x3 + 16);
                        x8 *= x5;
                        stack_60 = x8;
                        x9 = *(void*)(x8);
                        stack_58 = x9;
                        x10 = 0x101010101010101;
                        x11 = x10 * x6;
                        x12 = x9 ^ x11;
                        x12 -= x10;
                        __asm("eon x11, x9, x11");
                        x11 &= x12;
                        x11 &= -0x7f7f7f7f7f7f7f80;
                    }
                    x0 += 0xba0;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_301748:
    x8 = x0 + x5;
    x8 += 1;
    x5 = x8 & x4;
    x0 += 1;
    goto label_301758;
label_3017a0:
    x12 = x11 - 1;
    x11 &= x12;
    while (true) {
        if (x11 == 0) {
            break;
        } else {
            x12 = *(void*)(x7 + 0x58);
            __asm("rbit x13, x11");
            __asm("clz x13, x13");
            __asm("lsr x13, x13, #0x3");
            x12 = x13 * x12;
            x12 += 8;
            x13 = x8 + x12;
            x14 = *(void*)(x13 + 8);
            x1 = *(void*)(x8 + x12);
            if (x2 != x14) {
                goto label_3017a0;
            } else {
                stack_48 = x11;
                stack_68 = x13;
                x0 = sub_2f3790(stack_a8);
                if (((w0 >> 0) & 1) != 0) {
                    goto label_301848;
                } else {
                    x0 = stack_40;
                    x2 = stack_b0;
                    x3 = stack_70;
                    x4 = stack_50;
                    x5 = stack_38;
                    x6 = stack_30;
                    x7 = stack_98;
                    x8 = stack_60;
                    x9 = stack_58;
                    x10 = 0x101010101010101;
                    x11 = stack_48;
                    goto label_3017a0;
                }
            }
        }
    }
    __asm("mvn x8, x9, lsl #6");
    x8 &= x9;
    if ((x8 & -0x7f7f7f7f7f7f7f80) == 0) {
        goto label_301748;
    } else {
        goto label_301844;
    }
label_301848:
    x1 = stack_68;
    x0 = x1 + 16;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

