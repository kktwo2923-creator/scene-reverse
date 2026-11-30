// sub_32e6c0 at 0x32e6c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32e6c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32e8c4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_32e848:
    sub_32efe0(stack_58, stack_60, *(void*)(x6 + 0x2e0), x0, x4, stack_70);
    x6 = stack_38;
    x7 = *(void*)(x6 + 0x108);
    x8 = x7 - 1;
    *(void*)(x6 + 0x108) = w8;
    if (w7 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x5 = *(uint64_t*)0x6e6104;
    if (w5 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x2 > 6) {
label_32e8b0:
            sub_365130("", 0x12);
            goto label_32e8c4;
        } else {
            stack_58 = x0;
            stack_60 = x1;
            stack_70 = x3;
            stack_40 = x28;
            x5 = *(void*)(x28 + 0x30);
            x6 = *(void*)(x5 + 0x108);
            x6 += 1;
            *(void*)(x5 + 0x108) = w6;
            x5 = *(void*)(x28 + 0x30);
            stack_38 = x5;
            x6 = *(uint64_t*)0x6e60f8;
            if (w6 != 0) {
label_32e738:
                x6 = *(void*)(x5 + 0xb8);
                if (x6 == 0) {
label_32e76c:
                    x27 = x5 + 0x2e0;
                    x1 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                    sub_368cd0(x2, x1, x4, *(void*)(x5 + 0x2f0));
                } else {
                    x7 = stack_40;
                    if (x7 == x6) {
                        goto label_32e76c;
                    } else {
                        x27 = x5 + 0x2e0;
                        x5 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                        sub_357610(x6, x2, x5, x3, *(void*)(x5 + 0x2f0));
                    }
                }
label_32e838:
                x6 = stack_38;
                x4 = *(void*)(x6 + 0x2f0);
                if (x0 > x4 /* unsigned */) {
                    sub_36bea0();
label_32e8a8:
                    sub_36bea0();
label_32e8ac:
                    sub_36bea0();
                    goto label_32e8b0;
                } else {
                    goto label_32e848;
                }
            } else {
                x6 = *(void*)(x5 + 0x148);
                if (w6 > 0) {
                    goto label_32e738;
                } else {
                    w6 = *(void*)(x5 + 0x119);
                    if (((w6 >> 0) & 1) == 0) {
                        stack_68 = x2;
                        x6 = *(void*)(x5 + 0xb8);
                        if (x6 == 0) {
label_32e7fc:
                            sub_36bef0();
                            x1 = stack_38;
                            x27 = x1 + 0x2e0;
                            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
                            x1 = stack_68;
                            __asm("cset x5, gt");
                            x1 -= x5;
                            x5 = x0;
                            x0 = sub_32e8e0(x1, x5, x2, x3, *(void*)(x1 + 0x2f0));
                            x5 = x0;
label_32e834:
                            x0 = x5;
                            goto label_32e838;
                        } else {
                            if (x28 == x6) {
                                goto label_32e7fc;
                            } else {
                                x27 = x5 + 0x2e0;
                                x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
                                if (x8 == 0) {
                                    goto label_32e8ac;
                                } else {
                                    x6 = *(void*)(x6 + 0x40);
                                    *(void*)(x7) = x6;
                                    x27 = x5 + 0x2e0;
                                    x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
                                    if (x7 < 1 /* unsigned */) {
                                        goto label_32e8a8;
                                    } else {
                                        x8 = *(void*)(x28 + 0x30);
                                        x8 = *(void*)(x8 + 0xb8);
                                        x5 = *(void*)(x5 + 0x2f0);
                                        x4 = x5 - 1;
                                        x5 = xzr - x4;
                                        __asm("asr x5, x5, #0x3f");
                                        x5 &= 8;
                                        x5 = x6 + x5;
                                        x0 = sub_32e8e0(x2, *(void*)(x8 + 0x60), x5, x7 - 1);
                                        x5 = x0 + 1;
                                        goto label_32e834;
                                    }
                                }
                            }
                        }
                    } else {
                        goto label_32e738;
                    }
                }
            }
        }
    }
}

