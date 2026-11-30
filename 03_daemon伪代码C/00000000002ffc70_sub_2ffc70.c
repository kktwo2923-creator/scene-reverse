// sub_2ffc70 at 0x2ffc70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2ffc70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
label_300148:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_2ffc90:
    stack_c8 = x0;
    stack_d0 = x1;
    stack_d8 = x2;
    w3 = *(void*)(x1 + 0x22);
    if (w3 != 0) {
        sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15);
        x0 = stack_c8;
        x1 = stack_d0;
        x2 = stack_d8;
    }
    x26 = *(void*)(x0 + 0x48);
    x0 = (*x3)(x2, *(void*)(x1 + 8), x2, *(void*)(x26));
    stack_58 = x0;
    x2 = stack_d0;
    w3 = *(void*)(x2 + 0x22);
    x3 ^= 1;
    *(void*)(x2 + 0x22) = w3;
    x3 = *(void*)(x2 + 16);
    if (x3 == 0) {
        sub_2fc8f0(x2, stack_c8);
        x0 = stack_58;
        x2 = stack_d0;
    }
    x4 = *(void*)(x2 + 0x18);
    if (x4 != 0) {
        while (true) {
label_2ffd98:
            x3 = *(void*)(x2 + 0x18);
            if (x3 != 1) {
                w3 = *(void*)(x2 + 0x21);
                __asm("lsr x3, x0, x3");
            } else {
                x3 = xzr;
            }
        }
        x3 = stack_c8;
        w4 = *(void*)(x3 + 0x68);
        if (((w4 >> 0) & 1) != 0) {
            sub_3637a0(*(void*)(x3 + 0x30), stack_88, stack_d8);
            x3 = stack_c8;
        }
        x2 = *(void*)(x3 + 0x60);
        x4 = stack_78;
        x5 = x2 + x4;
        w3 = *(void*)(x3 + 0x68);
        if (((w3 >> 3) & 1) != 0) {
            x5 = *(void*)(x4 + x2);
        }
        x2 = stack_d0;
        x6 = x5;
label_3000e8:
        w3 = *(void*)(x2 + 0x22);
        if (w3 == 0) {
            sub_365030("", 0x15, x2, x3, x4, x5, x6);
            x2 = stack_d0;
            x6 = stack_90;
        }
        w1 = *(void*)(x2 + 0x22);
        x1 ^= 1;
        *(void*)(x2 + 0x22) = w1;
        x0 = x6;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x2);
        if (x4 < 8 /* unsigned */) {
            x4 = x0;
            sub_2fc630(x2, stack_c8, x4, stack_d8);
            x4 = stack_d0;
            w5 = *(void*)(x4 + 0x22);
            if (w5 == 0) {
                stack_a8 = x0;
                sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15);
                x0 = stack_a8;
                x4 = stack_d0;
            }
            w1 = *(void*)(x4 + 0x22);
            x1 ^= 1;
            *(void*)(x4 + 0x22) = w1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_2fc970(x2, stack_c8);
            x0 = stack_58;
            x2 = stack_d0;
            goto label_2ffd98;
        }
    }
    stack_c0 = x30;
    stack_8 = x29;
    if (x1 == 0) {
        x27 += 0xdf0;
        x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        if (x2 != 0) {
            x2 = *(void*)(x2 + 8);
        }
        sub_364d90(x2);
        goto label_300148;
    }
    goto label_2ffc90;
label_2ffd88:
    sub_2ff2f0(x3);
    x0 = stack_58;
    x2 = stack_d0;
    goto label_2ffd98;
    x4 = *(void*)(x2 + 16);
    x3 = *(void*)(x4 + (x3 << 3));
    stack_80 = x3;
    x4 = *(void*)(x3 + 0x18);
    stack_48 = x4;
    x5 = x4 & ((uint64_t)x0 >> 7);
    x6 = x0 & 0x7f;
    stack_28 = x6;
    x1 = stack_c8;
    x7 = stack_d8;
    x8 = xzr;
    x9 = xzr;
    x10 = xzr;
    while (true) {
label_2ffe08:
        stack_38 = x10;
        stack_30 = x5;
        stack_a0 = x8;
        stack_60 = x9;
        x11 = *(void*)(x1 + 0x50);
        x12 = *(void*)(x3 + 16);
        x11 *= x5;
        x12 = 0x101010101010101;
        x13 = x12 * x6;
        stack_98 = x11;
        x11 = *(void*)(x11);
        x14 = x11 ^ x13;
        x14 -= x12;
        __asm("eon x11, x11, x13");
        x11 &= x14;
        x11 &= -0x7f7f7f7f7f7f7f80;
    }
    goto label_2ffefc;
label_2ffdf4:
    x13 = x10 + x5;
    x13 += 1;
    x5 = x13 & x4;
    x10 += 1;
    x8 = x11;
    goto label_2ffe08;
label_2ffe50:
    x13 = stack_40;
    x14 = x13 - 1;
    x11 = x13 & x14;
    x0 = stack_58;
    x1 = stack_c8;
    x2 = stack_d0;
    x3 = stack_80;
    x4 = stack_48;
    x5 = stack_30;
    x6 = stack_28;
    x7 = stack_d8;
    x8 = stack_a0;
    x9 = stack_60;
    x10 = stack_38;
    x12 = 0x101010101010101;
    while (true) {
        if (x11 == 0) {
            goto label_2fff00;
        } else {
            stack_40 = x11;
            x13 = *(void*)(x1 + 0x58);
            x14 = stack_98;
            __asm("rbit x15, x11");
            __asm("clz x15, x15");
            __asm("lsr x15, x15, #0x3");
            x13 = x15 * x13;
            x13 += 8;
            x15 = x13 + x14;
            stack_78 = x15;
            w16 = *(void*)(x1 + 0x68);
            if (((w16 >> 2) & 1) == 0) {
                x13 = x15;
            } else {
                x13 = *(void*)(x14 + x13);
            }
            stack_88 = x13;
            x2 = *(void*)(x1 + 0x30);
            x26 = *(void*)(x2 + 0x18);
            x0 = (*x2)(x7, x13, *(void*)(x26));
            if (((w0 >> 0) & 1) == 0) {
                goto label_2ffe50;
            } else {
                goto label_2ffefc;
            }
            break;
        }
        break;
    }
    goto label_3000e8;
label_2fff00:
    x11 = stack_98;
    x13 = *(void*)(x11);
    __asm("mvn x14, x13, lsl #6");
    x14 &= x13;
    x14 &= -0x7f7f7f7f7f7f7f80;
    if (x14 != 0) {
        if (x8 == 0) {
            __asm("rbit x4, x14");
            __asm("clz x4, x4");
            __asm("lsr x9, x4, #0x3");
        } else {
            stack_98 = x8;
            w4 = *(void*)(x3 + 4);
            x4 += 1;
            *(void*)(x3 + 4) = w4;
        }
        w4 = *(void*)(x3 + 4);
        if (w4 == 0) {
            goto label_2ffd88;
        } else {
            stack_50 = x9;
            x4 = *(void*)(x1 + 0x58);
            x4 = x9 * x4;
            x5 = stack_98;
            x4 += 8;
            x8 = x5 + x4;
            stack_70 = x8;
            w10 = *(void*)(x1 + 0x68);
            if (((w10 >> 2) & 1) != 0) {
                sub_363130(*(void*)(x1 + 0x30), x1, x2, x3, x4, x5);
                w1 = *(uint64_t*)0x6e6aa0;
                if (w1 != 0) {
                    x3 = stack_68;
                    x4 = stack_b0;
                    x0 = sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x4 + x3));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x5;
                } else {
                    x3 = stack_68;
                    x4 = stack_b0;
                }
                *(void*)(x4 + x3) = x0;
                x1 = stack_c8;
                x7 = stack_d8;
                x8 = x0;
            }
            sub_3637a0(*(void*)(x1 + 0x30), x8, x7);
            x3 = stack_c8;
            x4 = *(void*)(x3 + 0x60);
            x5 = stack_70;
            x6 = x4 + x5;
            w7 = *(void*)(x3 + 0x68);
            if (((w7 >> 3) & 1) != 0) {
                sub_363130(*(void*)(x3 + 0x38), x1, x2, x3, x4);
                w1 = *(uint64_t*)0x6e6aa0;
                if (w1 != 0) {
                    x2 = stack_68;
                    x3 = stack_70;
                    x0 = sub_36bbd0(x0, x1, x2, x3, *(void*)(x3 + x2));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x4;
                } else {
                    x2 = stack_68;
                    x3 = stack_70;
                }
                *(void*)(x3 + x2) = x0;
                x6 = x0;
            }
            x2 = stack_98;
            x3 = stack_50;
            x4 = stack_28;
            *(void*)(x2 + x3) = w4;
            x2 = stack_80;
            w3 = *(void*)(x2 + 4);
            x3 -= 1;
            *(void*)(x2 + 4) = w3;
            w3 = *(void*)(x2);
            x3 += 1;
            *(void*)(x2) = w3;
            x2 = stack_d0;
            x3 = *(void*)(x2);
            x3 += 1;
            *(void*)(x2) = x3;
        }
    } else {
        if (x8 == 0) {
            x8 = x13 & -0x7f7f7f7f7f7f7f80;
            if (x8 == 0) {
                x11 = xzr;
            } else {
                __asm("rbit x8, x8");
                __asm("clz x8, x8");
                __asm("lsr x9, x8, #0x3");
            }
        } else {
            x11 = x8;
        }
        goto label_2ffdf4;
    }
    goto label_3000e8;
}

