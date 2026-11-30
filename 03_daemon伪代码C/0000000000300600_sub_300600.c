// sub_300600 at 0x300600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_300600()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_300980:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_30061c:
    stack_78 = x0;
    stack_80 = x1;
    stack_88 = w2;
    w3 = *(void*)(x1 + 0x22);
    if (w3 != 0) {
        sub_365030("", 0x15);
        x0 = stack_78;
        x1 = stack_80;
        w2 = stack_88;
    }
    stack_2c = w2;
    x26 = *(void*)(x0 + 0x48);
    x0 = (*x2)(sp + 0x2c, *(void*)(x1 + 8), *(void*)(x26));
    stack_40 = x0;
    x2 = stack_80;
    w3 = *(void*)(x2 + 0x22);
    x3 ^= 1;
    *(void*)(x2 + 0x22) = w3;
    x3 = *(void*)(x2 + 16);
    if (x3 == 0) {
        sub_2fc8f0(x2, stack_78);
        x0 = stack_40;
        x2 = stack_80;
    }
    x4 = *(void*)(x2 + 0x18);
    if (x4 != 0) {
        while (true) {
label_300728:
            x3 = *(void*)(x2 + 0x18);
            if (x3 != 1) {
                w3 = *(void*)(x2 + 0x21);
                __asm("lsr x3, x0, x3");
            } else {
                x3 = xzr;
            }
        }
        x3 = *(void*)(x1 + 0x60);
        x3 += x15;
        x3 += 8;
        x3 = x11 + x3;
label_300920:
        w4 = *(void*)(x2 + 0x22);
        if (w4 == 0) {
            sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15, x2, x3);
            x2 = stack_80;
            x3 = stack_50;
        }
        w1 = *(void*)(x2 + 0x22);
        x1 ^= 1;
        *(void*)(x2 + 0x22) = w1;
        x0 = x3;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x2);
        if (x4 < 8 /* unsigned */) {
            x4 = x0;
            sub_2fd2d0(x2, stack_78, x4, stack_88);
            x4 = stack_80;
            w5 = *(void*)(x4 + 0x22);
            if (w5 == 0) {
                stack_60 = x0;
                sub_365030("concurrent map writes (%d line(s) omitted)cannot parse line: %wreading note name: %wno versions specifiednot a load from...", 0x15);
                x0 = stack_60;
                x4 = stack_80;
            }
            w1 = *(void*)(x4 + 0x22);
            x1 ^= 1;
            *(void*)(x4 + 0x22) = w1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_2fc970(x2, stack_78);
            x0 = stack_40;
            x2 = stack_80;
            goto label_300728;
        }
    }
    stack_70 = x30;
    stack_8 = x29;
    if (x1 == 0) {
        x27 += 0xdf0;
        x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        if (x2 != 0) {
            x2 = *(void*)(x2 + 8);
        }
        sub_364d90(x2);
        goto label_300980;
    }
    goto label_30061c;
label_300718:
    sub_2ff2f0(x3);
    x0 = stack_40;
    x2 = stack_80;
    goto label_300728;
    x4 = *(void*)(x2 + 16);
    x3 = *(void*)(x4 + (x3 << 3));
    x4 = *(void*)(x3 + 0x18);
    x5 = x4 & ((uint64_t)x0 >> 7);
    x6 = x0 & 0x7f;
    w7 = stack_88;
    x1 = stack_78;
    x8 = xzr;
    x9 = xzr;
    x10 = xzr;
    while (true) {
label_300788:
        x11 = *(void*)(x1 + 0x50);
        x12 = *(void*)(x3 + 16);
        x11 *= x5;
        x12 = 0x101010101010101;
        x13 = x12 * x6;
        stack_58 = x11;
        x14 = *(void*)(x11);
        x15 = x14 ^ x13;
        x15 -= x12;
        __asm("eon x13, x14, x13");
        x13 &= x15;
        x13 &= -0x7f7f7f7f7f7f7f80;
    }
    goto label_300800;
label_300778:
    x11 = x10 + x5;
    x11 += 1;
    x5 = x11 & x4;
    x10 += 1;
    goto label_300788;
label_3007c0:
    x15 = x13 - 1;
    x13 &= x15;
    while (true) {
        if (x13 == 0) {
            goto label_300804;
        } else {
            x15 = *(void*)(x1 + 0x58);
            __asm("rbit x16, x13");
            __asm("clz x16, x16");
            __asm("lsr x16, x16, #0x3");
            x15 *= x16;
            x16 = x15 + 8;
            w16 = *(void*)(x11 + x16);
            if (w7 != w16) {
                goto label_3007c0;
            } else {
                goto label_300800;
            }
            break;
        }
        break;
    }
    goto label_300920;
label_300804:
    x13 = x14 & -0x7f7f7f7f7f7f7f80;
    if (x13 == 0) {
        goto label_300778;
    } else {
        __asm("rbit x13, x13");
        __asm("clz x13, x13");
        x14 = x11 + ((uint64_t)x13 >> 3);
        w14 = *(void*)(x14);
        __asm("lsr x13, x13, #0x3");
        if (w14 != 0xfe) {
            if (x8 == 0) {
                x9 = x13;
            } else {
                stack_58 = x8;
                w4 = *(void*)(x3 + 4);
                x4 += 1;
                *(void*)(x3 + 4) = w4;
            }
            w4 = *(void*)(x3 + 4);
            if (w4 == 0) {
                stack_48 = x3;
                stack_38 = x9;
                sub_2fe490(x3, x1, x2, x3, x4, x5, x6);
                x0 = stack_40;
                x1 = stack_78;
                x2 = stack_80;
                x3 = stack_48;
                x6 = stack_30;
                w7 = stack_88;
                x9 = stack_38;
                x12 = 0x101010101010101;
            }
            w4 = *(void*)(x3 + 4);
            if (w4 == 0) {
                goto label_300718;
            } else {
                x4 = *(void*)(x1 + 0x58);
                x4 = x9 * x4;
                x5 = stack_58;
                x4 += 8;
                *(void*)(x5 + x4) = w7;
                x4 = *(void*)(x1 + 0x58)[0]; x5 = *(void*)(x1 + 0x58)[1];
                x4 *= x9;
                x5 = stack_58;
                x4 += 8;
                *(void*)(x5 + x9) = w6;
                w6 = *(void*)(x3 + 4);
                x6 -= 1;
                *(void*)(x3 + 4) = w6;
                w6 = *(void*)(x3);
                x6 += 1;
                *(void*)(x3) = w6;
                x6 = *(void*)(x2);
                x6 += 1;
                *(void*)(x2) = x6;
                x3 = x4 + x5;
            }
        } else {
            __asm("csel x9, x9, x13, ne");
            __asm("csel x8, x8, x11, ne");
            goto label_300778;
        }
    }
    goto label_300920;
}

