// sub_35f2e0 at 0x35f2e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35f2e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
label_35f55c:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_a0 = x30;
    stack_8 = x29;
    w6 = *(void*)(x0);
    if (((w6 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_a8 = x0;
        x6 = &sub_35f580;
        stack_80[0] = x6; stack_80[1] = x0;
        stack_90 = w1;
        w6 = *(void*)(x0 + 0x5c);
        if (((w6 >> 0) & 1) == 0) {
            x27 += 0x9c0;
            x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
            stack_60 = x7;
            x1 = xzr;
            while (true) {
                if (x1 >= x7) {
                    break;
                } else {
                    x8 = *(void*)(x6)[0]; x2 = *(void*)(x6)[1];
                    w3 = *(void*)(x6 + 16)[0]; w4 = *(void*)(x6 + 16)[1];
                    x9 = *(void*)(x0 + 0x40)[0]; x10 = *(void*)(x0 + 0x40)[1];
                    if (x10 == 0) {
label_35f35c:
                        x6 += 0x20;
                        x1 += 1;
                        continue;
                    } else {
                        if (w10 == 0) {
                            goto label_35f440;
                        } else {
                            __asm("udiv w11, w3, w10");
                            w11 *= w10;
                            if (x11 >= x10 /* unsigned */) {
                                goto label_35f43c;
                            } else {
                                stack_58 = x2;
                                stack_78 = x8;
                                stack_50 = x1;
                                stack_70 = x6;
                                stack_4c = w4;
                                stack_48 = w3;
                                x5 = *(void*)(x6 + 0x18);
                                stack_68 = x5;
                                w9 = *(void*)(x9 + (x11 << 2));
                                while (true) {
                                    if (w9 == 0) {
                                        break;
                                    } else {
                                        stack_44 = w9;
                                        x26 = sp + 0x80;
                                        x0 = (*x6)(x9, x8, x2, x3, x4, x5, stack_80);
                                        if (((w0 >> 0) & 1) != 0) {
                                            goto label_35f424;
                                        } else {
                                            x6 = stack_a8;
                                            x7 = *(void*)(x6 + 0x28)[0]; x8 = *(void*)(x6 + 0x28)[1];
                                            w9 = stack_44;
                                            if (x9 < x8 /* unsigned */) {
                                                w9 = *(void*)(x7 + (x9 << 2));
                                                x0 = x6;
                                                x1 = stack_50;
                                                x2 = stack_58;
                                                w3 = stack_48;
                                                w4 = stack_4c;
                                                x5 = stack_68;
                                                x6 = stack_70;
                                                x7 = stack_60;
                                                x8 = stack_78;
                                                continue;
                                            } else {
                                                goto label_35f420;
                                            }
                                        }
                                    }
                                }
                                goto label_35f35c;
                            }
                        }
                    }
                }
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x27 += 0x9c0;
            x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
            stack_60 = x7;
            x1 = xzr;
label_35f44c:
            if (x1 >= x7) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x8 = *(void*)(x6)[0]; x2 = *(void*)(x6)[1];
                w3 = *(void*)(x6 + 16)[0]; w4 = *(void*)(x6 + 16)[1];
                x9 = *(void*)(x0 + 0x40)[0]; x10 = *(void*)(x0 + 0x40)[1];
                if (w10 == 0) {
label_35f554:
                    sub_333200();
                    goto label_35f55c;
                } else {
                    __asm("udiv w11, w4, w10");
                    w11 *= w10;
                    if (x11 >= x10 /* unsigned */) {
label_35f550:
                        sub_36bea0();
                        goto label_35f554;
                    } else {
                        w9 = *(void*)(x9 + (x11 << 2));
                        w10 = *(void*)(x0 + 0x58);
                        if (w9 < w10 /* unsigned */) {
label_35f444:
                            x6 += 0x20;
                            x1 += 1;
                            goto label_35f44c;
                        } else {
                            stack_58 = x1;
                            stack_70 = x6;
                            stack_4c = w3;
                            stack_50 = x2;
                            stack_78 = x8;
                            stack_48 = w4;
                            x5 = *(void*)(x6 + 0x18);
                            stack_68 = x5;
                            while (true) {
                                x10 = *(void*)(x0 + 0x28)[0]; x11 = *(void*)(x0 + 0x28)[1];
                                w12 = *(void*)(x0 + 0x58);
                                x12 = x9 - x12;
                                if (x12 >= x11 /* unsigned */) {
                                    goto label_35f54c;
                                } else {
                                    w10 = *(void*)(x10 + (x12 << 2));
                                    x11 = x10 | 1;
                                    x12 = x4 | 1;
                                    if (w12 != w11) {
label_35f524:
                                        if (((w10 >> 0) & 1) == 0) {
                                            x9 += 1;
                                            continue;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        stack_40 = w10;
                                        stack_3c = w9;
                                        x26 = sp + 0x80;
                                        x0 = (*x6)(x9, x8, x2, x3, x4, x5, stack_80);
                                        if (((w0 >> 0) & 1) != 0) {
                                            goto label_35f52c;
                                        } else {
                                            x0 = stack_a8;
                                            x1 = stack_58;
                                            x2 = stack_50;
                                            w3 = stack_4c;
                                            w4 = stack_48;
                                            x5 = stack_68;
                                            x6 = stack_70;
                                            x7 = stack_60;
                                            x8 = stack_78;
                                            w9 = stack_3c;
                                            w10 = stack_40;
                                            goto label_35f524;
                                        }
                                    }
                                }
                            }
                            goto label_35f444;
                        }
                    }
                }
            }
        }
    }
    sub_36bea0();
label_35f43c:
    sub_36bea0();
label_35f440:
    sub_333200();
    goto label_35f444;
label_35f424:
    x0 = stack_a8;
    x1 = stack_50;
    x6 = stack_70;
    x7 = stack_60;
    goto label_35f35c;
label_35f52c:
    x0 = stack_a8;
    x1 = stack_58;
    x6 = stack_70;
    x7 = stack_60;
    goto label_35f444;
label_35f54c:
    sub_36bea0();
    goto label_35f550;
}

