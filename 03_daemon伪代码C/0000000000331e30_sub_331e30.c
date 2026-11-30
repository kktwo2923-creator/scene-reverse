// sub_331e30 at 0x331e30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_331e30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x800;
        if (x17 <= x16 /* unsigned */) {
label_332130:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    return x0;
    x20 = sp - 0x880;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x6 = *(uint64_t*)0x697378;
    wzr = w6 + 1;
    if (wzr == 0) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        return x0;
    } else {
        if (((x0 >> 63) & 1) == 0) {
            if (x0 != 0) {
                x6 = 0xf4240;
                if (x0 >= x6) {
                    x6 = 0x38d7ea4c68000;
                    if (x0 >= x6) {
                        x6 = 0x3b9aca00;
                    } else {
                        x6 = -0x79c842fa5093964a;
                        __asm("umulh x6, x0, x6");
                        __asm("lsr x6, x6, #0x13");
                    }
                } else {
                    x6 = 1;
                }
            } else {
                x6 = xzr;
            }
        } else {
            x6 = -1;
        }
        stack_888 = x0;
        stack_34 = w6;
        x1 = sp + 0x44;
        x7 = 0x20;
        while (true) {
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            x7 -= 1;
            if (x7 == 0) break;
        }
        while (true) {
            x2 = 0x80;
            sub_2f9c40(*(uint64_t*)0x697378, sp + 0x44, x2, x2, 0x80, x6);
            if (x1 == 0) {
                goto label_331f64;
            } else {
                if (x1 != 4) {
                    goto label_33211c;
                } else {
                    x5 = stack_34;
                    if (w5 <= 0) {
                        x6 = x5;
                        continue;
                    } else {
                        break;
                    }
                }
            }
        }
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        return x0;
    }
label_331f64:
    stack_38 = w0;
    stack_858 = xzr;
    stack_860 = wzr;
    x3 = stack_888;
    x1 = xzr;
    x2 = xzr;
    while (true) {
        if (w0 <= w1) {
            break;
        } else {
            __asm("sxtw x4, w1");
            if (x4 >= 0x80 /* unsigned */) {
                goto label_332114;
            } else {
                x5 = sp + 0x44;
                x4 = x5 + (x4 << 4);
                x4 = *(void*)(x4)[0]; x6 = *(void*)(x4)[1];
                x27 = sp + 0x844;
                *(void*)(x27)[0] = x4; *(void*)(x27)[1] = x6;
                w4 = stack_844;
                if (w4 != 0) {
                    stack_40 = w1;
                    stack_854 = w2;
                    x27 = sp + 0x84c;
                    x6 = *(void*)(x27);
                    x7 += 0x7f0;
                    if (x6 != x7) {
                        x6 = 0x2019;
                        x6 = x4 & x6;
                        x4 &= 0x1c;
                        x6 = 0x72;
                        __asm("csel x8, x6, xzr, ne");
                        x9 = x8 + 0x77;
                        __asm("csel x4, x9, x8, ne");
                        if (w4 != 0) {
                            x27 = sp + 0x84c;
                            x8 = *(void*)(x27);
                            __asm("lsr x9, x8, #0x18");
                            __asm("lsl x9, x9, #0x9");
                            x27 = *(void*)(x9);
                            x8 &= 0xffffff;
                            x10 = x9 + 16;
                            x10 = *(void*)(x10);
                            if (x10 == x8) {
                                stack_870 = x9;
                                w3 = stack_844;
                                __asm("cset x1, eq");
                                sub_330ec0(x9, x1, x8, x3, w4);
                                x0 = sub_3310b0(sp + 0x858, stack_870, stack_3c);
                                x3 = stack_854;
                                x2 = x3 + x0;
                                x0 = stack_38;
                                x1 = stack_40;
                                x3 = stack_888;
                                x5 = sp + 0x44;
                                x6 = 0x72;
                                x7 += 0x7f0;
                            }
                        }
label_331f80:
                        x1 += 1;
                        continue;
                    } else {
                        if (w4 != 1) {
                            goto label_332104;
                        } else {
                            if (x3 != 0) {
                                stack_868 = xzr;
                                x0 = *(uint64_t*)0x6e57f0;
                                stack_8 = w0;
                                x0 = sp + 0x868;
                                stack_10 = x0;
                                x0 = 8;
                                sub_36c540(w0);
                                x0 += 0x614;
                                *(uint64_t*)0x6e6614 = wzr;
                                x0 = stack_38;
                                x1 = stack_40;
                                x2 = stack_854;
                                x3 = stack_888;
                                x5 = sp + 0x44;
                                x7 += 0x7f0;
                            }
                            goto label_331f80;
                        }
                    }
                } else {
                    x7 += 0x7f0;
                    goto label_331f80;
                }
            }
        }
    }
    x0 = stack_858;
    x1 = stack_860;
    return x0;
label_332104:
    sub_365130("", 0x38);
label_332114:
    sub_36bea0(0x80);
label_33211c:
    sub_365130("", 0x17);
    goto label_332130;
}

