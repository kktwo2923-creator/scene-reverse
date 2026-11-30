// sub_310c40 at 0x310c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310c40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3110e4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_310c6c:
    stack_88 = x0;
    x3 += 0x120;
    w2 = *(void*)(x3 + x2);
    __asm("ubfiz x0, x2, #0xd, #0x8");
    sub_3251a0(x0, xzr);
    w2 = *(uint64_t*)0x6bd530;
    if (((w2 >> 0) & 1) != 0) {
        sub_3596d0();
    } else {
        x1 = xzr;
        x0 = xzr;
    }
    if (x1 != 0) {
        sub_359ce0(x0);
        x2 = stack_60;
        w3 = *(void*)(x2 + 0x350);
        if (w3 == 0) {
            x1 = x2 + 0x320;
            *(void*)(x1) = wzr;
        } else {
            x1 = x3 - 1;
            *(void*)(x2 + 0x350) = w1;
        }
        x1 = *(void*)(x2 + 0x108);
        x3 = x1 - 1;
        *(void*)(x2 + 0x108) = w3;
        if (w1 == 1) {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
    }
    stack_18 = wzr;
    stack_1c = wzr;
    w1 = *(uint64_t*)0x6d8ea0;
    stack_20 = w1;
    x2 = stack_88;
    x2 += 8;
    stack_70 = x2;
    __asm("ubfx x1, x1, #0x1, #0x1");
    x1 = 0x28;
    __asm("csel x1, x1, xzr, ne");
    stack_50 = x1;
    x0 = sub_3302e0(x1 + x2);
    if (x0 != 0) {
        x1 = xzr;
label_310d4c:
        stack_48 = x0;
        if (((w1 >> 0) & 1) == 0) {
            w2 = *(uint64_t*)0x6bd530;
            if (((w2 >> 0) & 1) != 0) {
                x0 = sub_3596d0();
                x2 = x0;
                x0 = stack_48;
            } else {
                x1 = xzr;
                x2 = xzr;
            }
            if (x1 != 0) {
                stack_58 = x2;
                sub_359e50(x2);
                x2 = stack_58;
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
                x0 = stack_48;
            }
        }
        w2 = *(void*)(x0 + 0x32);
        x3 = x2;
        w4 = *(void*)(x0 + 0x60);
        if (x4 == x3) {
label_310e30:
            sub_365130("", 0x18);
            while (true) {
label_310e40:
                x3 += 0xbb4;
                w4 = *(uint64_t*)0x6b9bb4;
                if (((w4 >> 31) & 1) != 0) {
                    goto label_310ea0;
                } else {
                    x5 = x4 + 1;
                    w6 = *(uint64_t*)0x6e55b0;
                    if (((w6 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr w27, [x3]");
                            if (w27 != w4) {
                                break;
                            } else {
                                __asm("stlxr w27, w5, [x3]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x6, eq");
                    } else {
                        __asm("sxtw x27, w4");
                        __asm("casal w27, w5, [x3]");
                        __asm("cset x6, eq");
                    }
                    if (((w6 >> 0) & 1) == 0) {
                        continue;
                    } else {
                        goto label_310e94;
                    }
                    break;
                }
                break;
            }
label_310ea8:
            stack_18 = w3;
            __asm("cset x3, eq");
            stack_1c = w3;
            if (((w4 >> 31) & 1) != 0) {
label_31102c:
                w2 = *(uint64_t*)0x6be530;
                if (((w2 >> 0) & 1) != 0) {
                    sub_3596d0();
                } else {
                    x1 = xzr;
                    x0 = xzr;
                }
                stack_28 = x1;
                if (x1 != 0) {
                    sub_359e50(x0);
                    x2 = stack_68;
                    w3 = *(void*)(x2 + 0x350);
                    if (w3 == 0) {
                        x1 = x2 + 0x320;
                        *(void*)(x1) = wzr;
                    } else {
                        x1 = x3 - 1;
                        *(void*)(x2 + 0x350) = w1;
                    }
                    x1 = *(void*)(x2 + 0x108);
                    x3 = x1 - 1;
                    *(void*)(x2 + 0x108) = w3;
                    if (w1 == 1) {
                        w1 = *(void*)(x28 + 0xb1);
                        if (((w1 >> 0) & 1) != 0) {
                            x1 = -0x522;
                            *(void*)(x28 + 16) = x1;
                        }
                    }
                }
                x0 = sub_3111f0(stack_88);
                if (x0 == 0) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x2 = stack_28;
                    __asm("cset x1, ne");
                    goto label_310d4c;
                }
            } else {
                w3 = stack_20;
                __asm("ubfx x3, x3, #0x1, #0x1");
                stack_24 = w3;
                x0 = 0x64;
                while (true) {
                    if (((x0 >> 63) & 1) != 0) {
                        goto label_310f68;
                    } else {
                        stack_30 = x0;
                        x1 = 1;
                        x1 -= x3;
                        x1 = 0x28;
                        __asm("csel x1, x1, xzr, ne");
                        x2 = stack_70;
                        x0 = sub_3302e0(x2 + x1);
                        if (x0 == 0) {
                            goto label_310f50;
                        } else {
                            stack_48 = x0;
                            x0 = sub_323b40(sp + 0x18, x0);
                            stack_40 = x0;
                            if (((w1 >> 0) & 1) == 0) {
                                x4 = stack_30;
                                x0 = x4 - 1;
                                w3 = stack_24;
                                continue;
                            } else {
                                break;
                            }
                        }
                    }
                }
                sub_324040(sp + 0x40, 1);
                x0 += 0xbb4;
                sub_323760(x0, stack_18, stack_1c);
                x0 = stack_48;
                x1 = xzr;
                goto label_310d4c;
            }
        } else {
            w3 = *(void*)(x0 + 0x30);
            x4 = x3;
            if (w4 == w2) {
                goto label_310e30;
            } else {
                x2 = x3 & -0x40;
                __asm("ubfx x1, x2, #0x3, #0xd");
                sub_30f840();
                x0 = stack_48;
                x2 = *(void*)(x0 + 0x38);
                w3 = *(void*)(x0 + 0x30);
                __asm("lsr x2, x2, x3");
                *(void*)(x0 + 0x38) = x2;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        goto label_310e40;
    }
    stack_80 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0);
    __asm("ubfx x2, x2, #0x1, #0x7");
    __asm("sxtb x2, w2");
    if (x2 >= 0x44 /* unsigned */) {
        sub_36bea0(0x44);
        goto label_3110e4;
    }
    goto label_310c6c;
label_310e94:
    w3 = *(uint64_t*)0x6d8ea0;
    goto label_310ea8;
label_310ea0:
    w3 = *(uint64_t*)0x6d8ea0;
    goto label_310ea8;
label_310f50:
    x0 = stack_30;
    w3 = stack_24;
    while (true) {
label_310f68:
        if (((x0 >> 63) & 1) != 0) {
            goto label_311018;
        } else {
            stack_30 = x0;
            x1 = stack_88;
            x1 += 0x58;
            stack_70 = x1;
            x2 = 1;
            x2 -= x3;
            x2 = 0x28;
            __asm("csel x2, x2, xzr, ne");
            x0 = sub_3302e0(x1 + x2);
            if (x0 == 0) {
                goto label_311018;
            } else {
                stack_48 = x0;
                x0 = sub_323b40(sp + 0x18, x0);
                stack_38 = x0;
                if (((w1 >> 0) & 1) == 0) {
label_310f5c:
                    x4 = stack_30;
                    x0 = x4 - 1;
                    w3 = stack_24;
                    continue;
                } else {
                    sub_324040(sp + 0x38, 1);
                    x0 = sub_30f860(stack_38);
                    __asm("ubfx x2, x0, #0x0, #0x10");
                    x1 = stack_38;
                    w3 = *(void*)(x1 + 0x32);
                    if (w3 != w2) {
                        break;
                    } else {
                        x2 = stack_50;
                        x3 = stack_70;
                        sub_3300e0(x2 + x3);
                        goto label_310f5c;
                    }
                }
            }
        }
    }
    *(void*)(x1 + 0x30) = w0;
    x0 += 0xbb4;
    sub_323760(x0, stack_18, stack_1c);
    x0 = stack_48;
    x1 = xzr;
    goto label_310d4c;
label_311018:
    x0 += 0xbb4;
    sub_323760(x0, stack_18, stack_1c);
    goto label_31102c;
}

