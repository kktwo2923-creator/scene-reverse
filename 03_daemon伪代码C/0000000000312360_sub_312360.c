// sub_312360 at 0x312360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_312694:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_312628:
    x27 = *(void*)(x0);
    x0 += 0x88;
    x1 = 1;
    *(void*)(x0) = w1;
    x0 = *(void*)(x7 + 0x108);
    x1 = x0 - 1;
    *(void*)(x7 + 0x108) = w1;
    if (w0 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    x5 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x5 + 0x108);
    x6 += 1;
    *(void*)(x5 + 0x108) = w6;
    x27 += 0x6d0;
    x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
    stack_80 = x6;
    stack_90 = x5;
    x7 = *(void*)(x28 + 0x30);
    stack_88 = x7;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x8 = xzr;
    while (true) {
        stack_38 = x8;
        stack_48 = x3;
        stack_40 = x4;
        if (x1 >= x6) {
            break;
        } else {
            x9 = *(void*)(x5 + (x1 << 3));
            if (x9 == 0) {
                x8 += 1;
                x10 = x2;
label_3123c8:
                x1 += 1;
                x2 = x10;
                continue;
            } else {
                x10 = *(void*)(x9 + 0x35a8);
                if (x10 == 0) {
                    x8 += 1;
                    x10 = x2;
                    goto label_3123c8;
                } else {
                    *(void*)(x9 + 0x35a8) = xzr;
                    if (x2 == 0) {
                        goto label_3123c8;
                    } else {
                        w9 = *(void*)(x2 + 0x18);
                        x11 = x9;
                        if (x11 > 0x14 /* unsigned */) {
                            goto label_31268c;
                        } else {
                            stack_78 = x1;
                            stack_50 = x10;
                            stack_70 = x2;
                            x12 = x2 + 0x20;
                            x13 = 0x14;
                            x14 = x13 - x11;
                            __asm("ubfiz x9, x9, #0x3, #0x20");
                            x9 += (x9 << 1);
                            x15 = x11 - 0x14;
                            x9 &= ((int64_t)x15 >> 63);
                            w15 = *(void*)(x10 + 0x18);
                            x9 += x12;
                            if (w15 <= w14 /* unsigned */) {
                                x0 += 0x580;
                                sub_3637f0(x0, x9, x14, x10 + 0x20, x13);
                                x1 = stack_70;
                                w5 = *(void*)(x1 + 0x18);
                                x6 = stack_50;
                                w7 = *(void*)(x6 + 0x18);
                                x5 += x7;
                                *(void*)(x1 + 0x18) = w5;
                                *(void*)(x6 + 0x18) = wzr;
                                x5 = x6;
label_312500:
                                w6 = *(void*)(x1 + 0x18);
                                if (w6 == 0x14) {
                                    x0 = stack_a8;
                                    x27 = *(void*)(x0);
                                    sub_30af20();
                                    x2 = stack_40;
                                    x4 = x2 + 1;
                                    x5 = xzr;
                                    x1 = stack_50;
                                } else {
                                    x4 = stack_40;
                                }
                                if (x5 == 0) {
                                    x3 = stack_48;
                                } else {
                                    w6 = *(void*)(x5 + 0x18);
                                    if (w6 == 0) {
                                        stack_58 = x1;
                                        x2 = stack_a8;
                                        x27 = *(void*)(x2);
                                        sub_30af20(x2 + 0x80, x5, x2, x3, x4);
                                        x2 = stack_48;
                                        x3 = x2 + 1;
                                        x1 = stack_58;
                                        x4 = stack_60;
                                    } else {
                                        x3 = stack_48;
                                    }
                                }
                                x0 = stack_a8;
                                x5 = stack_90;
                                x6 = stack_80;
                                x7 = stack_88;
                                x8 = stack_38;
                                x10 = x1;
                                x1 = stack_78;
                                goto label_3123c8;
                            } else {
                                x12 = x15;
                                x15 += x11;
                                if (x12 > 0x14 /* unsigned */) {
                                    goto label_312688;
                                } else {
                                    x15 -= 0x14;
                                    w16 = w15;
                                    if (x16 > x12 /* unsigned */) {
                                        goto label_312680;
                                    } else {
                                        stack_68 = x11;
                                        x5 = x10 + 0x20;
                                        __asm("ubfiz x6, x15, #0x3, #0x20");
                                        x6 += (x6 << 1);
                                        x7 = x16 - 0x14;
                                        x6 &= ((int64_t)x7 >> 63);
                                        x0 += 0x580;
                                        sub_3637f0(x0, x9, x14, x6 + x5, x12 - x16);
                                        x5 = 0x14;
                                        x1 = stack_70;
                                        *(void*)(x1 + 0x18) = w5;
                                        x5 = stack_50;
                                        w6 = *(void*)(x5 + 0x18);
                                        x7 = stack_68;
                                        x6 += x7;
                                        x6 -= 0x14;
                                        *(void*)(x5 + 0x18) = w6;
                                        goto label_312500;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        break;
    }
    if (x2 != 0) {
        x27 = *(void*)(x0);
        sub_30af20(x0, x2);
        x2 = stack_40;
        x4 = x2 + 1;
        x0 = stack_a8;
        x3 = stack_48;
        x7 = stack_88;
        x8 = stack_38;
    }
    if (x4 != 0) {
        x27 = *(void*)(x0);
        x2 = x0 + 8;
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x5, [x2]");
                x5 += x4;
                __asm("stlxr w27, x5, [x2]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal x4, x5, [x2]");
            x5 += x4;
        }
    }
    x2 = x4 + x3;
    x2 += x8;
    x3 = *(uint64_t*)0x6ba6d8;
    if (x3 != x2) {
        sub_365130("", 0x34);
label_312680:
        sub_36bea0(x16);
label_312688:
        sub_36bea0();
label_31268c:
        sub_36bea0();
        goto label_312694;
    }
    goto label_312628;
}

