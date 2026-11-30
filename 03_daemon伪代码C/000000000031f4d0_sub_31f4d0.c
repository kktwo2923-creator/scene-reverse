// sub_31f4d0 at 0x31f4d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f4d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_31f738:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20[0] = x3; stack_20[1] = x4;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            x3 = stack_20[0]; x4 = stack_20[1];
            continue;
        }
    }
label_31f698:
    stack_88 = x2;
    stack_40 = x6;
    x0 = xzr;
    while (true) {
        if (x0 >= x6) {
            break;
        } else {
            x4 = *(void*)(x2 + (x0 << 3));
            x4 = *(void*)(x4);
            if (x4 != 0) {
                stack_80 = x0;
                stack_38 = x4;
                x0 = sub_31ded0(x4, x3);
                if (((w0 >> 0) & 1) == 0) {
                    x0 = sub_363970(stack_38, xzr, xzr);
                    if (x0 != 0) {
                        sub_31d5d0(x0, xzr, xzr, x1, stack_c0, x2);
                    }
                }
                x0 = stack_80;
                x2 = stack_88;
                x3 = stack_c0;
                x6 = stack_40;
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b0 = x1;
    stack_b8 = w2;
    stack_c0 = x3;
    stack_c8 = x4;
    x5 = xzr;
    x6 = xzr;
    while (true) {
label_31f510:
        if (x5 >= 16) {
            break;
        } else {
            x27 = *(void*)(x4);
            __asm("ubfx x7, x2, #0x0, #0x10");
            x8 = *(void*)(x4 + (x5 << 3));
            if (x7 < (x5 << 6)) {
                break;
            } else {
                stack_58 = x5;
                __asm("fmov d0, x8");
                __asm("cnt v0.8b, v0.8b");
                __asm("uaddlv h0, v0.8b");
                x7 = 0x1f80;
                x7 += x0;
                x9 = 0x1f00;
                x9 += x0;
                x10 = x1 - 16;
                __asm("fmov x11, d0");
                stack_48 = x11;
                __asm("csel x7, x9, x7, ls");
                stack_90 = x7;
                x9 = xzr;
                while (true) {
label_31f59c:
                    if (x9 >= x11) {
                        goto label_31f50c;
                    } else {
                        stack_80 = x9;
                        stack_78 = x6;
                        stack_60 = x8;
                        __asm("rbit x4, x8");
                        __asm("clz x4, x4");
                        stack_50 = x4;
                        x6 = 1;
                        __asm("lsl x6, x6, x4");
                        x4 += (x5 << 6);
                        x2 = x1 * x4;
                        x0 = sub_31f760(x7, x0, x2, x1, x4, x5, x6);
                        x1 = stack_c0;
                        x4 = *(void*)(x1 + 0x848);
                        __asm("clz x5, x0");
                        x6 = 0x40;
                        x5 = x6 - x5;
                        x4 += (x5 << 3);
                        *(void*)(x1 + 0x848) = x4;
                        __asm("fmov d0, x0");
                        __asm("cnt v0.8b, v0.8b");
                        __asm("uaddlv h0, v0.8b");
                        __asm("fmov x4, d0");
                        x5 = stack_50;
                        x5 = stack_70;
                        __asm("csel x5, x5, xzr, lo");
                        x6 = stack_60;
                        __asm("bic x5, x6, x5");
                        x6 = stack_68;
                        x7 = stack_78;
                        x2 = xzr;
                        while (true) {
                            if (x2 >= x4) {
                                goto label_31f56c;
                            } else {
                                __asm("rbit x8, x0");
                                __asm("clz x8, x8");
                                x9 = 1;
                                __asm("lsl x10, x9, x8");
                                x11 = x6 + (x8 << 3);
                                __asm("prfm pldl1keep, [x11]");
                                x12 = *(void*)(x1 + 0x838);
                                x27 = *(void*)(x12);
                                __asm("csel x8, x10, xzr, lo");
                                __asm("bic x8, x0, x8");
                                if (x7 < 0x400 /* unsigned */) {
                                    *(void*)(x12 + (x7 << 3)) = x11;
                                    x2 += 1;
                                    x7 += 1;
                                    x0 = x8;
                                    continue;
                                } else {
                                    goto label_31f684;
                                }
                                break;
                            }
                            break;
                        }
                    }
                    break;
                }
                goto label_31f510;
            }
            break;
        }
        break;
    }
    x2 = *(void*)(x3 + 0x838);
    x27 = *(void*)(x2);
    if (x6 > 0x400 /* unsigned */) {
        sub_36bea0(0x400);
label_31f72c:
        sub_36bea0(0x400);
        goto label_31f738;
    }
    goto label_31f698;
label_31f50c:
    x5 += 1;
    goto label_31f510;
label_31f56c:
    x10 = stack_80;
    x9 = x10 + 1;
    x0 = stack_a8;
    x1 = stack_b0;
    w2 = stack_b8;
    x3 = stack_c0;
    x4 = stack_c8;
    x11 = stack_48;
    x6 = x7;
    x8 = x5;
    x5 = stack_58;
    x7 = stack_90;
    goto label_31f59c;
label_31f684:
    goto label_31f72c;
}

