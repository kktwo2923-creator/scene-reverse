// sub_34e350 at 0x34e350, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34e350()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_34e69c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_34e4a0:
    x0 += 0xd60;
    sub_3281b0(x0, x1, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x3 = x1 - x0;
    x4 = x3 - 1;
    if ((x4 & x3) != 0) {
label_34e688:
        sub_365130("ocate memoryremote address changedprotocol not availableprotocol not supportedaddress already in usenetwork is unreachab...", 0x16);
        goto label_34e69c;
    }
    x2 = x0;
    x4 = *(uint64_t*)0x6e70b8;
    if (w4 != 0) {
        x4 = x0 - x1;
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            x5 += 0xa98;
            while (true) {
                __asm("ldaxr x6, [x5]");
                x6 += x4;
                __asm("stlxr w27, x6, [x5]");
                if (x27 == 0) break;
            }
        } else {
            x5 += 0xa98;
            __asm("ldaddal x4, x6, [x5]");
            x6 += x4;
        }
        sub_313350(x2, x3);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x28;
        stack_48 = x3;
        w4 = *(uint64_t*)0x6be531;
        if (((w4 >> 0) & 1) != 0) {
            stack_60 = x2;
            w4 = *(uint64_t*)0x6be530;
            if (((w4 >> 0) & 1) != 0) {
                sub_3596d0();
                x2 = stack_60;
                x3 = stack_48;
            } else {
                x1 = xzr;
                x0 = xzr;
            }
            if (x1 != 0) {
                x3 = x2;
                sub_3567d0(x0, x1, x3);
                x3 = stack_58;
                w4 = *(void*)(x3 + 0x350);
                if (w4 == 0) {
                    x4 = x3 + 0x320;
                    *(void*)(x4) = wzr;
                } else {
                    x4 -= 1;
                    *(void*)(x3 + 0x350) = w4;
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
                x2 = stack_60;
                x3 = stack_48;
            }
        }
        if (x3 >= 0x8000 /* unsigned */) {
            x3 = *(uint64_t*)0x6d9f78;
            x27 = *(void*)(x3);
            __asm("lsr x4, x2, #0x1a");
            if (x4 >= 0x400000 /* unsigned */) {
label_34e5a4:
                sub_36bea0(0x400000);
label_34e5ac:
                x1 += 1;
                __asm("lsr x3, x3, #0x1");
label_34e5b4:
                if (x3 > 0x800 /* unsigned */) {
                    goto label_34e5ac;
                }
                x3 = stack_68;
                x3 = *(void*)(x3 + 0x30);
                stack_38 = x2;
                x4 = *(void*)(x3 + 0xd0);
                if (x4 == 0) {
label_34e5d8:
                    __asm("ubfx x3, x1, #0x0, #0x8");
                    if (x3 >= 4 /* unsigned */) {
label_34e684:
                        sub_36bea0();
                        goto label_34e688;
                    } else {
                        stack_27 = w1;
                        x1 += 0xd40;
                        x0 = x1 + (x3 << 7);
                        sub_30b8d0(x0);
                        sub_34db90(stack_38, stack_27);
                        sub_30bda0(stack_50);
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    x3 = *(void*)(x3 + 0x100);
                    if (x3 == 0) {
                        __asm("ubfx x3, x1, #0x0, #0x8");
                        x4 = *(void*)(x4 + 0x38);
                        x27 = *(void*)(x4);
                        if (x3 >= 4 /* unsigned */) {
                            sub_36bea0();
                            goto label_34e684;
                        } else {
                            x5 = x4 + 0x8b0;
                            x3 = x5 + (x3 << 4);
                            x5 = *(void*)(x3 + 8);
                            if (x5 >= 0x8000 /* unsigned */) {
                                sub_34ddf0(x4, x1, x2, x3);
                                x0 = stack_48;
                                x2 = stack_38;
                                x3 = stack_70;
                            }
                            x1 = *(void*)(x3);
                            x4 = x2;
                            *(void*)(x2) = x1;
                            *(void*)(x3) = x4;
                            x1 = *(void*)(x3 + 8);
                            x0 += x1;
                            *(void*)(x3 + 8) = x0;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        goto label_34e5d8;
                    }
                }
            } else {
                x3 = *(void*)(x3 + (x4 << 3));
                x27 = *(void*)(x3);
                __asm("lsr x4, x2, #0xa");
                x4 &= 0xfff8;
                x1 = *(void*)(x3 + x4);
                x27 = *(void*)(x1);
                x3 = x1 + 0x63;
                w3 = *(void*)(x3);
                __asm("ubfx x3, x3, #0x0, #0x8");
                if (w3 != 2) {
label_34e594:
                    sub_365130("", 14);
                    goto label_34e5a4;
                } else {
                    w3 = *(uint64_t*)0x6e6600;
                    if (w3 != 0) {
                        stack_30 = x1;
                        x1 = *(void*)(x1 + 0x20);
                        stack_40 = x1;
                        __asm("clz x1, x1");
                        x2 = 0x40;
                        x1 = x2 - x1;
                        x0 += 0x160;
                        sub_30b8d0(x0, x1);
                        x1 = stack_40;
                        x1 = stack_28;
                        __asm("csel x1, x1, xzr, ne");
                        if (x1 >= 0x23 /* unsigned */) {
                            sub_36bea0(0x23);
                            goto label_34e594;
                        } else {
                            x2 += 0x168;
                            sub_3287a0(x2 + (x1 << 4), stack_30);
                            x0 += 0x160;
                            sub_30bda0();
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    } else {
                        goto label_34e4a0;
                    }
                }
            }
        } else {
            x0 = x3;
            x1 = xzr;
            goto label_34e5b4;
        }
    }
}

