// sub_30ce50 at 0x30ce50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ce50()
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
    stack_50 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    x4 = 1;
    *(void*)(x3 + 0xf0) = w4;
    x4 = *(void*)(x3 + 0xd0);
    if (x4 == 0) {
        x4 = *(uint64_t*)0x6e5820;
    } else {
        x4 = *(void*)(x4 + 0x38);
    }
    x5 = *(void*)(x4 + 0x20);
    if ((x0 & 7) != 0) {
        if ((x0 & 3) != 0) {
            if (((w0 >> 0) & 1) == 0) {
                x6 = x5 + 1;
                x5 = x6 & -2;
            }
        } else {
            x5 += 3;
            x5 &= -4;
        }
    } else {
        x5 += 7;
        x5 &= -8;
    }
    x6 = x5 + x0;
    if (x6 > 16 /* unsigned */) {
label_30cf40:
        x5 = *(void*)(x4 + 0x58);
        x6 = *(void*)(x5 + 0x38);
        __asm("rbit x7, x6");
        __asm("clz x7, x7");
        if (x7 >= 0x40) {
label_30cfc8:
            x6 = xzr;
        } else {
            w8 = *(void*)(x5 + 0x30);
            x8 = x7 + x8;
            __asm("ubfx x9, x8, #0x0, #0x10");
            w10 = *(void*)(x5 + 0x32);
            if (w10 <= w9 /* unsigned */) {
                goto label_30cfc8;
            } else {
                x9 = x8 + 1;
                if ((w9 & 0x3f) != 0) {
label_30cf90:
                    x7 += 1;
                    __asm("lsr x6, x6, x7");
                    __asm("ubfx x8, x8, #0x0, #0x10");
                    __asm("csel x6, x6, xzr, lo");
                    *(void*)(x5 + 0x38) = x6;
                    *(void*)(x5 + 0x30) = w9;
                    w6 = *(void*)(x5 + 0x60);
                    x6 += 1;
                    *(void*)(x5 + 0x60) = w6;
                    x6 = *(void*)(x5 + 0x68);
                    x7 = *(void*)(x5 + 0x18);
                    x6 *= x8;
                } else {
                    __asm("ubfx x11, x9, #0x0, #0x10");
                    if (w11 == w10) {
                        goto label_30cf90;
                    } else {
                        x6 = xzr;
                    }
                }
            }
        }
        stack_38 = x3;
        stack_30 = x4;
        if (x6 == 0) {
            stack_58 = x0;
            x0 = sub_30cd00(x4, 5);
            x3 = stack_38;
            x4 = stack_30;
            x6 = x0;
            x5 = x1;
            x0 = stack_58;
        } else {
            x2 = xzr;
        }
        *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
        x7 = *(void*)(x4 + 0x20);
        if (x0 < x7 /* unsigned */) {
label_30d01c:
            x1 = x6;
            *(void*)(x4 + 0x18)[0] = x6; *(void*)(x4 + 0x18)[1] = x0;
        } else {
            x7 = *(void*)(x4 + 0x18);
            if (x7 != 0) {
                x1 = x6;
            } else {
                goto label_30d01c;
            }
        }
        stack_40 = x1;
        stack_27 = w2;
        stack_28 = x5;
        __asm("dmb st");
        w6 = *(uint64_t*)0x6e6aa0;
        if (((w6 >> 0) & 1) != 0) {
            x2 = x1;
            sub_31d9e0(x5, x2);
            x1 = stack_40;
            w2 = stack_27;
            x3 = stack_38;
            x4 = stack_30;
            x5 = stack_28;
        } else {
            w6 = *(void*)(x5 + 0x30);
            *(void*)(x5 + 0x34) = w6;
        }
        x6 = *(void*)(x4);
        x7 = *(void*)(x5 + 0x68);
        x6 -= x7;
        *(void*)(x4) = x6;
        if (((x6 >> 63) & 1) != 0) {
label_30d0a0:
            sub_30e0f0(x3, x1, *(void*)(x5 + 0x68));
            x1 = stack_40;
            w2 = stack_27;
            x3 = stack_38;
            x5 = stack_28;
        } else {
            x6 = *(uint64_t*)0x698468;
            x4 = *(void*)(x4 + 8);
            if (x4 != x6) {
                goto label_30d0a0;
            }
        }
        *(void*)(x3 + 0xf0) = wzr;
        x4 = *(void*)(x3 + 0x108);
        x6 = x4 - 1;
        *(void*)(x3 + 0x108) = w6;
        if (w4 == 1) {
            w3 = *(void*)(x28 + 0xb1);
            if (((w3 >> 0) & 1) != 0) {
                x3 = -0x522;
                *(void*)(x28 + 16) = x3;
            }
        }
        if (((w2 >> 0) & 1) != 0) {
            x0 = sub_316820(xzr, xzr, xzr);
            if (((w0 >> 0) & 1) != 0) {
                sub_316970(xzr, xzr, xzr);
            }
            x1 = stack_40;
            x5 = stack_28;
        }
        x2 = *(void*)(x5 + 0x68);
        x0 = x1;
        x1 = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x7 = *(void*)(x4 + 0x18);
        if (x7 == 0) {
            goto label_30cf40;
        } else {
            x0 = x5 + x7;
            *(void*)(x4 + 0x20) = x6;
            x2 = *(void*)(x4 + 0x28);
            x2 += 1;
            *(void*)(x4 + 0x28) = x2;
            *(void*)(x3 + 0xf0) = wzr;
            x2 = *(void*)(x3 + 0x108);
            x4 = x2 - 1;
            *(void*)(x3 + 0x108) = w4;
            if (w2 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

