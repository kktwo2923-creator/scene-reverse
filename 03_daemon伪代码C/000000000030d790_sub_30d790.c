// sub_30d790 at 0x30d790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30d790()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30dad8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_30d984:
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x7));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x5;
    }
    *(void*)(x7) = x1;
    x5 = *(void*)(x4 + 16);
    x8 = *(void*)(x6 + 0x68);
    x5 += x8;
    *(void*)(x4 + 16) = x5;
    __asm("dmb st");
    x1 = x7 + 8;
    stack_50 = x1;
    w5 = *(uint64_t*)0x6e5aa0;
    if (((w5 >> 0) & 1) != 0) {
        x2 = x1;
        sub_31d9e0(x6, x2);
        w0 = stack_2d;
        x1 = stack_50;
        x2 = stack_40;
        x3 = stack_48;
        x4 = stack_38;
    } else {
        w5 = *(void*)(x6 + 0x30);
        *(void*)(x6 + 0x34) = w5;
    }
    x5 = *(void*)(x4);
    x5 -= x2;
    *(void*)(x4) = x5;
    if (((x5 >> 63) & 1) != 0) {
label_30da1c:
        sub_30e0f0(x3);
        w0 = stack_2d;
        x1 = stack_50;
        x2 = stack_40;
        x3 = stack_48;
    } else {
        x5 = *(uint64_t*)0x697468;
        x4 = *(void*)(x4 + 8);
        if (x4 != x5) {
            goto label_30da1c;
        }
    }
    *(void*)(x3 + 0xf0) = wzr;
    x4 = *(void*)(x3 + 0x108);
    x5 = x4 - 1;
    *(void*)(x3 + 0x108) = w5;
    if (w4 == 1) {
        w3 = *(void*)(x28 + 0xb1);
        if (((w3 >> 0) & 1) != 0) {
            x3 = -0x522;
            *(void*)(x28 + 16) = x3;
        }
    }
    if (((w0 >> 0) & 1) != 0) {
        x0 = sub_316820(xzr, xzr, xzr);
        if (((w0 >> 0) & 1) != 0) {
            sub_316970(xzr, xzr, xzr);
        }
        x1 = stack_50;
        x2 = stack_40;
    }
    x0 = x1;
    x1 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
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
    x5 = x0 + 8;
    if (x5 > 0x3f8 /* unsigned */) {
        x5 = x0 - 0x379;
        __asm("lsr x6, x5, #0x7");
        if (x6 >= 0xf9 /* unsigned */) {
label_30dac4:
            sub_36bea0(0xf9);
label_30dacc:
            sub_36bea0(0x81);
            goto label_30dad8;
        } else {
            x6 += 0xe60;
            x6 += ((uint64_t)x5 >> 7);
            w5 = *(void*)(x6);
        }
    } else {
        x5 = x0 + 15;
        __asm("lsr x6, x5, #0x3");
        if (x6 >= 0x81 /* unsigned */) {
            goto label_30dacc;
        } else {
            x6 += 0x960;
            x5 = x6 + ((uint64_t)x5 >> 3);
            w5 = *(void*)(x5);
        }
    }
    __asm("ubfx x6, x5, #0x0, #0x8");
    if (x6 >= 0x44 /* unsigned */) {
label_30dabc:
        sub_36bea0(0x44);
        goto label_30dac4;
    }
    x7 += 0xa00;
    w2 = *(void*)(x7 + (x6 << 1));
    stack_2c = wzr;
    x27 = *(void*)(x4);
    w6 = stack_2c;
    x5 = x6 | (x5 << 1);
    __asm("ubfx x6, x5, #0x0, #0x8");
    if (x6 >= 0x88 /* unsigned */) {
label_30dab4:
        sub_36bea0(0x88);
        goto label_30dabc;
    }
    x7 = x4 + 0x30;
    x6 = *(void*)(x7 + (x6 << 3));
    x7 = *(void*)(x6 + 0x38);
    __asm("rbit x8, x7");
    __asm("clz x8, x8");
    if (x8 >= 0x40) {
label_30d8f4:
        x7 = xzr;
    } else {
        w9 = *(void*)(x6 + 0x30);
        x9 = x8 + x9;
        __asm("ubfx x10, x9, #0x0, #0x10");
        w11 = *(void*)(x6 + 0x32);
        if (w10 >= w11 /* unsigned */) {
            goto label_30d8f4;
        } else {
            x10 = x9 + 1;
            if ((w10 & 0x3f) != 0) {
label_30d8bc:
                x8 += 1;
                __asm("lsr x7, x7, x8");
                __asm("ubfx x9, x9, #0x0, #0x10");
                __asm("csel x7, x7, xzr, lo");
                *(void*)(x6 + 0x38) = x7;
                *(void*)(x6 + 0x30) = w10;
                w7 = *(void*)(x6 + 0x60);
                x7 += 1;
                *(void*)(x6 + 0x60) = w7;
                x7 = *(void*)(x6 + 0x68);
                x8 = *(void*)(x6 + 0x18);
                x7 *= x9;
            } else {
                __asm("ubfx x12, x10, #0x0, #0x10");
                if (w12 == w11) {
                    goto label_30d8bc;
                } else {
                    x7 = xzr;
                }
            }
        }
    }
    stack_70 = x1;
    stack_48 = x3;
    stack_38 = x4;
    if (x7 == 0) {
        x0 = sub_30cd00(x4, x5, w2);
        x3 = stack_48;
        x4 = stack_38;
        x6 = x1;
        x7 = x0;
        x0 = x2;
        x1 = stack_70;
        w2 = stack_2e;
    } else {
        x0 = xzr;
    }
    stack_2d = w0;
    w5 = *(void*)(x6 + 0x64);
    stack_40 = x2;
    if (w5 != 0) {
        stack_50 = x7;
        sub_36bf00(x7, x2, x2, x3, x4, x5, x6);
        w0 = stack_2d;
        x1 = stack_70;
        x2 = stack_40;
        x3 = stack_48;
        x4 = stack_38;
        x6 = stack_30;
        x7 = stack_50;
    }
    if (x7 == 0) {
        sub_365130("", 0x29);
        goto label_30dab4;
    }
    goto label_30d984;
}

