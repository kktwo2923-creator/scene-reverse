// sub_330ac0 at 0x330ac0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330ac0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_330e08:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_330b34:
    x2 = xzr;
    while (true) {
        if (x2 < ((uint64_t)x4 >> 3)) {
            stack_48 = x2;
            sub_31d540(*(void*)(x1 + (x2 << 3)));
            x1 = stack_48;
            x2 = x1 + 1;
            x0 = stack_78;
            x1 = stack_60;
            x4 = stack_50;
            continue;
        } else {
            break;
        }
        break;
    }
    x1 = 0x2550;
    x0 += x1;
    sub_330a50();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x4 = *(void*)(x0 + 0x2550);
    x5 = 0x2560;
    x6 = x0 + x5;
    x4 -= x6;
    __asm("lsr x6, x4, #0x3");
    x1 = x0 + x5;
    if (x6 > 0x200 /* unsigned */) {
label_330dfc:
        sub_36bea0(0x200);
        goto label_330e08;
    }
    stack_78 = x0;
    stack_50 = x4;
    stack_60 = x1;
    *(void*)(x0 + 0x2550) = xzr;
    w5 = *(uint64_t*)0x6e55b3;
    if (((w5 >> 0) & 1) != 0) {
        goto label_330b34;
    } else {
        stack_40 = x6;
        x5 = 0x1258;
        x5 = x0 + x5;
        stack_58 = x5;
        x2 = xzr;
        x3 = xzr;
        while (true) {
            if (x2 >= ((uint64_t)x4 >> 3)) {
                break;
            } else {
                x7 = *(void*)(x1 + (x2 << 3));
                if (x7 < 0x1000 /* unsigned */) {
label_330b7c:
                    x2 += 1;
                    continue;
                } else {
                    stack_30 = x7;
                    x0 = sub_31ded0(x7, x5, x2, x3);
                    if (((w0 >> 0) & 1) == 0) {
                        x0 = sub_363970(stack_30, xzr, xzr);
                        if (x0 != 0) {
                            x4 = *(void*)(x1 + 0x68);
                            x4 -= 16;
                            if (x4 > 0x1f0 /* unsigned */) {
                                x5 = *(void*)(x1 + 0x48);
                                x27 = *(void*)(x5);
                                x4 = x5 + ((uint64_t)x2 >> 3);
label_330c54:
                                x5 = x2 & 7;
                                x6 = 1;
                                __asm("lsl x5, x6, x5");
                                w7 = *(void*)(x4);
                                x7 &= x5;
                                __asm("ubfx x7, x7, #0x0, #0x8");
                                if (w7 == 0) {
                                    w7 = *(uint64_t*)0x6e55b0;
                                    if (((w7 >> 0) & 1) == 0) {
                                        while (true) {
                                            __asm("ldaxrb w8, [x4]");
                                            x7 = x8 | x5;
                                            __asm("stlxrb w27, w7, [x4]");
                                            if (x27 == 0) break;
                                        }
                                    } else {
                                        __asm("ldsetalb w5, w7, [x4]");
                                    }
                                    x4 = *(void*)(x1 + 0x18);
                                    x5 = *(uint64_t*)0x6d8f78;
                                    x27 = *(void*)(x5);
                                    __asm("lsr x7, x4, #0x1a");
                                    if (x7 >= 0x400000 /* unsigned */) {
                                        goto label_330dec;
                                    } else {
                                        x5 = *(void*)(x5 + (x7 << 3));
                                        x27 = *(void*)(x5);
                                        x7 = 0x10400;
                                        x5 += x7;
                                        __asm("ubfx x7, x4, #0x10, #0xa");
                                        w8 = *(void*)(x5 + x7);
                                        __asm("ubfx x4, x4, #0xd, #0x3");
                                        __asm("lsl x4, x6, x4");
                                        x6 = x8 & x4;
                                        x5 += x7;
                                        __asm("ubfx x6, x6, #0x0, #0x8");
                                        if (w6 == 0) {
                                            w6 = *(uint64_t*)0x6e55b0;
                                            if (((w6 >> 0) & 1) == 0) {
                                                while (true) {
                                                    __asm("ldaxrb w7, [x5]");
                                                    x6 = x7 | x4;
                                                    __asm("stlxrb w27, w6, [x5]");
                                                    if (x27 == 0) break;
                                                }
                                            } else {
                                                __asm("ldsetalb w4, w6, [x5]");
                                            }
                                        }
                                        w4 = *(void*)(x1 + 0x62);
                                        if (((w4 >> 0) & 1) == 0) {
                                            x4 = stack_38;
                                            x5 = stack_50;
                                            if (x4 >= ((uint64_t)x5 >> 3) /* unsigned */) {
                                                goto label_330de4;
                                            } else {
                                                x1 = stack_60;
                                                *(void*)(x1 + (x4 << 3)) = x0;
                                                x3 = x4 + 1;
                                                x0 = stack_78;
                                                x2 = stack_48;
                                                x4 = x5;
                                                x5 = stack_58;
                                                x6 = stack_40;
                                                goto label_330b7c;
                                            }
                                        } else {
                                            x4 = stack_78;
                                            x5 = *(void*)(x4 + 0x1a98);
                                            x6 = *(void*)(x1 + 0x68);
                                            x5 += x6;
                                            *(void*)(x4 + 0x1a98) = x5;
                                            x0 = x4;
                                            x1 = stack_60;
                                            x2 = stack_48;
                                            x4 = stack_50;
                                            x5 = stack_58;
                                            x6 = stack_40;
                                            x3 = stack_38;
                                            goto label_330b7c;
                                        }
                                    }
                                } else {
                                    x0 = stack_78;
                                    x1 = stack_60;
                                    x2 = stack_48;
                                    x4 = stack_50;
                                    x5 = stack_58;
                                    x6 = stack_40;
                                    x3 = stack_38;
                                    goto label_330b7c;
                                }
                            } else {
                                __asm("lsr x4, x2, #0x3");
                                x5 = *(void*)(x1 + 0x18);
                                x6 = 0x1f80;
                                x5 += x6;
                                x27 = *(void*)(x5);
                                if (x4 >= 0x3f /* unsigned */) {
                                    goto label_330df4;
                                } else {
                                    x4 = x5 + 0x40;
                                    x4 += ((uint64_t)x2 >> 3);
                                    goto label_330c54;
                                }
                            }
                        } else {
                            x0 = stack_78;
                            x1 = stack_60;
                            x2 = stack_48;
                            x4 = stack_50;
                            x5 = stack_58;
                            x6 = stack_40;
                            x3 = stack_38;
                            goto label_330b7c;
                        }
                    } else {
                        x0 = stack_78;
                        x1 = stack_60;
                        x2 = stack_48;
                        x4 = stack_50;
                        x5 = stack_58;
                        x6 = stack_40;
                        x3 = stack_38;
                        goto label_330b7c;
                    }
                }
            }
        }
        if (x3 > 0x200 /* unsigned */) {
            sub_36bea0(0x200);
label_330de4:
            sub_36bea0(stack_40);
label_330dec:
            sub_36bea0(0x400000);
label_330df4:
            sub_36bea0(0x3f);
            goto label_330dfc;
        } else {
            sub_325620(x5, x1, x3, 0x200);
            x4 = stack_78;
            x5 = 0x2550;
            sub_330a50(x4 + x5);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

