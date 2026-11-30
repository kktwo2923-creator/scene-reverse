// sub_326c40 at 0x326c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_326c40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
label_326ff0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_c0 = x30;
    stack_8 = x29;
    stack_d0 = x1;
    x27 = *(void*)(x0);
    while (true) {
        x3 += 0xbb4;
        w6 = *(uint64_t*)0x6b9bb4;
        if (((w6 >> 31) & 1) != 0) {
            goto label_326cc4;
        } else {
            x7 = x6 + 1;
            w8 = *(uint64_t*)0x6e55b0;
            if (((w8 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x3]");
                    if (w27 != w6) {
                        break;
                    } else {
                        __asm("stlxr w27, w7, [x3]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x8, eq");
            } else {
                __asm("sxtw x27, w6");
                __asm("casal w27, w7, [x3]");
                __asm("cset x8, eq");
            }
            if (((w8 >> 0) & 1) == 0) {
                continue;
            } else {
                goto label_326cb8;
            }
            break;
        }
        break;
    }
label_326ccc:
    stack_30 = w3;
    __asm("cset x3, eq");
    stack_34 = w3;
    if (((w6 >> 31) & 1) != 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_c8 = x0;
        stack_f0 = x5;
        stack_d8 = x2;
        stack_d0 = x1;
        x3 = x5;
        x6 = xzr;
        while (true) {
            if (x5 == 0) {
                break;
            } else {
                __asm("lsr x7, x4, #0xd");
                if (x2 <= ((uint64_t)x4 >> 13) /* unsigned */) {
                    goto label_326fe8;
                } else {
                    x7 = *(void*)(x1 + (x7 << 3));
                    x27 = x0 + 0x10000;
                    x8 = *(void*)(x27 + 0x218);
                    x27 = *(void*)(x8);
                    if (x7 >= 0x400000 /* unsigned */) {
                        goto label_326fe0;
                    } else {
                        x7 = *(void*)(x8 + (x7 << 3));
                        x27 = *(void*)(x7);
                        x8 = x4 & 0x1fff;
                        x9 = x7 + 0x10000;
                        x10 = 0x400;
                        x11 = x10 - ((uint64_t)x8 >> 3);
                        x12 = 0x10400;
                        x12 = x7 + x12;
                        x9 += ((uint64_t)x8 >> 3);
                        x12 += ((uint64_t)x8 >> 3);
                        if (x11 > ((uint64_t)x5 >> 3) /* unsigned */) {
                            __asm("lsr x11, x5, #0x3");
                        }
                        stack_88 = x5;
                        stack_68 = x7;
                        stack_80 = x8;
                        stack_50 = x11;
                        stack_a8 = x9;
                        stack_a0 = x12;
                        stack_78 = x4;
                        x13 = xzr;
                        while (true) {
                            if (x11 <= x13) {
                                break;
                            } else {
                                x14 = x9 + x13;
                                w15 = *(void*)(x14);
                                if (x13 >= x11 /* unsigned */) {
                                    goto label_326fdc;
                                } else {
                                    w16 = *(void*)(x12 + x13);
                                    __asm("bic x15, x15, x16");
                                    __asm("ubfx x16, x15, #0x0, #0x8");
                                    if (w16 == 0) {
label_326d98:
                                        x13 += 1;
                                        continue;
                                    } else {
                                        stack_60 = x13;
                                        stack_b0 = x14;
                                        x16 = xzr;
                                        while (true) {
                                            if (x16 >= 8 /* unsigned */) {
                                                break;
                                            } else {
                                                x17 = 1;
                                                __asm("lsl x19, x17, x16");
                                                x19 = x15 & x19;
                                                __asm("ubfx x19, x19, #0x0, #0x8");
                                                if (w19 == 0) {
label_326dd4:
                                                    x16 += 1;
                                                    continue;
                                                } else {
                                                    x19 = x8 + (x13 << 3);
                                                    x19 = x16 + x19;
                                                    if (x19 >= 0x2000 /* unsigned */) {
                                                        goto label_326fd0;
                                                    } else {
                                                        stack_58 = x16;
                                                        stack_2e = w15;
                                                        x0 = sub_323b40(sp + 0x30, *(void*)(x7 + (x19 << 3)), x2, x3, x4, x5, x6);
                                                        stack_40 = x0;
                                                        if (((w1 >> 0) & 1) != 0) {
                                                            x1 = *(void*)(x0 + 0x20);
                                                            x2 = stack_70;
                                                            x1 = x2 + x1;
                                                            sub_30bda0(stack_c8, x1);
                                                            x0 = sub_324040(sp + 0x40, xzr);
                                                            stack_2f = w0;
                                                            sub_30b8d0(stack_c8);
                                                            x1 = stack_b0;
                                                            w2 = *(void*)(x1);
                                                            x3 = stack_60;
                                                            x4 = stack_a0;
                                                            w5 = *(void*)(x4 + x3);
                                                            __asm("bic x15, x2, x5");
                                                            w2 = stack_2f;
                                                            x2 = stack_90;
                                                            x5 = stack_70;
                                                            __asm("csel x6, x2, x5, ne");
                                                        } else {
                                                            x1 = stack_b0;
                                                            x3 = stack_60;
                                                            x4 = stack_a0;
                                                            w15 = stack_2e;
                                                            x6 = stack_70;
                                                        }
                                                        x0 = stack_c8;
                                                        x1 = stack_d0;
                                                        x2 = stack_d8;
                                                        x3 = stack_f0;
                                                        x4 = stack_78;
                                                        x5 = stack_88;
                                                        x7 = stack_68;
                                                        x8 = stack_80;
                                                        x9 = stack_a8;
                                                        x10 = 0x400;
                                                        x11 = stack_50;
                                                        x12 = stack_a0;
                                                        x13 = stack_60;
                                                        x14 = stack_b0;
                                                        x16 = stack_58;
                                                        x17 = 1;
                                                        goto label_326dd4;
                                                    }
                                                }
                                            }
                                        }
                                        goto label_326d98;
                                    }
                                }
                            }
                        }
                        x4 += (x11 << 3);
                        x5 -= (x11 << 3);
                        continue;
                    }
                }
            }
        }
        x0 += 0xbb4;
        sub_323760(x0, stack_30, stack_34, x3, x4, x5, x6);
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            sub_3596d0();
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            stack_38 = x1;
            stack_98 = x0;
            x1 = stack_f0;
            x2 = stack_48;
            x1 -= x2;
            __asm("lsl x1, x1, #0xd");
            sub_30bda0(stack_c8, x1);
            sub_359d60(stack_98, stack_38, stack_88);
            x1 = stack_98;
            w2 = *(void*)(x1 + 0x350);
            if (w2 == 0) {
                x2 = x1 + 0x320;
                *(void*)(x2) = wzr;
            } else {
                x2 -= 1;
                *(void*)(x1 + 0x350) = w2;
            }
            x2 = *(void*)(x1 + 0x108);
            x3 = x2 - 1;
            *(void*)(x1 + 0x108) = w3;
            if (w2 == 1) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
            sub_30b8d0(stack_c8);
        }
        x0 = stack_48;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_326cb8:
    w3 = *(uint64_t*)0x6d8ea0;
    goto label_326ccc;
label_326cc4:
    w3 = *(uint64_t*)0x6d8ea0;
    goto label_326ccc;
label_326fd0:
    sub_36bea0(x19, 0x2000);
label_326fdc:
    sub_36bea0();
label_326fe0:
    sub_36bea0(0x400000);
label_326fe8:
    sub_36bea0();
    goto label_326ff0;
}

