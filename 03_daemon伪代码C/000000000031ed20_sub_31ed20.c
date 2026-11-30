// sub_31ed20 at 0x31ed20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ed20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31ef48:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0xd0);
    x4 = *(void*)(x2 + 0x668);
    x5 = 0x5f89e29b87429bd1;
    x4 -= x5;
    x5 = -0x18fc812e5f4bd725;
    x5 ^= x4;
    __asm("umulh x6, x4, x5");
    x5 = x4 * x5;
    *(void*)(x2 + 0x668) = x4;
    x27 += 0xbc8;
    x2 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x5 ^= x6;
    w6 = *(uint64_t*)0x6b9bc0;
    if (w6 == 0) {
label_31ef40:
        sub_333200();
        goto label_31ef48;
    }
    __asm("udiv w7, w5, w6");
    w5 = w7 * w6;
    if (w4 == 0) {
label_31ef3c:
        sub_333200();
        goto label_31ef40;
    }
    __asm("udiv w8, w7, w4");
    w7 = w8 * w4;
    if (x7 >= x4 /* unsigned */) {
label_31ef38:
        sub_36bea0();
        goto label_31ef3c;
    }
    stack_48 = x0;
    stack_30 = x3;
    w2 = *(void*)(x2 + (x7 << 2));
    x1 = xzr;
    x4 = 1;
    while (true) {
label_31edd0:
        stack_20[0] = w1; stack_20[1] = w6;
        stack_28[0] = w5; stack_28[1] = w2;
        if (((w4 >> 0) & 1) == 0) {
            x7 = x1 + 1;
            stack_20 = w7;
            x2 = x5 + x2;
            if (w6 == 0) {
                goto label_31ef34;
            } else {
                __asm("udiv w5, w2, w6");
                w2 = w5 * w6;
                stack_28 = w2;
            }
        } else {
            x4 = xzr;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_31edc8:
    w1 = stack_20[0]; w6 = stack_20[1];
    w5 = stack_28[0]; w2 = stack_28[1];
    goto label_31edd0;
    w2 = stack_20[0]; w5 = stack_20[1];
    if (w5 == w2) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0x9d8;
        x2 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
        w6 = stack_28;
        x7 = x6 & 0x1f;
        __asm("ubfx x6, x6, #0x5, #0x1b");
        x8 = 1;
        __asm("lsl x7, x8, x7");
        if (x5 <= x6 /* unsigned */) {
label_31ef30:
            sub_36bea0();
label_31ef34:
            sub_333200();
            goto label_31ef38;
        } else {
            x2 += (x6 << 2);
            w2 = *(void*)(x2);
            if ((w2 & w7) == 0) {
                goto label_31edc8;
            } else {
                x27 += 0x6d0;
                x2 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                w6 = stack_28;
                if (x6 >= x5 /* unsigned */) {
label_31ef2c:
                    sub_36bea0();
                    goto label_31ef30;
                } else {
                    x2 = *(void*)(x2 + (x6 << 3));
                    if (x3 == x2) {
                        goto label_31edc8;
                    } else {
                        x27 = *(void*)(x0);
                        x27 = *(void*)(x2);
                        x0 += 0x18;
                        x3 = 0x1270;
                        x0 = sub_31e670(x0, x2 + x3, x2, x3, w4);
                        if (x0 != 0) {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x27 += 0x9d8;
                            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                            w4 = stack_28;
                            __asm("sbfx x5, x4, #0x1f, #0x1");
                            x5 = x4 + ((uint64_t)x5 >> 27);
                            __asm("sbfx x6, x5, #0x5, #0x1b");
                            x4 -= (x6 << 5);
                            if (((w4 >> 31) & 1) != 0) {
label_31ef28:
                                sub_3331a0();
                                goto label_31ef2c;
                            } else {
                                __asm("sbfx x5, x5, #0x5, #0x1b");
                                x6 = 1;
                                __asm("lsl x4, x6, x4");
                                if (x3 <= x5 /* unsigned */) {
                                    sub_36bea0();
                                    goto label_31ef28;
                                } else {
                                    x2 += (x5 << 2);
                                    __asm("mvn x3, x4");
                                    w4 = *(uint64_t*)0x6e55b0;
                                    if (((w4 >> 0) & 1) == 0) {
                                        while (true) {
                                            __asm("ldaxr w5, [x2]");
                                            x4 = x5 & x3;
                                            __asm("stlxr w27, w4, [x2]");
                                            if (x27 == 0) break;
                                        }
                                    } else {
                                        __asm("mvn x27, x3");
                                        __asm("ldclral w27, w4, [x2]");
                                    }
                                    x0 = stack_48;
                                    x3 = stack_30;
                                    w4 = stack_1f;
                                    x8 = 1;
                                    goto label_31edc8;
                                }
                            }
                            goto label_31edd0;
                        }
                    }
                }
            }
        }
    }
}

