// sub_31c630 at 0x31c630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31c630()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    x5 = *(void*)(x0);
    if (x5 == 0) {
        x6 = xzr;
    } else {
        w6 = *(void*)(x5 + 0x28);
        __asm("cset x6, eq");
    }
    if (x5 == 0) {
        x7 = xzr;
    } else {
        w7 = *(void*)(x5 + 0x28);
        __asm("cset x7, eq");
    }
    stack_68 = x0;
    stack_70 = x1;
    stack_78 = x2;
    w8 = *(void*)(x1 + 16);
    if (((w8 >> 0) & 1) != 0) {
label_31c730:
        stack_33 = w6;
        stack_32 = w7;
        x8 = *(void*)(x0 + 0x38);
        if (x8 != 0) {
            x9 = *(void*)(x0 + 0x28);
            x8 -= x9;
            if (x8 != 0) {
                if (x5 == 0) {
label_31c75c:
                    if (((w6 >> 0) & 1) != 0) {
label_31c764:
                        x8 += 16;
                    } else {
                        if (((w7 >> 0) & 1) != 0) {
                            goto label_31c764;
                        }
                    }
                } else {
                    w5 = *(void*)(x5 + 0x28);
                    if (w5 == 0x14) {
                        goto label_31c764;
                    } else {
                        goto label_31c75c;
                    }
                }
                sub_31d340(x9, x8, xzr, x2, x1);
                x0 = stack_68;
                x1 = stack_70;
                x2 = stack_78;
                w6 = stack_33;
                w7 = stack_32;
            }
        }
        x0 = sub_34f9e0();
        if (x0 != 0) {
            x5 = stack_68;
            x5 = *(void*)(x5 + 0x40);
            sub_31d340(x5, x0, xzr, stack_78, stack_70);
        }
        w0 = stack_33;
        if (((w0 >> 0) & 1) != 0) {
label_31c7cc:
            x0 = 1;
            x1 = stack_70;
            *(void*)(x1 + 16) = w0;
        } else {
            w0 = stack_32;
            if (((w0 >> 0) & 1) == 0) {
                x0 = stack_70;
                *(void*)(x0 + 16) = wzr;
            } else {
                goto label_31c7cc;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (((w6 >> 0) & 1) != 0) {
            goto label_31c730;
        } else {
            if (((w7 >> 0) & 1) != 0) {
                goto label_31c730;
            } else {
                x0 = sub_34fc80(x0, xzr);
                stack_48 = x4;
                stack_38 = x5;
                if (w0 > 0) {
                    stack_50 = x3;
                    stack_34 = w2;
                    __asm("sxtw x5, w0");
                    __asm("sbfiz x6, x0, #0x3, #0x20");
                    x7 = stack_68;
                    x7 = *(void*)(x7 + 0x38);
                    sub_31d1f0(x7 - (x5 << 3), x6, x1, stack_78, stack_70);
                    x2 = stack_34;
                    x3 = stack_50;
                    x4 = stack_48;
                    x5 = stack_38;
                }
                if (w2 > 0) {
                    x5 = stack_68;
                    __asm("sbfiz x1, x2, #0x3, #0x20");
                    sub_31d1f0(*(void*)(x5 + 0x40), x1, x3, stack_78, stack_70);
                    x4 = stack_48;
                    x5 = stack_38;
                }
                x3 = stack_68;
                x6 = *(void*)(x3 + 0x38);
                if (x6 != 0) {
                    x0 = xzr;
                    while (true) {
                        if (x5 <= x0) {
                            break;
                        } else {
                            x2 = x4 + (x0 << 4);
                            x6 = *(void*)(x3 + 0x38);
                            x7 = *(void*)(x2);
                            if (((w7 >> 31) & 1) == 0) {
                                x6 = *(void*)(x3 + 0x40);
                            }
                            x1 = x6 + x7;
                            x6 = *(void*)(x3 + 0x28);
                            if (x6 <= x1 /* unsigned */) {
                                stack_40 = x0;
                                sub_323360(stack_70);
                                x0 = stack_40;
                                x3 = stack_68;
                                x4 = stack_48;
                                x5 = stack_38;
                            }
                            x0 += 1;
                            continue;
                        }
                        break;
                    }
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

