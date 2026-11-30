// sub_31b170 at 0x31b170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31b170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31b3e4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x27 += 0x18;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    __asm("asr x4, x1, #0x3f");
    x4 = x1 + ((uint64_t)x4 >> 60);
    __asm("asr x5, x4, #0x4");
    if (x3 <= ((int64_t)x4 >> 4) /* unsigned */) {
label_31b3dc:
        sub_36bea0();
        goto label_31b3e4;
    }
    x2 = *(void*)(x2 + (x5 << 3));
    x3 = *(uint64_t*)0x6d9f78;
    x27 = *(void*)(x3);
    if (x2 >= 0x400000 /* unsigned */) {
label_31b3d4:
        sub_36bea0(0x400000);
        goto label_31b3dc;
    }
    x2 = *(void*)(x3 + (x2 << 3));
    x27 = *(void*)(x2);
    __asm("ubfiz x3, x1, #0x9, #0x4");
    x4 = 0x10800;
    x4 = x2 + x4;
    x5 = 0x400;
    x5 -= ((uint64_t)x3 >> 3);
    x4 += ((uint64_t)x3 >> 3);
    if (x5 < 0x40 /* unsigned */) {
label_31b3cc:
        sub_36bea0(0x40);
        goto label_31b3d4;
    }
    stack_88 = x0;
    stack_58 = x2;
    stack_60 = x3;
    stack_68 = x4;
    w5 = *(uint64_t*)0x6d9ea0;
    stack_34 = w5;
    x1 = xzr;
    while (true) {
        if (x1 >= 0x40) {
            break;
        } else {
            x6 = x4 + x1;
            w6 = *(void*)(x6);
            __asm("ubfx x7, x6, #0x0, #0x8");
            if (w7 == 0) {
label_31b210:
                x1 += 1;
                continue;
            } else {
                stack_50 = x1;
                stack_33 = w6;
                x7 = xzr;
                while (true) {
                    if (x7 >= 8 /* unsigned */) {
                        goto label_31b210;
                    } else {
                        x8 = 1;
                        __asm("lsl x9, x8, x7");
                        x9 = x6 & x9;
                        __asm("ubfx x9, x9, #0x0, #0x8");
                        if (w9 == 0) {
label_31b23c:
                            x7 += 1;
                            continue;
                        } else {
                            x9 = x3 + (x1 << 3);
                            x9 = x7 + x9;
                            if (x9 >= 0x2000 /* unsigned */) {
                                goto label_31b3c4;
                            } else {
                                x9 = *(void*)(x2 + (x9 << 3));
                                x27 = *(void*)(x9);
                                x10 = x9 + 0x63;
                                w10 = *(void*)(x10);
                                __asm("ubfx x10, x10, #0x0, #0x8");
                                if (w10 != 1) {
                                    goto label_31b3b4;
                                } else {
                                    stack_48 = x7;
                                    w10 = *(uint64_t*)0x6e65b3;
                                    if (((w10 >> 0) & 1) != 0) {
label_31b2b4:
                                        stack_40 = x9;
                                        x0 = x9 + 0x78;
                                        sub_30b8d0(x0);
                                        x1 = stack_40;
                                        x2 = *(void*)(x1 + 0x80);
                                        while (true) {
                                            if (x2 == 0) {
                                                break;
                                            } else {
                                                stack_38 = x2;
                                                w5 = *(void*)(x2 + 16);
                                                if (w5 == 2) {
                                                    sub_31b400(x2, x1, stack_88);
                                                    x1 = stack_40;
                                                    x2 = stack_38;
                                                } else {
                                                    if (w5 == 3) {
                                                        x2 += 0x342;
                                                        sub_31d1f0(x2 + 0x18, 8, x2, stack_88, xzr);
                                                        x1 = stack_40;
                                                        x2 = stack_38;
                                                    } else {
                                                        if (w5 == 7) {
                                                            x2 += 0x341;
                                                            sub_31d1f0(x2 + 0x18, 0x18, x2, stack_88, xzr);
                                                            x1 = stack_40;
                                                            x2 = stack_38;
                                                        }
                                                    }
                                                }
                                                x2 = *(void*)(x2);
                                                continue;
                                            }
                                            break;
                                        }
                                        sub_30bda0(stack_70);
                                        x0 = stack_88;
                                        x1 = stack_50;
                                        x2 = stack_58;
                                        x3 = stack_60;
                                        x4 = stack_68;
                                        w5 = stack_34;
                                        w6 = stack_33;
                                        x7 = stack_48;
                                        x8 = 1;
                                        goto label_31b23c;
                                    } else {
                                        w10 = *(void*)(x9 + 0x58);
                                        if (w10 == w5) {
                                            goto label_31b2b4;
                                        } else {
                                            x11 = x5 + 3;
                                            if (w10 != w11) {
                                                goto label_31b3a4;
                                            } else {
                                                goto label_31b2b4;
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_31b3a4:
    sub_365130("", 16);
label_31b3b4:
    sub_365130("un scavenger from another goroutine", 0x2b);
label_31b3c4:
    sub_36bea0(0x2000);
    goto label_31b3cc;
}

