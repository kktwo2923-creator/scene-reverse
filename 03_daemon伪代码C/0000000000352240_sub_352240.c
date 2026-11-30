// sub_352240 at 0x352240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352240()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = x3;
            sub_369b70(x0, x1, w2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            x3 = stack_20;
            w4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    if (w2 == 0) {
        x0 = -1;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x28 + 0x30);
        x6 = *(void*)(x5 + 0x108);
        x6 += 1;
        *(void*)(x5 + 0x108) = w6;
        x5 = *(void*)(x28 + 0x30);
        __asm("ubfx x6, x3, #0x3, #0x1");
        x7 = *(void*)(x5 + 0x518);
        x8 = x7 + 1;
        *(void*)(x5 + 0x518) = x8;
        if (x7 != 0) {
label_3522ac:
            *(void*)(x5 + 0x518) = x7;
            x7 = *(void*)(x5 + 0x108);
            x8 = x7 - 1;
            *(void*)(x5 + 0x108) = w8;
            if (w7 == 1) {
                w5 = *(void*)(x28 + 0xb1);
                if (((w5 >> 0) & 1) != 0) {
                    x5 = -0x522;
                    *(void*)(x28 + 16) = x5;
                }
            }
            if (x0 == 0) {
                if (((w4 >> 0) & 1) == 0) {
label_352380:
                    x0 = -1;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x2 += 0x61c;
                    w2 = *(uint64_t*)0x6e661c;
                    if (w2 == 0) {
                        x2 = xzr;
                        w3 = *(void*)(x2);
                        x2 = *(void*)(x2 + 4);
                        x4 = 0x7cd0b7fd;
                        w2 = w4 * w2;
                        x2 = x3 ^ x2;
                        sub_351f50(x1, x2);
                        sub_365130("", 14);
label_3523d0:
                        x5 = x1;
                        x1 = x2;
                        x2 = x5;
                        x6 = x3;
                        x3 = x0;
                        x0 = x6;
label_3523e8:
                        stack_60 = x1;
                        stack_58 = x2;
                        stack_80 = x3;
                        stack_48 = x0;
                        x2 = stack_70;
                        w3 = *(void*)(x2);
                        x2 = *(void*)(x2 + 4);
                        x4 = 0x7cd0b7fd;
                        w2 *= w4;
                        x0 = sub_351f50(stack_68, x3 ^ x2);
                        x2 = stack_50;
                        __asm("cset x5, eq");
                        sub_352bb0(stack_80, stack_58, stack_60, sp + 0x50, sp + 0x3c);
                        if (((w3 >> 0) & 1) == 0) {
                            x2 += 0x61c;
                            w2 = *(uint64_t*)0x6e661c;
                            if (w2 != 0) {
label_3525fc:
                                x0 = -1;
                                x1 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                w0 = stack_b8;
                                if (((w0 >> 0) & 1) == 0) {
                                    goto label_3525fc;
                                } else {
                                    x2 = stack_70;
                                    sub_352000(stack_68, *(void*)(x2 + 4));
                                    x0 = stack_68;
                                    x2 = *(void*)(x0 + 0x50)[0]; x3 = *(void*)(x0 + 0x50)[1];
                                    x4 = stack_78;
                                    if (x4 <= x3 /* unsigned */) {
                                        x5 = *(void*)(x0 + 0x60);
                                        x6 = x4 - x5;
                                        x6 = x4 & ((int64_t)x6 >> 63);
                                        x7 = stack_70;
                                        w8 = *(void*)(x7);
                                        x7 = *(void*)(x7 + 4);
                                        x9 = 0x7cd0b7fd;
                                        w7 *= w9;
                                        x3 -= x4;
                                        stack_58 = x3;
                                        x3 = x5 - x4;
                                        x2 += x6;
                                        x0 = sub_351f50(x0, x8 ^ x7, x2, x3);
                                        stack_50 = x0;
                                        x2 = -1;
                                        stack_3c = w2;
                                        x0 = stack_60;
                                        x1 = stack_58;
                                        x2 = stack_80;
                                        while (true) {
                                            stack_60 = x0;
                                            stack_58 = x1;
                                            stack_80 = x2;
                                            x2 = stack_70;
                                            w3 = *(void*)(x2);
                                            x2 = *(void*)(x2 + 4);
                                            x4 = 0x7cd0b7fd;
                                            w2 *= w4;
                                            x0 = sub_351f50(stack_68, x3 ^ x2);
                                            x2 = stack_50;
                                            __asm("cset x5, eq");
                                            sub_352bb0(stack_80, stack_58, stack_60, sp + 0x50, sp + 0x3c);
                                            if (((w3 >> 0) & 1) != 0) {
                                                x3 = x0;
                                                x0 = x2;
                                                x2 = x3;
                                                continue;
                                            } else {
                                                break;
                                            }
                                            break;
                                        }
                                        sub_365130("", 0x1c);
                                    }
                                    sub_36bea0();
label_352688:
                                    sub_36bea0();
label_35268c:
                                    x8 += 1;
label_352690:
                                    if (x8 >= 8) {
                                        goto label_3522ac;
                                    } else {
                                        x9 = x5 + 0x398;
                                        __asm("lsl x10, x8, #0x3");
                                        x10 += (x10 << 1);
                                        x11 = 0xc0;
                                        __asm("csel x12, x11, xzr, ne");
                                        x9 += x12;
                                        x12 = x10 + x9;
                                        w13 = *(void*)(x12 + 8);
                                        if (w2 != w13) {
                                            goto label_35268c;
                                        } else {
                                            x9 = *(void*)(x9 + x10);
                                            if (x3 != x9) {
                                                goto label_35268c;
                                            } else {
                                                x0 = *(void*)(x12 + 12);
                                                x1 = *(void*)(x12 + 16);
                                                *(void*)(x5 + 0x518) = xzr;
                                                x2 = *(void*)(x5 + 0x108);
                                                x3 = x2 - 1;
                                                *(void*)(x5 + 0x108) = w3;
                                                if (w2 == 1) {
                                                    w2 = *(void*)(x28 + 0xb1);
                                                    if (((w2 >> 0) & 1) != 0) {
                                                        x2 = -0x522;
                                                        *(void*)(x28 + 16) = x2;
                                                    }
                                                }
                                                x29 = stack_8;
                                                x30 = stack_0;
                                                return x0;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            x3 = stack_50;
                            x4 = stack_b0;
                            if (x4 >= x3 /* unsigned */) {
                                goto label_3523d0;
                            } else {
                                x2 = *(void*)(x28 + 0x30);
                                x3 = *(void*)(x2 + 0x108);
                                x3 += 1;
                                *(void*)(x2 + 0x108) = w3;
                                x2 = *(void*)(x28 + 0x30);
                                x3 = *(void*)(x2 + 0x518);
                                x5 = x3 + 1;
                                *(void*)(x2 + 0x518) = x5;
                                if (x3 != 0) {
                                    x1 = stack_48;
                                } else {
                                    x3 = x2 + 0x398;
                                    x5 = *(void*)(x28 + 0x30);
                                    x6 = *(void*)(x5 + 0x668);
                                    x7 = 0x5f89e29b87429bd1;
                                    x6 -= x7;
                                    x7 = -0x18fc812e5f4bd725;
                                    x7 ^= x6;
                                    __asm("umulh x8, x6, x7");
                                    x7 = x6 * x7;
                                    x7 ^= x8;
                                    __asm("ubfx x7, x7, #0x1d, #0x3");
                                    __asm("lsl x7, x7, #0x3");
                                    x7 += (x7 << 1);
                                    *(void*)(x5 + 0x668) = x6;
                                    x5 = stack_40;
                                    x5 = 0xc0;
                                    __asm("csel x5, x5, xzr, ne");
                                    x6 = x3 + x5;
                                    x8 = x7 + x6;
                                    x9 = *(void*)(x3 + x5);
                                    x10 = *(void*)(x6 + 8)[0]; x11 = *(void*)(x6 + 8)[1];
                                    *(void*)(x6 + x7) = x9;
                                    *(void*)(x8 + 8)[0] = x10; *(void*)(x8 + 8)[1] = x11;
                                    x7 = stack_3c;
                                    *(void*)(x3 + x5) = x4;
                                    w3 = stack_a8;
                                    *(void*)(x6 + 8)[0] = w3; *(void*)(x6 + 8)[1] = w7;
                                    x1 = stack_48;
                                    *(void*)(x6 + 16) = x1;
                                }
                                x3 = *(void*)(x2 + 0x518);
                                x3 -= 1;
                                *(void*)(x2 + 0x518) = x3;
                                x3 = *(void*)(x2 + 0x108);
                                x4 = x3 - 1;
                                *(void*)(x2 + 0x108) = w4;
                                if (w3 == 1) {
                                    w2 = *(void*)(x28 + 0xb1);
                                    if (((w2 >> 0) & 1) != 0) {
                                        x2 = -0x522;
                                        *(void*)(x28 + 16) = x2;
                                    }
                                }
                                x0 = stack_3c;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    } else {
                        goto label_352380;
                    }
                }
            } else {
                x5 = *(void*)(x1 + 0x50)[0]; x7 = *(void*)(x1 + 0x50)[1];
                w8 = w2;
                if (x8 > x7 /* unsigned */) {
                    goto label_352688;
                } else {
                    stack_a8 = w2;
                    stack_b0 = x3;
                    stack_b8 = w4;
                    stack_40 = x6;
                    stack_78 = x8;
                    stack_70 = x0;
                    stack_68 = x1;
                    x2 = *(void*)(x1 + 0x60);
                    x3 = x8 - x2;
                    x3 = x8 & ((int64_t)x3 >> 63);
                    w4 = *(void*)(x0);
                    x6 = *(void*)(x0 + 4);
                    x9 = 0x7cd0b7fd;
                    w6 *= w9;
                    x4 ^= x6;
                    x6 = x7 - x8;
                    x2 -= x8;
                    stack_60 = x2;
                    x2 = x5 + x3;
                    x0 = sub_351f50(x1, x4, x2, x3, x4, x5, x6);
                    stack_50 = x0;
                    x2 = -1;
                    stack_3c = w2;
                    x1 = stack_60;
                    x2 = stack_58;
                    x3 = stack_80;
                    goto label_3523e8;
                }
            }
        } else {
            x8 = xzr;
            goto label_352690;
        }
    }
}

