// sub_301b20 at 0x301b20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_301b20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x60;
        if (x17 <= x16 /* unsigned */) {
label_301fbc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_301b44:
    stack_e8 = x0;
    stack_f0 = x1;
    stack_f8 = x2;
    stack_100 = x3;
    w4 = *(void*)(x1 + 0x22);
    if (w4 != 0) {
        sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15);
        x0 = stack_e8;
        x1 = stack_f0;
        x2 = stack_f8;
        x3 = stack_100;
    }
    stack_b0[0] = x2; stack_b0[1] = x3;
    x26 = *(void*)(x0 + 0x48);
    x0 = (*x2)(sp + 0xb0, *(void*)(x1 + 8), *(void*)(x26));
    stack_70 = x0;
    x2 = stack_f0;
    w3 = *(void*)(x2 + 0x22);
    x3 ^= 1;
    *(void*)(x2 + 0x22) = w3;
    x3 = *(void*)(x2 + 16);
    if (x3 == 0) {
        sub_2fc8f0(x2, stack_e8);
        x0 = stack_70;
        x2 = stack_f0;
    }
    x5 = *(void*)(x2 + 0x18);
    if (x5 != 0) {
        while (true) {
label_301c5c:
            x3 = *(void*)(x2 + 0x18);
            if (x3 != 1) {
                w3 = *(void*)(x2 + 0x21);
                __asm("lsr x3, x0, x3");
            } else {
                x3 = xzr;
            }
        }
        x4 = *(void*)(x1 + 0x58);
        x4 = x9 * x4;
        x5 = stack_c0;
        x4 += 8;
        x8 = x5 + x4;
        *(void*)(x8 + 8) = x7;
        w7 = *(uint64_t*)0x6e5aa0;
        if (w7 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x5 + x4));
            x8 = stack_f8;
            *(void*)(x25)[0] = x8; *(void*)(x25)[1] = x7;
        } else {
            x8 = stack_f8;
        }
        *(void*)(x5 + x4) = x8;
        x4 = *(void*)(x1 + 0x58)[0]; x5 = *(void*)(x1 + 0x58)[1];
        x4 *= x9;
        x5 = stack_c0;
        x4 += 8;
        *(void*)(x5 + x9) = w6;
        w6 = *(void*)(x3 + 4);
        x6 -= 1;
        *(void*)(x3 + 4) = w6;
        w6 = *(void*)(x3);
        x6 += 1;
        *(void*)(x3) = w6;
        x3 = *(void*)(x2);
        x3 += 1;
        *(void*)(x2) = x3;
        x3 = x5 + x4;
label_301f5c:
        w4 = *(void*)(x2 + 0x22);
        if (w4 == 0) {
            sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15, x2, x3);
            x2 = stack_f0;
            x3 = stack_a8;
        }
        w1 = *(void*)(x2 + 0x22);
        x1 ^= 1;
        *(void*)(x2 + 0x22) = w1;
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x2);
        if (x5 < 8 /* unsigned */) {
            x5 = x0;
            sub_2fd9c0(x2, stack_e8, x5, stack_f8, stack_100);
            x5 = stack_f0;
            w6 = *(void*)(x5 + 0x22);
            if (w6 == 0) {
                stack_d0 = x0;
                sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15);
                x0 = stack_d0;
                x5 = stack_f0;
            }
            w1 = *(void*)(x5 + 0x22);
            x1 ^= 1;
            *(void*)(x5 + 0x22) = w1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_2fc970(x2, stack_e8);
            x0 = stack_70;
            x2 = stack_f0;
            goto label_301c5c;
        }
    }
    stack_e0 = x30;
    stack_8 = x29;
    stack_f8 = x2;
    if (x1 == 0) {
        x27 += 0xdf0;
        x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        if (x2 != 0) {
            x2 = *(void*)(x2 + 8);
        }
        sub_364d90(x2);
        goto label_301fbc;
    }
    goto label_301b44;
label_301c4c:
    sub_2ff2f0(x3);
    x0 = stack_70;
    x2 = stack_f0;
    goto label_301c5c;
    x4 = *(void*)(x2 + 16);
    x3 = *(void*)(x4 + (x3 << 3));
    stack_a0 = x3;
    x4 = *(void*)(x3 + 0x18);
    stack_60 = x4;
    x5 = x4 & ((uint64_t)x0 >> 7);
    x6 = x0 & 0x7f;
    stack_40 = x6;
    x7 = stack_100;
    x1 = stack_e8;
    x8 = xzr;
    x9 = xzr;
    x10 = xzr;
    while (true) {
label_301cc8:
        stack_50 = x10;
        stack_48 = x5;
        stack_c8 = x8;
        stack_80 = x9;
        x11 = *(void*)(x1 + 0x50);
        x12 = *(void*)(x3 + 16);
        x11 *= x5;
        stack_90 = x11;
        x12 = 0x101010101010101;
        x13 = x12 * x6;
        stack_c0 = x11;
        x14 = *(void*)(x11);
        stack_78 = x14;
        x15 = x14 ^ x13;
        x15 -= x12;
        __asm("eon x13, x14, x13");
        x13 &= x15;
        x13 &= -0x7f7f7f7f7f7f7f80;
    }
label_301e08:
    if (x8 == 0) {
        x9 = x13;
    } else {
        stack_c0 = x8;
        w4 = *(void*)(x3 + 4);
        x4 += 1;
        *(void*)(x3 + 4) = w4;
    }
    w4 = *(void*)(x3 + 4);
    if (w4 == 0) {
        stack_68 = x9;
        sub_2fe490(x3);
        x0 = stack_70;
        x1 = stack_e8;
        x2 = stack_f0;
        x3 = stack_a0;
        x6 = stack_40;
        x7 = stack_100;
        x9 = stack_68;
        x12 = 0x101010101010101;
    }
    w4 = *(void*)(x3 + 4);
    if (w4 == 0) {
        goto label_301c4c;
    } else {
        goto label_301e60;
    }
    goto label_301f5c;
label_301cb8:
    x11 = x10 + x5;
    x11 += 1;
    x5 = x11 & x4;
    x10 += 1;
    goto label_301cc8;
label_301d18:
    x15 = x13 - 1;
    x13 &= x15;
    while (true) {
        if (x13 == 0) {
            goto label_301dc4;
        } else {
            x15 = *(void*)(x1 + 0x58);
            __asm("rbit x16, x13");
            __asm("clz x16, x16");
            __asm("lsr x16, x16, #0x3");
            x15 = x16 * x15;
            x15 += 8;
            x17 = x11 + x15;
            x19 = *(void*)(x17 + 8);
            x20 = *(void*)(x11 + x15);
            if (x7 != x19) {
                goto label_301d18;
            } else {
                stack_58 = x13;
                stack_38 = x16;
                stack_98 = x17;
                stack_88 = x15;
                x0 = sub_2f3790(stack_f8, x20, x7);
                if (((w0 >> 0) & 1) != 0) {
                    goto label_301e64;
                } else {
                    x0 = stack_70;
                    x1 = stack_e8;
                    x2 = stack_f0;
                    x3 = stack_a0;
                    x4 = stack_60;
                    x5 = stack_48;
                    x6 = stack_40;
                    x7 = stack_100;
                    x8 = stack_c8;
                    x9 = stack_80;
                    x10 = stack_50;
                    x11 = stack_90;
                    x12 = 0x101010101010101;
                    x13 = stack_58;
                    x14 = stack_78;
                    goto label_301d18;
                }
                break;
            }
            break;
        }
        break;
    }
    goto label_301f5c;
label_301dc4:
    x13 = x14 & -0x7f7f7f7f7f7f7f80;
    if (x13 == 0) {
        goto label_301cb8;
    } else {
        __asm("rbit x13, x13");
        __asm("clz x13, x13");
        x14 = x11 + ((uint64_t)x13 >> 3);
        w14 = *(void*)(x14);
        __asm("lsr x13, x13, #0x3");
        if (w14 != 0xfe) {
            goto label_301e08;
        } else {
            __asm("csel x9, x9, x13, ne");
            __asm("csel x8, x8, x11, ne");
            goto label_301cb8;
        }
    }
    goto label_301f5c;
label_301e64:
    x2 = stack_100;
    x3 = stack_98;
    *(void*)(x3 + 8) = x2;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x2 = stack_88;
        x3 = stack_90;
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x3 + x2));
        x5 = stack_f8;
        *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x4;
    } else {
        x2 = stack_88;
        x3 = stack_90;
        x5 = stack_f8;
    }
    *(void*)(x3 + x2) = x5;
    x2 = stack_e8;
    x2 = *(void*)(x2 + 0x58)[0]; x3 = *(void*)(x2 + 0x58)[1];
    x4 = stack_38;
    x2 = x4 * x2;
    x3 = stack_c0;
    x2 += 8;
    x2 = x3 + x2;
    x3 = x2;
    x2 = stack_f0;
    goto label_301f5c;
}

