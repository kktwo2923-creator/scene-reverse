// sub_5c8d44 at 0x5c8d44, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c8d44(int64_t x0, int64_t x1, int64_t x2, int64_t x3)
{
    stack_b0[0] = x28; stack_b0[1] = x27;
    stack_c0[0] = x26; stack_c0[1] = x25;
    stack_d0[0] = x24; stack_d0[1] = x23;
    stack_e0[0] = x22; stack_e0[1] = x21;
    stack_f0[0] = x20; stack_f0[1] = x19;
    x20 = x1;
    stack_0 = x3;
    stack_20 = x2;
    w8 = *(uint64_t*)0x6e4cb0;
    stack_30 = x0;
    if (w8 == 0) {
        x0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w8, w8, wzr, gt");
        *(void*)(x19 + 0xcb0) = w8;
label_5c8dc8:
        x0 = xzr;
        w23 = 8;
        stack_14 = wzr;
        stack_8 = xzr;
        stack_28 = x8;
        stack_18 = x20;
        while (true) {
label_5c8e04:
            x8 += 0x208;
            w8 = *(void*)(x8 + (x0 << 2));
            if (w8 == 0) {
                x8 = stack_30;
                *(void*)(x8 + (x0 << 3)) = xzr;
                if (x20 != 0) {
                    *(void*)(x20 + (x0 << 3)) = xzr;
                }
            } else {
                x8 += 0xcc8;
                __asm("lsl x19, x0, #0x3");
                x8 = *(void*)(x8 + (x0 << 3));
                x22 = *(void*)(x8 + 0x400);
                __asm("dmb ish");
                stack_38[0] = x8; stack_38[1] = x0;
                x20 = *(void*)(x8 + 0x408);
                if (x22 > x20 /* unsigned */) {
                    x8 += 0xd48;
                    x24 = *(void*)(x8 + (x0 << 3));
                    x27 = *(uint64_t*)0x6e4cc0;
                    while (true) {
label_5c8e7c:
                        __asm("udiv x8, x20, x27");
                        x8 *= x27;
                        x21 = x27 - x8;
                        __asm("csel x25, x21, x23, lo");
                        sub_5cb2a0(x29 - 8, x24 + x8, x25);
                        if (x21 <= 7 /* unsigned */) {
                            x8 = x29 - 8;
                            sub_5cb2a0(x8 + x25, x24, x23 - x25);
                        }
                    }
                }
label_5c908c:
                __asm("dmb ish");
                x12 = stack_30[0]; x8 = stack_30[1];
                *(void*)(x8 + 0x408) = x20;
                x8 += 0xdc8;
                x20 = stack_18[0]; x11 = stack_18[1];
                x8 = *(void*)(x8 + x19);
                x9 = *(void*)(x11 + x19);
                x10 = x8 - x9;
                __asm("csel x10, xzr, x10, lo");
                *(void*)(x12 + x19) = x10;
                *(void*)(x11 + x19) = x8;
                if (x20 != 0) {
                    x10 += 0xf48;
                    x12 = stack_0;
                    x10 = *(void*)(x10 + x19);
                    x11 = *(void*)(x12 + x19);
                    x11 = x10 - x11;
                    __asm("csel x11, xzr, x11, lo");
                    *(void*)(x20 + x19) = x11;
                    *(void*)(x12 + x19) = x10;
                }
                x0 = stack_40;
                if (x8 > x9 /* unsigned */) {
                    x8 += 0x2c8;
                    *(void*)(x8 + (x0 << 3)) = xzr;
                } else {
                    x19 += 0x2c8;
                    w8 = stack_14;
                    if (w8 == 0) {
                        sub_5cb280(1, sp + 0x48);
                        x8 = stack_50;
                        x0 = stack_40[0]; x9 = stack_40[1];
                        x10 = 0x431bde82d7b634db;
                        __asm("umulh x8, x8, x10");
                        w10 = 0x3e8;
                        x9 *= x10;
                        x8 = x9 + ((uint64_t)x8 >> 18);
                        stack_8 = x8;
                        x8 = *(void*)(x19 + (x0 << 3));
                        if (x8 != 0) {
label_5c9108:
                            x9 = stack_8;
                            x8 = x9 - x8;
                            __asm("lsr x8, x8, #0x3");
                            if (x8 < 0x271 /* unsigned */) {
label_5c913c:
                                w8 = 1;
                                stack_14 = w8;
                            } else {
                                sub_5c8c24();
                                sub_5c5098(stack_40);
                                x0 = stack_40;
                                x8 += 0x208;
                                w8 = *(void*)(x8 + (x0 << 2));
                                if (w8 == 0) {
                                    x8 = stack_8;
                                    w9 = 0x1388;
                                    x8 += x9;
                                    w9 = 1;
                                    stack_14 = w9;
                                    x9 += 0x248;
                                    *(void*)(x9 + (x0 << 3)) = x8;
                                } else {
                                    goto label_5c913c;
                                }
                            }
                        } else {
label_5c919c:
                            w8 = 1;
                            stack_14 = w8;
                            x8 = stack_8;
                            *(void*)(x19 + (x0 << 3)) = x8;
                        }
                    } else {
                        x8 = *(void*)(x19 + (x0 << 3));
                        if (x8 == 0) {
                            goto label_5c919c;
                        } else {
                            goto label_5c9108;
                        }
                    }
                }
            }
        }
    } else {
        if (w8 >= 1) {
            goto label_5c8dc8;
        }
    }
label_5c8d88:
    x20 = stack_f0[0]; x19 = stack_f0[1];
    x22 = stack_e0[0]; x21 = stack_e0[1];
    x24 = stack_d0[0]; x23 = stack_d0[1];
    x26 = stack_c0[0]; x25 = stack_c0[1];
    x28 = stack_b0[0]; x27 = stack_b0[1];
    return x0;
    x8 = stack_28;
    x0 += 1;
    if (x0 != x8) {
        goto label_5c8e04;
    }
    goto label_5c8d88;
label_5c8e54:
    x10 += 0x148;
    x9 = stack_50;
    w23 = 8;
label_5c8e64:
    x8 = *(void*)(x10 + x19);
    x8 += x9;
    *(void*)(x10 + x19) = x8;
label_5c8e70:
    x20 += x21;
    if (x22 > x20 /* unsigned */) {
        goto label_5c8e7c;
    }
    goto label_5c908c;
    w21 = var_2;
    if (w21 >= 8 /* unsigned */) {
        x8 = x22 - x20;
        if (x8 >= x21 /* unsigned */) {
            w8 = var_8;
            if (w8 != 9) {
label_5c902c:
                if (w8 == 2) {
                    if (w21 >= 0x18 /* unsigned */) {
                        x8 = x20 + 8;
                        __asm("udiv x9, x8, x27");
                        x8 = x9 * x27;
                        w9 = 16;
                        x23 = x27 - x8;
                        __asm("csel x25, x23, x9, lo");
                        sub_5cb2a0(sp + 0x48, x24 + x8, x25);
                        if (x23 <= 15 /* unsigned */) {
                            x8 = sp + 0x48;
                            w8 = 16;
                            sub_5cb2a0(x8 + x25, x24, x8 - x25);
                        }
                        goto label_5c8e54;
                    }
                }
            } else {
                if (w21 < 0x18 /* unsigned */) {
                    goto label_5c902c;
                } else {
                    x8 = x20 + 8;
                    __asm("udiv x9, x8, x27");
                    x8 = x9 * x27;
                    x26 = x27 - x8;
                    __asm("csel x25, x26, x23, lo");
                    sub_5cb2a0(x29 - 16, x24 + x8, x25);
                    if (x26 <= 7 /* unsigned */) {
                        x8 = x29 - 16;
                        sub_5cb2a0(x8 + x25, x24, x23 - x25);
                    }
                    x8 = x20 + 16;
                    __asm("udiv x9, x8, x27");
                    x8 = x9 * x27;
                    x26 = x27 - x8;
                    __asm("csel x25, x26, x23, lo");
                    sub_5cb2a0(x29 - 0x18, x24 + x8, x25);
                    if (x26 <= 7 /* unsigned */) {
                        x8 = x29 - 0x18;
                        sub_5cb2a0(x8 + x25, x24, x23 - x25);
                    }
                    x26 = var_18;
                    x8 = x26 - 1;
                    if (x8 <= 7 /* unsigned */) {
                        __asm("lsl x28, x26, #0x3");
                        x8 = x28 + 0x18;
                        if (x8 <= x21 /* unsigned */) {
                            x8 = x20 + 0x18;
                            __asm("udiv x9, x8, x27");
                            x8 = x9 * x27;
                            x23 = x27 - x8;
                            __asm("csel x25, x23, x28, lo");
                            sub_5cb2a0(sp + 0x48, x24 + x8, x25);
                            if (x23 < x28 /* unsigned */) {
                                x8 = sp + 0x48;
                                sub_5cb2a0(x8 + x25, x24, x28 - x25);
                            }
                            w23 = 8;
                            if (x26 >= 2 /* unsigned */) {
                                x11 = stack_40;
                                x8 += 0xfc8;
                                x9 = *(void*)(x8 + (x11 << 3));
                                x8 = stack_50;
                                x9 = x8 - x9;
                                if (x9 >= 0 /* unsigned */) {
                                    x12 += 0xf48;
                                    x10 = *(void*)(x12 + x19);
                                    x9 += x10;
                                    *(void*)(x12 + x19) = x9;
                                }
                                x9 += 0xfc8;
                                *(void*)(x9 + (x11 << 3)) = x8;
                            }
                            x10 += 0xdc8;
                            x9 = var_10;
                            goto label_5c8e64;
                        }
                    }
                }
            }
            goto label_5c8e70;
        }
    }
    goto label_5c908c;
}

