// sub_30d450 at 0x30d450, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30d450()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30d778:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_30d65c:
    x6 += 0xa00;
    w1 = *(void*)(x6 + (x3 << 1));
    __asm("dmb st");
    w3 = *(uint64_t*)0x6e6aa0;
    if (((w3 >> 0) & 1) != 0) {
        stack_2e = w1;
        sub_31d9e0(x8, x9);
        w1 = stack_2e;
        w2 = stack_2d;
        x4 = stack_48;
        x5 = stack_38;
        x9 = stack_50;
    } else {
        w3 = *(void*)(x8 + 0x30);
        *(void*)(x8 + 0x34) = w3;
    }
    stack_40 = x1;
    x3 = *(void*)(x5);
    x3 -= x1;
    *(void*)(x5) = x3;
    if (((x3 >> 63) & 1) != 0) {
label_30d6d0:
        sub_30e0f0(x4, x9, x1);
        x1 = stack_40;
        w2 = stack_2d;
        x4 = stack_48;
        x9 = stack_50;
    } else {
        x3 = *(uint64_t*)0x697468;
        x5 = *(void*)(x5 + 8);
        if (x5 != x3) {
            goto label_30d6d0;
        }
    }
    *(void*)(x4 + 0xf0) = wzr;
    x3 = *(void*)(x4 + 0x108);
    x5 = x3 - 1;
    *(void*)(x4 + 0x108) = w5;
    if (w3 == 1) {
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
        x9 = stack_50;
    }
    x0 = x9;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x4 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x4 + 0x108);
    x5 += 1;
    *(void*)(x4 + 0x108) = w5;
    x4 = *(void*)(x28 + 0x30);
    x5 = 1;
    *(void*)(x4 + 0xf0) = w5;
    x5 = *(void*)(x4 + 0xd0);
    if (x5 == 0) {
        x5 = *(uint64_t*)0x6e6820;
    } else {
        x5 = *(void*)(x5 + 0x38);
    }
    x6 = x0 + 7;
    __asm("lsr x7, x6, #0x3");
    if (x7 >= 0x81 /* unsigned */) {
label_30d76c:
        sub_36bea0(0x81);
        goto label_30d778;
    }
    x7 += 0x960;
    x6 = x7 + ((uint64_t)x6 >> 3);
    w6 = *(void*)(x6);
    stack_2b = wzr;
    x27 = *(void*)(x5);
    w7 = stack_2b;
    x7 |= (x6 << 1);
    __asm("ubfx x8, x7, #0x0, #0x8");
    if (x8 >= 0x88 /* unsigned */) {
label_30d764:
        sub_36bea0(0x88);
        goto label_30d76c;
    }
    x9 = x5 + 0x30;
    x8 = *(void*)(x9 + (x8 << 3));
    x9 = *(void*)(x8 + 0x38);
    __asm("rbit x10, x9");
    __asm("clz x10, x10");
    if (x10 >= 0x40) {
label_30d56c:
        x9 = xzr;
    } else {
        w11 = *(void*)(x8 + 0x30);
        x11 = x10 + x11;
        __asm("ubfx x12, x11, #0x0, #0x10");
        w13 = *(void*)(x8 + 0x32);
        if (w13 <= w12 /* unsigned */) {
            goto label_30d56c;
        } else {
            x12 = x11 + 1;
            if ((w12 & 0x3f) != 0) {
label_30d534:
                x10 += 1;
                __asm("lsr x9, x9, x10");
                __asm("ubfx x11, x11, #0x0, #0x10");
                __asm("csel x9, x9, xzr, lo");
                *(void*)(x8 + 0x38) = x9;
                *(void*)(x8 + 0x30) = w12;
                w9 = *(void*)(x8 + 0x60);
                x9 += 1;
                *(void*)(x8 + 0x60) = w9;
                x9 = *(void*)(x8 + 0x68);
                x10 = *(void*)(x8 + 0x18);
                x9 *= x11;
            } else {
                __asm("ubfx x14, x12, #0x0, #0x10");
                if (w14 == w13) {
                    goto label_30d534;
                } else {
                    x9 = xzr;
                }
            }
        }
    }
    stack_68 = x0;
    stack_70 = x1;
    stack_48 = x4;
    stack_38 = x5;
    stack_2c = w6;
    if (x9 == 0) {
        x0 = sub_30cd00(x5, x7);
        x4 = stack_48;
        x5 = stack_38;
        w6 = stack_2c;
        x8 = x1;
        x9 = x0;
        x0 = stack_68;
        x1 = stack_70;
    } else {
        x2 = xzr;
    }
    stack_30 = x8;
    stack_2d = w2;
    w7 = *(void*)(x8 + 0x64);
    stack_50 = x9;
    if (w7 != 0) {
        sub_36bf00(x9, x0);
        x0 = stack_68;
        x1 = stack_70;
        w2 = stack_2d;
        x4 = stack_48;
        x5 = stack_38;
        w6 = stack_2c;
        x8 = stack_30;
        x9 = stack_50;
    }
    x7 = x6;
    if (w7 != 1) {
        x0 = sub_30f6a0(x8, x9, x0, x1);
        x4 = stack_38;
        x5 = *(void*)(x4 + 16);
        x5 = x0 + x5;
        *(void*)(x4 + 16) = x5;
        w2 = stack_2d;
        x4 = stack_48;
        x5 = stack_38;
        w6 = stack_2c;
        x8 = stack_30;
        x9 = stack_50;
    } else {
        x3 = *(void*)(x5 + 16);
        x3 += 8;
        *(void*)(x5 + 16) = x3;
    }
    x3 = x6;
    if (x3 >= 0x44 /* unsigned */) {
        sub_36bea0(0x44);
        goto label_30d764;
    }
    goto label_30d65c;
}

