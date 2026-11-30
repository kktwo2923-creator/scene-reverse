// sub_32c570 at 0x32c570, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32c570()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32c9a4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    if ((x1 & 0x3fffff) != 0) {
label_32c990:
        sub_365130("t stopped (status != _Pgcstop)select on synctest channel from outside bubbleruntime: name offset base pointer out of ran...", 0x2e);
        goto label_32c9a4;
    }
    if ((x2 & 0x3fffff) != 0) {
        goto label_32c990;
    }
    stack_78 = x0;
    stack_88 = x2;
    x27 = *(void*)(x0);
    x2 = 0x10090;
    x0 += x2;
    x0 = sub_32fa90(x0, x1);
    stack_50 = x0;
    x1 = xzr;
    while (true) {
        if (x1 >= 5) {
            break;
        } else {
            stack_48 = x1;
            sub_32f8c0(stack_80, stack_88);
            x2 = stack_48;
            __asm("lsl x3, x2, #0x3");
            x3 += (x3 << 1);
            x4 = stack_78;
            x5 = x4 + x3;
            x6 = *(void*)(x5 + 8)[0]; x7 = *(void*)(x5 + 8)[1];
            x8 += 0xdc0;
            x9 = *(void*)(x8 + (x2 << 3));
            __asm("lsr x10, x0, x9");
            x11 = x1 - 1;
            __asm("lsr x11, x11, x9");
            x12 += 0xd80;
            x13 = *(void*)(x12 + (x2 << 3));
            x14 = 1;
            __asm("lsl x15, x14, x13");
            __asm("csel x9, x10, xzr, lo");
            __asm("csel x10, x11, xzr, lo");
            __asm("csel x11, x15, xzr, lo");
            x13 = xzr - x11;
            x10 += x11;
            x10 &= x13;
            x9 &= x13;
            if (x6 >= x10) {
label_32c670:
                x6 = *(uint64_t*)0x6e6748;
                x7 = xzr - x6;
                x10 = x6 + (x10 << 3);
                x10 -= 1;
                x11 = *(void*)(x4 + x3);
                x9 = x7 & (x9 << 3);
                x10 &= x7;
                x13 = *(void*)(x5 + 8);
                if (x13 == 0) {
                    goto label_32c988;
                } else {
                    x0 = x11 + x9;
                    x1 = x11 + x10;
                    x9 = stack_50;
                    if (x9 <= 0) {
label_32c78c:
                        x27 = x4 + 0x90;
                        x27 += 0x10000;
                        x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
                        if (x9 >= x7) {
label_32c84c:
                            if (x0 >= x1 /* unsigned */) {
                                x5 = xzr;
                            } else {
                                x5 = x1 - x0;
                            }
                            if (x5 != 0) {
                                stack_38 = x1;
                                if (/* AboveEq */ flags) {
                                    x5 = xzr;
                                } else {
                                    x5 = x1 - x0;
                                }
                                stack_40 = x0;
                                x6 = x0;
                                x27 = x4 + 0x10000;
                                sub_312ec0(x6, x5, *(void*)(x27 + 0x120), "ocBad varintatomicand8float64nanfloat32nanactive < 0unknown pcowner diedterminated/setgroupscomplex128t.Kind == start-sc...", 10);
                                x0 = stack_40;
                                x5 = stack_38;
                                if (x0 >= x5 /* unsigned */) {
                                    x2 = xzr;
                                } else {
                                    x2 = x5 - x0;
                                }
                                if (/* AboveEq */ flags) {
                                    x3 = xzr;
                                } else {
                                    x3 = x5 - x0;
                                }
                                x4 = x0;
                                w6 = *(uint64_t*)0x6e55b0;
                                if (((w6 >> 0) & 1) == 0) {
                                    x6 += 0xa98;
                                    while (true) {
                                        __asm("ldaxr x7, [x6]");
                                        x7 += x3;
                                        __asm("stlxr w27, x7, [x6]");
                                        if (x27 == 0) break;
                                    }
                                } else {
                                    x6 += 0xa98;
                                    __asm("ldaddal x3, x7, [x6]");
                                    x7 += x3;
                                }
                                sub_313190(x4, x2);
                                x2 = stack_40;
                                x3 = stack_38;
                                if (x2 >= x3 /* unsigned */) {
                                    x2 = xzr;
                                } else {
                                    x2 = x3 - x2;
                                }
                                x3 = stack_78;
                                x27 = x3 + 0x10000;
                                x4 = *(void*)(x27 + 0x128);
                                x2 += x4;
                                x27 = x3 + 0x10000;
                                *(void*)(x27 + 0x128) = x2;
                                x2 = stack_48;
                                x4 = x3;
                                x9 = stack_50;
                            }
                            x1 = x2 + 1;
                            x0 = x9;
                            continue;
                        } else {
                            if (/* AboveEq */ flags) {
                                goto label_32c980;
                            } else {
                                x6 += (x9 << 4);
                                x6 = *(void*)(x6)[0]; x7 = *(void*)(x6)[1];
                                x10 = *(uint64_t*)0x6e5748;
                                x8 = *(void*)(x8 + (x2 << 3));
                                __asm("lsr x6, x6, x8");
                                x7 -= 1;
                                __asm("lsr x7, x7, x8");
                                x11 = *(void*)(x12 + (x2 << 3));
                                __asm("lsl x12, x14, x11");
                                x13 = xzr - x10;
                                x14 = *(void*)(x4 + x3);
                                __asm("csel x6, x6, xzr, lo");
                                __asm("csel x7, x7, xzr, lo");
                                __asm("csel x8, x12, xzr, lo");
                                x11 = xzr - x8;
                                x6 = x11 & x6;
                                x7 = x8 + x7;
                                x7 &= x11;
                                x7 = x10 + (x7 << 3);
                                x7 -= 1;
                                x6 = x13 & (x6 << 3);
                                x7 = x13 & x7;
                                x5 = *(void*)(x5 + 8);
                                if (x5 == 0) {
                                    goto label_32c97c;
                                } else {
                                    sub_32f930(x0, x1, x14 + x6, x14 + x7);
                                    x2 = stack_48;
                                    x4 = stack_78;
                                    x9 = stack_50;
                                    goto label_32c84c;
                                }
                            }
                        }
                    } else {
                        x27 = x4 + 0x90;
                        x27 += 0x10000;
                        x10 = *(void*)(x27)[0]; x13 = *(void*)(x27)[1];
                        x15 = x9 - 1;
                        if (x13 <= x15 /* unsigned */) {
                            goto label_32c984;
                        } else {
                            stack_58 = x3;
                            stack_60 = x5;
                            x4 = x10 + (x15 << 4);
                            x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
                            x8 = *(void*)(x8 + (x2 << 3));
                            __asm("lsr x4, x4, x8");
                            x5 -= 1;
                            __asm("lsr x5, x5, x8");
                            x9 = *(void*)(x12 + (x2 << 3));
                            __asm("lsl x10, x14, x9");
                            __asm("csel x4, x4, xzr, lo");
                            __asm("csel x5, x5, xzr, lo");
                            __asm("csel x8, x10, xzr, lo");
                            x9 = xzr - x8;
                            x4 = x9 & x4;
                            x4 = x7 & (x4 << 3);
                            x4 = x8 + x5;
                            x4 &= x9;
                            x4 = x6 + (x4 << 3);
                            x4 -= 1;
                            x4 &= x7;
                            sub_32f930(x0, x1, x11 + x4, x11 + x4);
                            x2 = stack_48;
                            x3 = stack_58;
                            x4 = stack_78;
                            x5 = stack_60;
                            x8 += 0xdc0;
                            x9 = stack_50;
                            x12 += 0xd80;
                            x14 = 1;
                            goto label_32c78c;
                        }
                    }
                }
            } else {
                if (x7 < x10 /* unsigned */) {
                    goto label_32c98c;
                } else {
                    *(void*)(x5 + 8) = x10;
                    goto label_32c670;
                }
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32c97c:
    sub_36bea0();
label_32c980:
    sub_36bea0();
label_32c984:
    sub_36bea0();
label_32c988:
    sub_36bea0();
label_32c98c:
    sub_36bea0();
    goto label_32c990;
}

