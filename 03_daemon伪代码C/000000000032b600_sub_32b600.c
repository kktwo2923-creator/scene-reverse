// sub_32b600 at 0x32b600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32b600()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x50;
        if (x17 <= x16 /* unsigned */) {
label_32bab0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32b908:
    __asm("lsl x2, x0, #0xd");
    x3 = stack_58;
    x2 += (x3 << 22);
    stack_80 = x2;
    __asm("lsl x2, x1, #0xd");
    x0 = x2 + (x3 << 22);
    x3 += 1;
    __asm("lsl x3, x3, #0x16");
    x26 = sp + 0xb8;
    (*x2)(x0, x3 - x0, stack_b8);
    x0 = sub_32b550(stack_d8, stack_60);
    x1 = x0;
    x0 = stack_80;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_d0 = x30;
    stack_8 = x29;
    stack_d8 = x0;
    stack_e0 = x1;
    x27 = *(void*)(x0);
    x3 = *(uint64_t*)0x6e67d8;
    x4 = *(uint64_t*)0x698470;
    stack_60[0] = x3; stack_60[1] = x4;
    x3 = &sub_32bad0;
    x4 = sp + 0x60;
    stack_b8[0] = x3; stack_b8[1] = x4;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    while (true) {
        if (x2 >= 5) {
            break;
        } else {
            x5 += 0xd80;
            x6 = *(void*)(x5 + (x2 << 3));
            x7 = 1;
            __asm("lsl x8, x7, x6");
            __asm("lsl x3, x3, x6");
            __asm("lsl x9, x2, #0x3");
            x9 += (x9 << 1);
            x10 = x0 + x9;
            x10 = *(void*)(x10 + 16);
            x11 += 0xe00;
            x12 = *(void*)(x11 + (x2 << 3));
            x9 = *(void*)(x0 + x9);
            __asm("csel x6, x8, xzr, lo");
            __asm("csel x3, x3, xzr, lo");
            x8 = x3 + x6;
            if (x10 < x8 /* unsigned */) {
                goto label_32baa8;
            } else {
                if (x3 > x8 /* unsigned */) {
                    goto label_32baa4;
                } else {
                    x8 = x3 - x10;
                    x8 = x3 & ((int64_t)x8 >> 63);
                    x27 = x0 + 0x10000;
                    x10 = *(void*)(x27 + 0x78);
                    x13 = xzr - x6;
                    x14 += 0xdc0;
                    x15 = *(void*)(x14 + (x2 << 3));
                    __asm("lsr x10, x10, x15");
                    x8 = x9 + (x8 << 3);
                    __asm("csel x9, x10, xzr, lo");
                    x10 = x13 & x9;
                    if (x3 != x10) {
                        x9 = xzr;
                    } else {
                        x10 = x6 - 1;
                        x9 = x10 & x9;
                    }
                    stack_40 = x2;
                    stack_70 = x6;
                    stack_30 = x12;
                    stack_58 = x3;
                    stack_b0 = x8;
                    stack_38 = x4;
                    x10 = xzr;
                    x13 = xzr;
                    while (true) {
                        if (x9 >= x6) {
                            goto label_32b9e0;
                        } else {
                            if (/* AboveEq */ flags) {
                                goto label_32baa0;
                            } else {
                                x15 = *(void*)(x8 + (x9 << 3));
                                if (x15 != 0) {
                                    stack_48 = x9;
                                    stack_a8 = x15;
                                    stack_78 = x13;
                                    stack_28 = x10;
                                    x3 = x9 + x3;
                                    stack_50 = x3;
                                    x5 = 1;
                                    __asm("lsl x5, x5, x12");
                                    x2 = *(void*)(x14 + (x2 << 3));
                                    __asm("lsl x3, x3, x2");
                                    x6 = x15 & -0x8000000000000000;
                                    stack_a0 = x6;
                                    x6 = x15 & 0x1fffff;
                                    __asm("csel x5, x5, xzr, lo");
                                    __asm("lsl x1, x5, #0xd");
                                    __asm("csel x0, x3, xzr, lo");
                                    x26 = sp + 0xb8;
                                    (*x4)(x0, x1, x2, x3, stack_b8, x5, x6);
                                    x2 = stack_a0;
                                    x2 = 0x200000;
                                    x3 = stack_98;
                                    __asm("csel x2, x2, x3, ne");
                                    x3 = stack_28;
                                    x4 = x3 + x2;
                                    x1 = stack_e0;
                                    if (x1 <= x4 /* unsigned */) {
                                        goto label_32b99c;
                                    } else {
                                        x0 = stack_a8;
                                        if (((x0 >> 63) & 1) == 0) {
                                            __asm("ubfx x4, x0, #0x15, #0x15");
                                        } else {
                                            x4 = 0x200000;
                                        }
                                        if (x1 <= x4 /* unsigned */) {
                                            break;
                                        } else {
                                            x4 = stack_30;
                                            if (x3 == 0) {
label_32b820:
                                                if (((x0 >> 63) & 1) == 0) {
                                                    __asm("ubfx x2, x0, #0x2a, #0x15");
                                                } else {
                                                    x2 = 0x200000;
                                                }
                                                x3 = stack_48;
                                                x5 = x3 + 1;
                                                __asm("lsl x5, x5, x4");
                                                __asm("csel x5, x5, xzr, lo");
                                                x13 = x5 - x2;
                                                x0 = stack_d8;
                                                x4 = stack_38;
                                                x5 += 0xd80;
                                                x6 = stack_70;
                                                x7 = 1;
                                                x8 = stack_b0;
                                                x9 = x3;
                                                x11 += 0xe00;
                                                x12 = stack_30;
                                                x14 += 0xdc0;
                                                x10 = x2;
                                                x2 = stack_40;
                                                x3 = stack_58;
                                            } else {
                                                x5 = 1;
                                                __asm("lsl x5, x5, x4");
                                                __asm("csel x5, x5, xzr, lo");
                                                if (x5 <= x2 /* unsigned */) {
                                                    x2 = x3 + x5;
                                                    x0 = stack_d8;
                                                    x3 = stack_58;
                                                    x4 = stack_38;
                                                    x5 += 0xd80;
                                                    x6 = stack_70;
                                                    x7 = 1;
                                                    x8 = stack_b0;
                                                    x9 = stack_48;
                                                    x11 += 0xe00;
                                                    x12 = stack_30;
                                                    x14 += 0xdc0;
                                                    x13 = stack_78;
                                                    x10 = x2;
                                                    x2 = stack_40;
                                                } else {
                                                    goto label_32b820;
                                                }
                                            }
label_32b740:
                                            x9 += 1;
                                            continue;
                                        }
                                    }
                                } else {
                                    x10 = xzr;
                                    goto label_32b740;
                                }
                            }
                        }
                    }
                    x5 = stack_40;
                    x2 = x5 + 1;
                    x0 = stack_d8;
                    x3 = stack_50;
                    x4 = stack_a8;
                    continue;
                }
            }
        }
    }
    __asm("lsr x4, x3, #0xd");
    if (x4 >= 0x2000 /* unsigned */) {
label_32b994:
        sub_36bea0(0x2000);
label_32b99c:
        x2 = stack_48;
        x5 = stack_30;
        __asm("lsl x2, x2, x5");
        __asm("csel x2, x2, xzr, lo");
        x3 = stack_78;
        __asm("csel x13, x2, x3, eq");
        x0 = stack_d8;
        x2 = stack_40;
        x3 = stack_58;
        x6 = stack_70;
        x8 = stack_b0;
        x14 += 0xdc0;
        x10 = x4;
        x4 = stack_38;
label_32b9e0:
        if (x1 <= x10 /* unsigned */) {
            stack_78 = x13;
            x2 = *(void*)(x14 + (x2 << 3));
            stack_90 = x2;
            __asm("lsl x2, x3, x2");
            sub_32b550(x0, stack_60, x2);
            x2 = stack_90;
            x2 = stack_88;
            __asm("csel x2, x2, xzr, lo");
            x3 = stack_78;
            x2 += (x3 << 13);
            x1 = x0;
            x0 = x2;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x2 == 0) {
                x1 = *(uint64_t*)0x697470;
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = xzr;
                while (true) {
                    if (x0 >= x6) {
                        break;
                    } else {
                        x2 = *(void*)(x8 + (x0 << 3));
                        if (((x2 >> 63) & 1) == 0) {
                        }
                        x0 += 1;
                        continue;
                    }
                    break;
                }
                sub_365130("", 16);
label_32baa0:
                sub_36bea0();
label_32baa4:
                sub_36bea0();
label_32baa8:
                sub_36bea0();
                goto label_32bab0;
            }
        }
    } else {
        stack_58 = x3;
        x5 = x0 + 0x78;
        x4 = *(void*)(x5 + (x4 << 3));
        x27 = *(void*)(x4);
        x3 &= 0x1fff;
        x0 = sub_32d860(x4 + (x3 << 7), x1, xzr);
        xzr = x0 + 1;
        if (xzr == 0) {
            x2 = stack_d8;
            x2 = *(void*)(x2 + 0x60)[0]; x3 = *(void*)(x2 + 0x60)[1];
            x4 = stack_58;
            if (x4 < x3 /* unsigned */) {
                x2 = *(void*)(x2 + (x4 << 3));
                sub_365130("", 16);
            }
            sub_36bea0();
            goto label_32b994;
        } else {
            goto label_32b908;
        }
    }
}

