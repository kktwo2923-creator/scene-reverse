// sub_327b30 at 0x327b30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327b30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_327e2c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_19 = w3;
            stack_20[0] = x4; stack_20[1] = x5;
            sub_369b70(x0, x1, w2, x30, x4, x5, x6);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            w3 = stack_19;
            x4 = stack_20[0]; x5 = stack_20[1];
            x6 = stack_30;
            continue;
        }
    }
label_327d38:
    x2 = *(void*)(x2 + (x3 << 3));
    x27 = *(void*)(x2);
    x3 = x2 + 0x10000;
    __asm("ubfx x4, x1, #0x10, #0xa");
    __asm("ubfx x1, x1, #0xd, #0x3");
    x3 += x4;
    x5 = 1;
    __asm("lsl x1, x5, x1");
    w5 = *(uint64_t*)0x6e55b0;
    if (((w5 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxrb w6, [x3]");
            x5 = x6 | x1;
            __asm("stlxrb w27, w5, [x3]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldsetalb w1, w5, [x3]");
    }
    x0 = *(void*)(x0 + 0x68);
    x0 -= 16;
    if (x0 <= 0x1f0 /* unsigned */) {
        x0 = 0x10c00;
        x0 = x2 + x0;
        x0 += x4;
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxrb w3, [x0]");
                x2 = x3 | x1;
                __asm("stlxrb w27, w2, [x0]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldsetalb w1, w2, [x0]");
        }
    }
    x0 = stack_58;
    x27 = *(void*)(x0);
    x1 = 0x10160;
    x0 += x1;
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = stack_78;
        while (true) {
            __asm("ldaxr x2, [x0]");
            x2 += x1;
            __asm("stlxr w27, x2, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x1 = stack_78;
        __asm("ldaddal x1, x2, [x0]");
        x2 += x1;
    }
    __asm("dmb st");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    stack_68 = w2;
    stack_70 = x4;
    stack_78 = x5;
    sub_3286a0(x1, x4, x5, w3, x4, x5, x6);
    sub_327270(stack_58, stack_70, stack_78);
    x3 = *(uint64_t*)0x6e60d4;
    if (w3 != 0) {
        x4 = stack_80;
        x2 = stack_78;
        if (x4 == (x2 << 13)) {
label_327bc0:
            x3 = stack_60;
        } else {
label_327bac:
            if (((w0 >> 0) & 1) == 0) {
                goto label_327bc0;
            } else {
                x4 = 1;
                x3 = stack_60;
                *(void*)(x3 + 0x64) = w4;
            }
        }
    } else {
        x2 = stack_78;
        goto label_327bac;
    }
    w4 = stack_68;
    stack_34 = w4;
    if (w4 == 0) {
        w1 = stack_69;
        *(void*)(x3 + 0x62) = w1;
        __asm("lsl x5, x2, #0xd");
        __asm("ubfx x6, x1, #0x1, #0x7");
        if (w6 != 0) {
            __asm("ubfx x6, x1, #0x1, #0x7");
            __asm("sxtb x6, w6");
            if (x6 >= 0x44 /* unsigned */) {
label_327e20:
                sub_36bea0(0x44);
                goto label_327e2c;
            } else {
                x7 += 0xa00;
                w7 = *(void*)(x7 + (x6 << 1));
                *(void*)(x3 + 0x68) = x7;
                x8 = x7 - 16;
                x8 = 0x80;
                __asm("csel x8, x8, xzr, ls");
                if (x7 <= 0x200 /* unsigned */) {
                    if (((w1 >> 0) & 1) == 0) {
                        x8 += ((uint64_t)x5 >> 6);
                    }
                }
                x1 = x5 - x8;
                if (x7 == 0) {
label_327e1c:
                    sub_333200();
                    goto label_327e20;
                } else {
                    __asm("udiv x1, x1, x7");
                    *(void*)(x3 + 0x32) = w1;
                    x1 += 0x8a0;
                    w1 = *(void*)(x1 + (x6 << 2));
                    *(void*)(x3 + 0x5c) = w1;
label_327c74:
                    *(void*)(x3 + 0x30) = wzr;
                    *(void*)(x3 + 0x34) = wzr;
                    x1 = -1;
                    x0 = sub_32a310(*(void*)(x3 + 0x32), x1);
                    x1 = stack_60;
                    *(void*)(x1 + 0x48) = x0;
                    x2 = x1 + 0x58;
                    x1 += 0x63;
                    x0 = sub_32a310(*(void*)(x1 + 0x32), x1, x2);
                    x3 = stack_60;
                    *(void*)(x3 + 0x40) = x0;
                    x1 = *(void*)(x3 + 0x68);
                    w2 = *(void*)(x3 + 0x32);
                    x4 = *(void*)(x3 + 0x18);
                    x1 = x2 * x1;
                    *(void*)(x3 + 0x70) = x1;
                    x0 = stack_58;
                    x27 = *(void*)(x0);
                    x27 = x0 + 0x10000;
                    w1 = *(void*)(x27 + 0x140);
                    x2 = stack_40;
                    *(void*)(x2) = w1;
                    x1 = 1;
                    x2 = stack_38;
                    *(void*)(x2) = w1;
                    x2 = stack_78;
                }
            }
        } else {
            *(void*)(x3 + 0x68) = x5;
            x1 = 1;
            *(void*)(x3 + 0x32) = w1;
            *(void*)(x3 + 0x5c) = wzr;
            goto label_327c74;
        }
    } else {
        *(void*)(x3 + 0x28) = xzr;
        *(void*)(x3 + 0x32) = wzr;
        x5 = x3 + 0x63;
        x6 = 2;
        *(void*)(x5) = w6;
    }
    sub_3271a0(stack_58, *(void*)(x3 + 0x18));
    w0 = stack_34;
    if (w0 == 0) {
        x0 = stack_60;
        x1 = *(void*)(x0 + 0x18);
        x2 = *(uint64_t*)0x6d8f78;
        x27 = *(void*)(x2);
        __asm("lsr x3, x1, #0x1a");
        if (x3 >= 0x400000 /* unsigned */) {
            sub_36bea0(0x400000);
            goto label_327e1c;
        } else {
            goto label_327d38;
        }
    }
    __asm("dmb st");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

