// sub_318a60 at 0x318a60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318a60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_318d24:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            stack_80 = x30;
            stack_8 = x29;
            stack_88 = x0;
            stack_48 = x28;
            x1 = *(void*)(x28 + 0x30);
            x2 = 14;
            *(void*)(x1 + 0x100) = x2;
            w2 = *(uint64_t*)0x6e5aa0;
            if (w2 == 0) {
label_318aa4:
                x2 = "";
                x0 += 0x380;
                sub_30e0a0(x0, x1, x2);
                x1 = stack_48;
                x2 = *(void*)(x1 + 0x30);
                *(void*)(x2 + 0x100) = xzr;
                w3 = *(uint64_t*)0x6e5aa0;
                if (w3 == 0) {
label_318ae0:
                    stack_58 = x0;
                    *(void*)(x2 + 0xf8) = xzr;
                    *(void*)(x0 + 16) = x1;
                    x2 = *(void*)(x28 + 0x30);
                    x3 = *(void*)(x2 + 0x108);
                    x3 += 1;
                    x2 = *(void*)(x28 + 0x30);
                    x1 += 0xdf0;
                    sub_305970(stack_88, x1, x2, w3);
                    while (true) {
                        x0 += 0x58;
                        sub_3651c0(x0, stack_58, 0x1c, 10, xzr);
                        x5 = *(void*)(x28 + 0x30);
                        x6 = *(void*)(x5 + 0x108);
                        x6 += 1;
                        *(void*)(x5 + 0x108) = w6;
                        x5 = *(void*)(x28 + 0x30);
                        x6 = stack_58;
                        *(void*)(x6 + 0x18) = x5;
                        x5 = stack_48;
                        x7 = *(void*)(x5 + 0x30);
                        x7 = *(void*)(x7 + 0xd0);
                        w8 = *(uint64_t*)0x6e5604;
                        if (w8 == 0) {
                            goto label_318d0c;
                        } else {
                            x27 = *(void*)(x7);
                            x2 = *(void*)(x7 + 0x1240);
                            if (x2 == 0) {
                                break;
                            } else {
                                sub_36c7b0(x0, x1, x2, x3, x4, x5, x6, x7);
                                x0 = stack_8;
                                stack_38 = x0;
                                x1 = stack_50;
                                *(void*)(x1 + 0x1248) = x0;
                                x2 = *(void*)(x1 + 0x1240);
                                if (x2 != 3) {
                                    x2 = xzr;
label_318be8:
                                    sub_318fa0(x0, x1, w2);
                                    x0 = &sub_318d40;
                                    stack_60 = x0;
                                    x0 = stack_48;
                                    x1 = stack_50;
                                    stack_68[0] = x0; stack_68[1] = x1;
                                    x0 = sp + 0x60;
                                    sub_3699f0(x0);
                                    sub_36c7b0();
                                    x0 = stack_50;
                                    x0 = stack_8;
                                    stack_30 = x0;
                                    x2 = stack_38;
                                    x2 = x0 - x2;
                                    x0 += 0x960;
                                    sub_320ae0(x0, *(void*)(x0 + 0x1240), x2);
                                    w0 = stack_2f;
                                    if (((w0 >> 0) & 1) == 0) {
label_318c64:
                                        x0 = stack_50;
                                        x1 = *(void*)(x0 + 0x1240);
                                        if (x1 != 2) {
label_318cb0:
                                            *(void*)(x0 + 0x1240) = xzr;
                                            x0 = sub_319040();
                                            if (((w0 >> 0) & 1) == 0) {
                                                continue;
                                            } else {
                                                x0 = stack_58;
                                                x1 = *(void*)(x0 + 0x18);
                                                x2 = *(void*)(x1 + 0x108);
                                                x3 = x2 - 1;
                                                *(void*)(x1 + 0x108) = w3;
                                                if (w2 != 1) {
label_318ce8:
                                                    x1 = xzr;
                                                    sub_3171b0(x0, x1);
                                                    continue;
                                                } else {
                                                    w1 = *(void*)(x28 + 0xb1);
                                                    if (((w1 >> 0) & 1) == 0) {
                                                        goto label_318ce8;
                                                    } else {
                                                        x1 = -0x522;
                                                        *(void*)(x28 + 16) = x1;
                                                        goto label_318ce8;
                                                    }
                                                }
                                            }
                                        } else {
                                            x1 = 0x1230;
                                            x1 = x0 + x1;
                                            w2 = *(uint64_t*)0x6e55b0;
                                            if (((w2 >> 0) & 1) == 0) {
                                                x2 = stack_40;
                                                while (true) {
                                                    __asm("ldaxr x3, [x1]");
                                                    x3 += x2;
                                                    __asm("stlxr w27, x3, [x1]");
                                                    if (x27 == 0) break;
                                                }
                                                goto label_318cb0;
                                            } else {
                                                x2 = stack_40;
                                                __asm("ldaddal x2, x3, [x1]");
                                                x3 += x2;
                                                goto label_318cb0;
                                            }
                                        }
                                    } else {
                                        x3 = stack_50;
                                        x4 = 0x1238;
                                        sub_31a350(x3 + x4, 1, stack_30);
                                        goto label_318c64;
                                    }
                                } else {
                                    x2 = 0x1238;
                                    x2 += x1;
                                    x3 = *(void*)(x2);
                                    __asm("lsr x3, x3, #0x3d");
                                    __asm("ubfx x3, x3, #0x0, #0x8");
                                    if (w3 != 0) {
label_318bd8:
                                        __asm("cset x2, eq");
                                        goto label_318be8;
                                    } else {
                                        x4 = x0 & 0x1fffffffffffffff;
                                        x4 |= 0x2000000000000000;
                                        *(void*)(x2) = x4;
                                        goto label_318bd8;
                                    }
                                }
                            }
                        }
                    }
                    sub_365130("", 0x1c);
label_318d0c:
                    x27 = *(void*)(x7);
                    sub_365130("", 0x26);
                    goto label_318d24;
                } else {
                    sub_36bbc0(x0, x1, x2, *(void*)(x2 + 0xf8));
                    *(void*)(x25) = x3;
                    goto label_318ae0;
                }
            } else {
                sub_36bbc0(x0, x1, *(void*)(x1 + 0xf8));
                *(void*)(x25) = x2;
                goto label_318aa4;
            }
        }
    }
}

