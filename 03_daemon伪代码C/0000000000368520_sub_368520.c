// sub_368520 at 0x368520, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_368520()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xf0;
        if (x17 <= x16 /* unsigned */) {
label_368cb0:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
    x0 += 0x38c;
    sub_34a270(x0, xzr, xzr);
    return w0;
    x20 = sp - 0x170;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_178 = w0;
    x0 += 0x38c;
    sub_349f00(x0, xzr, xzr, xzr, 13);
    x5 += 0x538;
    x5 = *(uint64_t*)0x6be538;
    if (x5 == 0) {
        x0 += 0x38c;
        sub_34a270(x0, xzr, xzr);
        return w0;
    } else {
        stack_90 = x5;
        stack_c8 = xzr;
        stack_d0[0] = xzr; stack_d0[1] = xzr;
        x1 = &sub_355dc0;
        stack_148 = x1;
        x1 = sp + 0xc8;
        stack_150[0] = x5; stack_150[1] = x1;
        sub_338140(sp + 0x148);
        w0 = stack_178;
        if (((w0 >> 0) & 1) == 0) {
            x1 = stack_90;
            xzr = x1 + 1;
            x2 = 4;
            __asm("csinc x0, x2, x1, eq");
            sub_356060();
        }
        x0 += 0x37c;
        sub_349f00(x0, xzr, xzr, xzr, 13);
        x5 = &sub_355d50;
        stack_130 = x5;
        x5 = 0x24;
        stack_138 = w5;
        x5 += 0x3d8;
        stack_140 = x5;
        x5 = sp + 0x130;
        sub_3699f0(x0, x1, x2, x3, x4, x5);
        x27 += 0x6d0;
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        x7 = *(uint64_t*)0x6ba6e0;
        x8 = x6 - x7;
        x8 = x6 & ((int64_t)x8 >> 63);
        x5 += (x8 << 3);
        x6 = x7 - x6;
        x7 = stack_90;
        x0 = xzr;
        while (true) {
            if (x0 < x6) {
                x3 = *(void*)(x5 + (x0 << 3));
                x27 = *(void*)(x3);
                x4 = 0x11e8;
                x4 = x3 + x4;
                x8 = 0x11d8;
                x3 += x8;
                x0 += 1;
                xzr = x7 + 1;
                x8 = 4;
                __asm("csinc x9, x8, x7, eq");
                x10 = x9 & 1;
                *(void*)(x4 + (x10 << 3)) = xzr;
                x4 = -0x5555555555555555;
                __asm("umulh x4, x4, x9");
                x10 = x4 & -2;
                x4 = x10 + ((uint64_t)x4 >> 1);
                x4 = x9 - x4;
                x3 += (x4 << 2);
                *(void*)(x3) = wzr;
                continue;
            } else {
                break;
            }
            break;
        }
        x3 = *(void*)(x28 + 0x30);
        x4 = *(void*)(x3 + 0x108);
        x4 += 1;
        *(void*)(x3 + 0x108) = w4;
        x3 = *(void*)(x28 + 0x30);
        stack_c0 = x3;
        *(uint64_t*)0x6bd540 = x7;
        w0 = stack_178;
        if (((w0 >> 0) & 1) != 0) {
            x0 += 0x3e0;
            sub_3699f0(x0);
            w0 = stack_178;
            x3 = stack_c0;
            x7 = stack_90;
        } else {
            xzr = x7 + 1;
            x4 = 4;
            __asm("csinc x4, x4, x7, eq");
            x5 += 0x538;
            *(uint64_t*)0x6bd538 = x4;
        }
        if (((w0 >> 0) & 1) == 0) {
            w2 = *(uint64_t*)0x6bd530;
            if (((w2 >> 0) & 1) != 0) {
                w0 = sub_3596d0();
                x2 = x0;
            } else {
                x1 = xzr;
                x2 = xzr;
            }
            stack_48 = x1;
            sub_35c6c0(x1, 0xee6b28, x2);
            sub_3597f0(stack_b8, stack_48, *(uint64_t*)0x6e5630);
            x2 = stack_b8;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x3 = x2 + 0x320;
                *(void*)(x3) = wzr;
            } else {
                x3 -= 1;
                *(void*)(x2 + 0x350) = w3;
            }
            x3 = *(void*)(x2 + 0x108);
            x4 = x3 - 1;
            *(void*)(x2 + 0x108) = w4;
            if (w3 != 1) {
label_3687c4:
                x3 = -0x522;
            } else {
                w3 = *(void*)(x28 + 0xb1);
                if (((w3 >> 0) & 1) == 0) {
                    goto label_3687c4;
                } else {
                    x3 = -0x522;
                    *(void*)(x28 + 16) = x3;
                }
            }
            w0 = stack_178;
            x3 = stack_c0;
            x7 = stack_90;
        }
        if (((w0 >> 0) & 1) == 0) {
            w4 = *(uint64_t*)0x6e5600;
            if (w4 == 1) {
label_3687f0:
                w2 = *(uint64_t*)0x6bd530;
                if (((w2 >> 0) & 1) != 0) {
                    w0 = sub_3596d0();
                    x2 = x1;
                    x1 = x0;
                } else {
                    x1 = xzr;
                    x2 = xzr;
                }
                stack_b0 = x1;
                sub_3599c0(x1, x2);
                x2 = stack_b0;
                w3 = *(void*)(x2 + 0x350);
                if (w3 == 0) {
                    x3 = x2 + 0x320;
                    *(void*)(x3) = wzr;
                } else {
                    x3 -= 1;
                    *(void*)(x2 + 0x350) = w3;
                }
                x3 = *(void*)(x2 + 0x108);
                x4 = x3 - 1;
                *(void*)(x2 + 0x108) = w4;
                if (w3 != 1) {
label_36887c:
                    x3 = -0x522;
                } else {
                    w3 = *(void*)(x28 + 0xb1);
                    if (((w3 >> 0) & 1) == 0) {
                        goto label_36887c;
                    } else {
                        x3 = -0x522;
                        *(void*)(x28 + 16) = x3;
                    }
                }
                w0 = stack_178;
                x3 = stack_c0;
                x7 = stack_90;
            } else {
                if (w4 == 2) {
                    goto label_3687f0;
                }
            }
        }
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
        x0 += 0x37c;
        sub_34a270(x0, xzr, xzr);
        x0 += 0x5a0;
        sub_30b8d0();
        x3 = *(uint64_t*)0x6b8b78;
        stack_110 = x3;
        while (true) {
            if (x3 == 0) {
                break;
            } else {
                x1 = *(void*)(x3 + 0x160);
                w2 = *(uint64_t*)0x6e5aa0;
                if (w2 != 0) {
                    sub_36bbd0(x0, x1, *(void*)(x3 + 0x348));
                    *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
                }
                *(void*)(x3 + 0x348) = x1;
                x3 = *(void*)(x3 + 0x160);
                continue;
            }
            break;
        }
        x1 = *(uint64_t*)0x6bd680;
        while (true) {
            if (x1 == 0) {
                break;
            } else {
                x2 = stack_110;
                w3 = *(uint64_t*)0x6e5aa0;
                if (w3 != 0) {
                    sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x348));
                    *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
                }
                *(void*)(x1 + 0x348) = x2;
                stack_110 = x1;
                x1 = *(void*)(x1 + 0x318);
                continue;
            }
            break;
        }
        x0 += 0x5a0;
        sub_30bda0();
        x1 = &sub_355be0;
        stack_118 = x1;
        x1 = sp + 0x110;
        x2 = stack_90;
        stack_120[0] = x1; stack_120[1] = x2;
        x1 = sp + 0x118;
        sub_3699f0(x0, x1);
        x1 = stack_c8[0]; x2 = stack_c8[1];
        stack_88 = x2;
        x3 = stack_90;
        x0 = x3;
        x4 = xzr;
        x5 = xzr;
        x6 = xzr;
        x7 = xzr;
        while (true) {
            if (x4 >= x2) {
                break;
            } else {
                x8 = *(void*)(x1)[0]; x9 = *(void*)(x1)[1];
                x10 = *(void*)(x1 + 16)[0]; x11 = *(void*)(x1 + 16)[1];
                x12 = *(void*)(x1 + 0x20);
                stack_e0[0] = x8; stack_e0[1] = x9;
                stack_f0[0] = x10; stack_f0[1] = x11;
                stack_100 = x12;
                x8 = stack_e0;
                x27 = *(void*)(x8);
                x8 += 0x198;
                x9 = -0x5555555555555555;
                __asm("umulh x9, x0, x9");
                x10 = x9 & -2;
                x9 = x10 + ((uint64_t)x9 >> 1);
                x9 = x0 - x9;
                x8 += (x9 << 2);
                w8 = *(void*)(x8);
                if (w8 == 0) {
                    stack_160 = x1;
                    sub_35c1e0(stack_100, stack_104, x2, x3, x4, x5, x6, x7);
                    x4 = stack_e8[0]; x5 = stack_e8[1];
                    x8 = stack_f8;
                    w0 = sub_35bf40(stack_108, stack_50, stack_60, stack_58, x4, x5, x0, stack_105);
                    x4 = stack_80;
                    x5 = x2;
                    x6 = x0;
                    x7 = x3;
                    x0 = stack_90;
                    x2 = stack_88;
                    x3 = x1;
                    x1 = stack_160;
                }
                x1 += 0x28;
                x4 += 1;
                continue;
            }
            break;
        }
        w0 = sub_357d10(x6, x3, x5, x7);
        if (x0 == 0) {
label_368aa8:
            sub_3583d0(stack_90);
            sub_3588a0(stack_90);
            x1 = stack_90;
            x2 = x1 & 1;
            stack_78 = x2;
            x2 = 0x130;
            __asm("csel x2, x2, xzr, ne");
            stack_88 = x2;
            x3 = 0x140;
            __asm("csel x3, x3, xzr, ne");
            stack_80 = x3;
            x3 += 0xc20;
            sub_35b360(x3 + x2);
            x1 += 0x100;
            x2 = stack_88;
            sub_35cb00(x1 + x2, stack_90);
            x1 += 0xe80;
            x2 = stack_80;
            sub_35c5d0(x1 + x2, stack_90);
            x1 = &sub_355b60;
            x2 = stack_90;
            stack_68[0] = x1; stack_68[1] = x2;
            x1 = sp + 0x68;
            sub_3699f0(x0, x1);
            w0 = stack_178;
            if (((w0 >> 0) & 1) != 0) {
                x0 += 0x390;
                sub_349f00(x0, xzr, xzr, xzr, 13);
                sub_3582d0();
                w5 = *(uint64_t*)0x6bd531;
                if (((w5 >> 0) & 1) != 0) {
                    *(uint64_t*)0x6bd531 = wzr;
                    w5 = *(uint64_t*)0x6bd560;
                    *(uint64_t*)0x6e610c = w5;
                }
            }
            x5 += 0xc14;
            x6 = stack_78;
            sub_349f00(x5 + (x6 << 2), xzr, xzr, xzr, 13);
            x5 = &sub_355a10;
            x6 = stack_90;
            stack_98[0] = x5; stack_98[1] = x6;
            w5 = stack_178;
            stack_a8 = w5;
            x5 = sp + 0x98;
            sub_3699f0(x0, x1, x2, x3, x4, x5);
            w0 = stack_178;
            if (((w0 >> 0) & 1) != 0) {
                x3 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x3 + 0x108);
                x4 += 1;
                *(void*)(x3 + 0x108) = w4;
                x3 = *(uint64_t*)0x6b96d0;
                x4 = *(uint64_t*)0x6b96e0;
                x5 = *(void*)(x28 + 0x30);
                x1 = xzr;
                while (true) {
                    if (x1 < x4) {
                        x6 = *(void*)(x3 + (x1 << 3));
                        x27 = *(void*)(x6);
                        *(void*)(x6 + 0x1200) = wzr;
                        x27 = x6 + 0x208;
                        x27 += 0x1000;
                        *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
                        x1 += 1;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                x3 = *(void*)(x5 + 0x108);
                x4 = x3 - 1;
                *(void*)(x5 + 0x108) = w4;
                if (w3 == 1) {
                    w3 = *(void*)(x28 + 0xb1);
                    if (((w3 >> 0) & 1) != 0) {
                        x3 = -0x522;
                        *(void*)(x28 + 16) = x3;
                    }
                }
            }
            x0 += 0x38c;
            sub_34a270(x0, 1, xzr);
            w0 = stack_178;
            if (((w0 >> 0) & 1) != 0) {
                x0 += 0x80;
                sub_3562f0();
                x0 += 0x390;
                sub_34a270(x0, xzr, xzr);
            }
            return w0;
        } else {
            x4 = x0 + 0x328;
            x1 &= 1;
            x1 = x4 + (x1 << 4);
            if (x2 >= 2 /* unsigned */) {
                sub_36bea0();
                goto label_368cb0;
            } else {
                *(void*)(x1 + (x2 << 3)) = x3;
                goto label_368aa8;
            }
        }
    }
}

