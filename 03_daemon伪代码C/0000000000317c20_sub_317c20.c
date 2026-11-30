// sub_317c20 at 0x317c20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_317c20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x160;
        if (x17 <= x16 /* unsigned */) {
label_31869c:
            stack_10[0] = x1; stack_10[1] = x2;
            stack_20 = x3;
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            x1 = stack_10[0]; x2 = stack_10[1];
            x3 = stack_20;
            continue;
        }
    }
label_3182f4:
    x3 = x0 + 0x30;
    x4 = sp + 0x2e;
    *(void*)(x4 + x1) = w3;
    x3 = x4 + x1;
    x4 = 0x18;
    sub_3508e0(sp + 0x88, x3, x4 - x1);
    x3 = *(uint64_t*)0x6bcbb8;
    x4 = sp + 0x128;
    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
    *(void*)(x4 + 16) = xzr;
    x5 = *(uint64_t*)0x6bcbc0;
    stack_128 = x5;
    x5 = *(uint64_t*)0x6bcbc8;
    stack_130 = x5;
    x5 = *(uint64_t*)0x6bcbd0;
    stack_138 = x5;
    x0 = xzr;
    while (true) {
        if (x0 < 3) {
            stack_d0 = x0;
            x4 = *(void*)(x4 + (x0 << 3));
            stack_c0 = x4;
            x1 = 0x18;
            w0 = sub_319900(sp + 0x2e, x1, x1, x4 - x3);
            sub_3508e0(sp + 0x68, x0, x1);
            x4 = stack_d0;
            x0 = x4 + 1;
            x4 = sp + 0x128;
            x3 = stack_c0;
            continue;
        } else {
            break;
        }
        break;
    }
    x4 += 0xa20;
    x4 = *(uint64_t*)0x6e7a20;
    x5 += 0xa28;
    x5 = *(uint64_t*)0x6e7a28;
    x6 += 0xa30;
    x6 = *(uint64_t*)0x6e7a30;
    x5 += x6;
    x6 += 0xa38;
    x6 = *(uint64_t*)0x6e7a38;
    x7 = sp + 0x100;
    *(void*)(x7)[0] = xzr; *(void*)(x7)[1] = xzr;
    *(void*)(x7 + 16)[0] = xzr; *(void*)(x7 + 16)[1] = xzr;
    *(void*)(x7 + 0x20) = xzr;
    x8 = *(uint64_t*)0x6bcbac;
    x27 += 0xbb8;
    x9 = *(void*)(x27)[0]; x10 = *(void*)(x27)[1];
    x9 = x10 - x9;
    x8 = x9 * x8;
    stack_100[0] = x8; stack_100[1] = x4;
    stack_110[0] = x5; stack_110[1] = x6;
    x4 = *(uint64_t*)0x6bcbac;
    x27 += 0xbc8;
    x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
    x5 = x6 - x5;
    x4 = x5 * x4;
    stack_120 = x4;
    x0 = xzr;
    while (true) {
        if (x0 < 5) {
            stack_c8 = x0;
            x1 = 0x18;
            w0 = sub_319900(sp + 0x2e, x1, x1, *(void*)(x7 + (x0 << 3)));
            sub_3508e0(sp + 0x48, x0, x1);
            x4 = stack_c8;
            x0 = x4 + 1;
            x7 = sp + 0x100;
            continue;
        } else {
            break;
        }
        break;
    }
    x1 += 0x9e0;
    x1 = *(uint64_t*)0x6e79e0;
    x1 += 0x9f0;
    x1 = *(uint64_t*)0x6e79f0;
    x1 = *(uint64_t*)0x6e70cc;
    if (w1 > 1) {
        sub_31f7f0();
    }
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x117);
    x3 = x2 - 1;
    __asm("ubfx x2, x2, #0x0, #0x8");
    *(void*)(x1 + 0x117) = w3;
    if (w2 == 1) {
        x0 += 0x810;
        sub_30bda0();
    }
label_3184dc:
    x1 = *(uint64_t*)0x6e7118;
    if (w1 > 0) {
        sub_315600();
        x0 += 0x450;
        x0 = *(uint64_t*)0x6bc450;
        x27 += 0x6d0;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        x2 = xzr;
        while (true) {
            if (x2 < x1) {
                x3 = *(void*)(x0 + (x2 << 3));
                x27 = *(void*)(x3);
                x2 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
    }
    x0 += 0x320;
    sub_30b8d0();
    x27 += 0x340;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_d8 = x2;
    stack_160 = x1;
    x27 += 0x348;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        sub_36bbc0(x0, x1, x2, *(uint64_t*)0x6bb340);
        *(void*)(x25) = x3;
    }
    *(uint64_t*)0x6bb340 = xzr;
    x0 += 0x320;
    sub_30bda0();
    x1 = stack_160;
    x0 = xzr;
    while (true) {
        x2 = stack_d8;
        if (x0 < x2) {
            stack_e0 = x0;
            stack_170 = x1;
            sub_303d60(*(void*)(x1));
            x1 = stack_170;
            x1 += 16;
            x2 = stack_e0;
            x0 = x2 + 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 += 0x960;
    w0 = sub_320db0();
    x1 = 0x40000000;
    if (x0 > x1 /* unsigned */) {
        x0 += 0x80;
        sub_3699f0(x0);
    }
    x0 += 0x37c;
    sub_34a270(x0, xzr, xzr);
    x0 += 0x380;
    sub_34a270(x0, xzr, xzr);
    x3 = stack_158;
    x4 = *(void*)(x3 + 0x108);
    x5 = x4 - 1;
    *(void*)(x3 + 0x108) = w5;
    if (w4 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    return w0;
    x20 = sp - 0x1e0;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_f8 = x3;
    stack_f0 = x2;
    stack_e8 = x1;
    stack_47 = w0;
    x4 = 2;
    x5 += 0x600;
    *(uint64_t*)0x6e5600 = w4;
    w4 = *(uint64_t*)0x6e5600;
    if (w4 != 1) {
        __asm("cset x4, eq");
    } else {
        x4 = 1;
    }
    x0 += 0x9c8;
    x0 = *(uint64_t*)0x6e69c8;
    sub_36c7b0(x0, x1, x2, x3, w4);
    x0 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x0 + 0x108);
    x1 += 1;
    x2 = stack_8;
    stack_b8 = x2;
    *(void*)(x0 + 0x108) = w1;
    x0 = *(void*)(x28 + 0x30);
    x1 = 5;
    *(void*)(x0 + 0x100) = x1;
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0(x0, x1, x2, *(void*)(x0 + 0xf8));
        *(void*)(x25) = x3;
    }
    stack_158 = x0;
    x3 = "gcing";
    *(void*)(x0 + 0xf8) = x3;
    x3 = 2;
    x0 = *(void*)(x0 + 0xb8);
    sub_339430(x0, 2, 4, w3);
    x3 = &sub_318860;
    x4 = stack_b8;
    stack_140[0] = x3; stack_140[1] = x4;
    x3 = sp + 0x140;
    sub_3699f0(x0, x1, x2, x3);
    stack_2d = wzr;
    x3 = &sub_318790;
    x4 = sp + 0x2d;
    stack_1c8[0] = x3; stack_1c8[1] = x4;
    x3 = sp + 0x1c8;
    sub_3699f0(x0, x1, x2, x3);
    x3 = stack_158;
    *(void*)(x3 + 0x122) = wzr;
    sub_339050(stack_168, 4, 2);
    w3 = *(uint64_t*)0x6bd530;
    if (((w3 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_359b00(x0);
        x2 = stack_150;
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
        if (w3 == 1) {
            w2 = *(void*)(x28 + 0xb1);
            if (((w2 >> 0) & 1) != 0) {
                x2 = -0x522;
                *(void*)(x28 + 16) = x2;
            }
        }
    }
    x2 = stack_158;
    *(void*)(x2 + 0x100) = xzr;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbc0(x0, x1, x2, *(void*)(x2 + 0xf8));
        *(void*)(x25) = x3;
    }
    *(void*)(x2 + 0xf8) = xzr;
    w3 = *(uint64_t*)0x6e5600;
    if (w3 != 0) {
label_318688:
        sub_365130("", 0x1d);
        goto label_31869c;
    }
    x0 += 0xa70;
    x0 = *(uint64_t*)0x6e6a70;
    *(uint64_t*)0x6ebbd8 = x0;
    x0 += 0x60;
    sub_3699f0(x0);
    sub_36c7b0();
    x0 = stack_8;
    w0 = sub_3684c0(x0);
    __asm("sxtw x1, w1");
    x2 = 0x3b9aca00;
    x0 *= x2;
    x1 = *(uint64_t*)0x6bbbd8;
    x2 = stack_b0;
    x3 = stack_e8;
    x3 = x2 - x3;
    x1 = x3 + x1;
    x27 += 0xbd0;
    *(void*)(x27)[0] = x2; *(void*)(x27)[1] = x1;
    x1 += 0xbb0;
    *(uint64_t*)0x6eabb0 = x0;
    x1 += 0xbd0;
    *(uint64_t*)0x6ebbd0 = x2;
    w1 = *(uint64_t*)0x6ebbc0;
    x1 &= 0xff;
    x3 = *(uint64_t*)0x6bbbd8;
    x4 += 0xbc0;
    *(void*)(x4 + (x1 << 3)) = x3;
    w1 = *(uint64_t*)0x6ebbc0;
    x1 &= 0xff;
    x3 += 0x3c0;
    *(void*)(x3 + (x1 << 3)) = x0;
    x0 = *(uint64_t*)0x6eabb8;
    x1 = *(uint64_t*)0x6bbbd8;
    x0 += x1;
    *(uint64_t*)0x6eabb8 = x0;
    x0 = stack_f0;
    x0 = x2 - x0;
    x1 = *(uint64_t*)0x6bbbb0;
    x0 = x1 * x0;
    x1 = *(uint64_t*)0x6bbc10;
    x1 += x0;
    *(uint64_t*)0x6bbc10 = x1;
    x1 = *(uint64_t*)0x6bbc18;
    x0 += x1;
    *(uint64_t*)0x6bbc18 = x0;
    x0 += 0xbf8;
    sub_330920(x0, x2, 1);
    x0 = *(uint64_t*)0x6bbc18;
    x1 = *(uint64_t*)0x6bbc08;
    x0 -= x1;
    __asm("scvtf d0, x0");
    x0 = *(uint64_t*)0x6bbc48;
    __asm("scvtf d1, x0");
    __asm("fdiv d0, d0, d1");
    *(uint64_t*)0x6ebbc8 = 0;
    x0 += 0xc30;
    *(uint64_t*)0x6e5c30 = xzr;
    x0 += 0xc38;
    *(uint64_t*)0x6e5c38 = xzr;
    x0 += 0xbf8;
    *(uint64_t*)0x6bdbf8 = xzr;
    w0 = *(uint64_t*)0x6bbb38;
    if (((w0 >> 0) & 1) != 0) {
        w1 = *(uint64_t*)0x6ebbc4;
        x1 += 1;
        *(uint64_t*)0x6ebbc4 = w1;
    }
    x0 += 0xb68;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6ebbc0;
    x1 += 1;
    x0 += 0xb70;
    sub_33e830(x0, w1);
    x0 += 0xb68;
    sub_30bda0();
    x0 += 0xe20;
    sub_322de0();
    x0 += 0xe00;
    sub_319c30(x0, stack_b0);
    while (true) {
label_318028:
        x2 += 0x60c;
        w3 = *(uint64_t*)0x6e660c;
        __asm("ubfx x4, x3, #0x1, #0x1f");
        x5 = x4 + 1;
        x6 = 0xaaaaaaab;
        x5 *= x6;
        __asm("lsr x5, x5, #0x3a");
        __asm("lsl x5, x5, #0x19");
        x5 += (x5 << 1);
        x4 -= x5;
        x4 += 1;
        x4 += x4;
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w27, [x2]");
                if (w27 != w3) {
                    break;
                } else {
                    __asm("stlxr w27, w4, [x2]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x5, eq");
        } else {
            __asm("sxtw x27, w3");
            __asm("casal w27, w4, [x2]");
            __asm("cset x5, eq");
        }
    }
    while (true) {
label_3180a4:
        x2 += 0xbb4;
        w3 = *(uint64_t*)0x6babb4;
        if (((w3 >> 31) & 1) != 0) {
            goto label_318104;
        } else {
            x4 = x3 + 1;
            w5 = *(uint64_t*)0x6e65b0;
            if (((w5 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x2]");
                    if (w27 != w3) {
                        break;
                    } else {
                        __asm("stlxr w27, w4, [x2]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x5, eq");
            } else {
                __asm("sxtw x27, w3");
                __asm("casal w27, w4, [x2]");
                __asm("cset x5, eq");
            }
            if (((w5 >> 0) & 1) == 0) {
                continue;
            } else {
                goto label_3180f8;
            }
            break;
        }
        break;
    }
label_31810c:
    w4 = stack_2d;
    if (((w4 >> 0) & 1) != 0) {
label_31811c:
        if (((w3 >> 31) & 1) == 0) {
label_318668:
            sub_365130("", 0x35);
label_318678:
            sub_365130("", 0x1b);
            goto label_318688;
        }
    } else {
        if (((w3 >> 31) & 1) != 0) {
            goto label_318678;
        } else {
            if (((w4 >> 0) & 1) != 0) {
                goto label_31811c;
            }
        }
    }
    stack_a8 = w3;
    stack_ac = w2;
    w1 = *(uint64_t*)0x6bcae1;
    if (((w1 >> 0) & 1) != 0) {
        x0 += 0x88;
        sub_338140();
    }
    stack_46 = wzr;
    x0 = &sub_318730;
    stack_190 = x0;
    x0 = sp + 0x46;
    x1 = stack_b0;
    stack_198[0] = x0; stack_198[1] = x1;
    w0 = stack_47;
    stack_1a8 = w0;
    x0 = stack_e8;
    stack_1b0 = x0;
    x0 = stack_f0;
    x1 = stack_f8;
    stack_1b8[0] = x0; stack_1b8[1] = x1;
    x0 = sp + 0x190;
    sub_3699f0(x0);
    sub_32e140();
    sub_326050();
    x0 += 0x50;
    sub_3699f0(x0);
    x0 = *(uint64_t*)0x6e70cc;
    if (w0 > 1) {
        x0 += 0xbe0;
        x1 = 0x2a;
        while (true) {
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
            x1 -= 1;
            if (x1 == 0) break;
        }
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    }
    x0 = &sub_3186c0;
    stack_178 = x0;
    x0 = 0x22;
    stack_180 = w0;
    x0 += 0x78;
    stack_188 = x0;
    x0 = sp + 0x178;
    sub_3699f0(x0);
    w0 = stack_a8;
    if (((w0 >> 31) & 1) == 0) {
        __asm("cset x2, eq");
        x0 += 0xbb4;
        sub_323760(x0, stack_ac);
    }
    x1 = *(uint64_t*)0x6e70cc;
    if (w1 > 0) {
        x0 = sp + 0x2e;
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        *(void*)(x0 + 16) = xzr;
        sub_336a30();
        x0 = *(uint64_t*)0x6bcbb8;
        x1 = *(uint64_t*)0x6e6828;
        x0 -= x1;
        x1 = -0x79c842fa5093964a;
        __asm("umulh x0, x1, x0");
        __asm("lsr x0, x0, #0x13");
        x1 = 0x17;
        while (true) {
            if (x0 >= 10 /* unsigned */) {
label_318298:
                x3 = -0x3333333333333333;
                __asm("umulh x3, x3, x0");
                __asm("lsr x3, x3, #0x3");
                x4 = x3 + x3;
                x4 += (x4 << 2);
                x4 = x0 - x4;
                if (x1 >= 0x18 /* unsigned */) {
                    goto label_318664;
                } else {
                    x4 += 0x30;
                    x5 = sp + 0x2e;
                    *(void*)(x5 + x1) = w4;
                    x4 = x1 - 1;
                    if (x1 != 0x15) {
                        x6 = 0x2e;
                    } else {
                        x6 = 0x2e;
                        *(void*)(x5 + x4) = w6;
                        x4 = 0x13;
                    }
                    x0 = x3;
                    x1 = x4;
                    continue;
                }
                break;
            } else {
                if (x1 < 0x14) {
                    goto label_3182ec;
                } else {
                    goto label_318298;
                }
                break;
            }
            break;
        }
    }
    goto label_3184dc;
    if (((w5 >> 0) & 1) == 0) {
        goto label_318028;
    }
    goto label_3180a4;
label_3180f8:
    w2 = *(uint64_t*)0x6d9ea0;
    goto label_31810c;
label_318104:
    w2 = *(uint64_t*)0x6d9ea0;
    goto label_31810c;
label_3182ec:
    if (x1 >= 0x18 /* unsigned */) {
        sub_36bea0();
label_318664:
        sub_36bea0();
        goto label_318668;
    } else {
        goto label_3182f4;
    }
    goto label_3184dc;
}

