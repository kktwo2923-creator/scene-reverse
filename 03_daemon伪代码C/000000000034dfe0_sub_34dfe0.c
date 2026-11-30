// sub_34dfe0 at 0x34dfe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34dfe0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_34e338:
            sub_36d420(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_34e0c4:
    w4 = stack_98;
label_34e0f0:
    x5 = *(void*)(x0 + 0x18);
label_34e15c:
    w6 = *(uint64_t*)0x6be531;
    if (((w6 >> 0) & 1) != 0) {
        stack_78 = x5;
        w6 = *(uint64_t*)0x6be530;
        if (((w6 >> 0) & 1) != 0) {
            sub_3596d0();
            w4 = stack_98;
            x5 = stack_78;
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            sub_356710(x0, x1, x5, x4);
            x4 = stack_70;
            w5 = *(void*)(x4 + 0x350);
            if (w5 == 0) {
                x2 = x4 + 0x320;
                *(void*)(x2) = wzr;
            } else {
                x2 = x5 - 1;
                *(void*)(x4 + 0x350) = w2;
            }
            x2 = *(void*)(x4 + 0x108);
            x3 = x2 - 1;
            *(void*)(x4 + 0x108) = w3;
            if (w2 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
            w4 = stack_98;
            x5 = stack_78;
        }
    }
    x2 = x4;
    x1 = x5 + x2;
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_90 = x30;
    stack_8 = x29;
    x4 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x4);
    if (x28 != x5) {
label_34e324:
        sub_365130("area.vtools/files/persist.vendor.aes_whitebox.encrypttrig\t40000\t43000\t45000\t47000\t48000\ntrig\t30000\t40000\t43000\t45000\t480...", 0x21);
        goto label_34e338;
    }
    x5 = x0 - 1;
    if ((w0 & w5) != 0) {
label_34e314:
        sub_365130("", 0x1b);
        goto label_34e324;
    }
    x5 = *(uint64_t*)0x6e70b8;
    if (w5 != 0) {
        x4 = *(uint64_t*)0x6e6748;
        w5 = w0;
        x5 = x4 + x5;
        x5 -= 1;
        x4 = xzr - x4;
        x4 = x5 & x4;
        w0 = w4;
        x1 += 0xb80;
        w0 = sub_312ca0(x0, x1, "", 0x18);
        if (x0 == 0) {
            sub_365130("", 0x1a);
            goto label_34e15c;
        } else {
            x2 = stack_60;
            x1 = x0 + x2;
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        }
    } else {
        stack_98 = w0;
        if (w0 >= 0x8000 /* unsigned */) {
            __asm("ubfx x1, x0, #0xd, #0x13");
            stack_50 = x1;
            if (x1 != 0) {
                __asm("clz x2, x1");
                x3 = 0x40;
                x2 = x3 - x2;
            } else {
                x2 = xzr;
            }
            x0 += 0x160;
            sub_30b8d0(x0, x1, x2);
            x1 = stack_38;
            if (x1 >= 0x23 /* unsigned */) {
label_34e228:
                sub_36bea0(0x23);
label_34e230:
                x2 += 1;
                __asm("ubfx x0, x0, #0x1, #0x1f");
label_34e238:
                if (w0 > 0x800 /* unsigned */) {
                    goto label_34e230;
                }
                x5 = *(void*)(x4 + 0xd0);
                if (x5 == 0) {
label_34e250:
                    __asm("ubfx x3, x2, #0x0, #0x8");
                    if (x3 >= 4 /* unsigned */) {
label_34e310:
                        sub_36bea0();
                        goto label_34e314;
                    } else {
                        x1 += 0xd40;
                        x0 = x1 + (x3 << 7);
                        sub_30b8d0(x0, x1, w2);
                        w0 = sub_34da20(stack_37);
                        stack_40 = x0;
                        sub_30bda0(stack_58);
                        w1 = stack_98;
                        x0 = stack_40;
label_34e300:
                        x4 = x1;
                        x5 = x0;
                        goto label_34e15c;
                    }
                } else {
                    x4 = *(void*)(x4 + 0x100);
                    if (x4 == 0) {
                        __asm("ubfx x4, x2, #0x0, #0x8");
                        x0 = *(void*)(x5 + 0x38);
                        x27 = *(void*)(x0);
                        if (x4 >= 4 /* unsigned */) {
                            sub_36bea0();
                            goto label_34e310;
                        } else {
                            x5 = x0 + 0x8b0;
                            x4 = x5 + (x4 << 4);
                            x5 = *(void*)(x4);
                            x6 = x5;
                            if (x5 == 0) {
                                sub_34dd00(x0, x2, x2, x3, x4);
                                x2 = stack_80;
                                x5 = *(void*)(x2);
                                w1 = stack_98;
                                x4 = x2;
                                x6 = x5;
                            }
                            w5 = w1;
                            x0 = x6;
                            x6 = *(void*)(x6);
                            *(void*)(x4) = x6;
                            x6 = *(void*)(x4 + 8);
                            x5 = x6 - x5;
                            *(void*)(x4 + 8) = x5;
                            goto label_34e300;
                        }
                    } else {
                        goto label_34e250;
                    }
                }
            } else {
                x2 += 0x168;
                x0 = x2 + (x1 << 4);
                x1 = *(void*)(x0);
                if (x1 != 0) {
                    sub_328700(x0, x1);
                    x0 = stack_68;
                } else {
                    x0 = xzr;
                }
                stack_48 = x0;
                x0 += 0x160;
                sub_30bda0();
                x0 = stack_48;
                if (x0 == 0) {
                    x0 += 0xd60;
                    w0 = sub_327130(x0, stack_50, 1);
                    if (x0 == 0) {
                        sub_365130("", 13);
                        goto label_34e228;
                    } else {
                        w4 = stack_98;
                        x5 = x4;
                        *(void*)(x0 + 0x68) = x5;
                        goto label_34e0f0;
                    }
                } else {
                    goto label_34e0c4;
                }
            }
        } else {
            x1 = x0;
            x2 = xzr;
            goto label_34e238;
        }
    }
}

