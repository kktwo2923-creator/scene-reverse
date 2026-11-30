// sub_354740 at 0x354740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_354740()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_354a0c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    if (((w2 >> 0) & 1) != 0) {
label_354778:
        x2 = x0 + 0x38;
        x3 = x0 + 0x30;
        x4 = *(void*)(x2);
        x5 = *(void*)(x3);
        if (x5 != 0) {
            if (x4 == 0) {
label_3547a0:
                x4 = x5;
            } else {
                if (x5 <= x4) {
                    goto label_3547a0;
                }
            }
        }
        stack_68 = x0;
        stack_50 = x3;
        *(void*)(x3) = x4;
        *(void*)(x2) = xzr;
        x1 = xzr;
        x2 = xzr;
        while (true) {
            x4 = *(void*)(x0 + 8)[0]; x5 = *(void*)(x0 + 8)[1];
            if (x1 >= x5) {
                break;
            } else {
                if (/* AboveEq */ flags) {
                    goto label_354a04;
                } else {
                    x4 += (x1 << 4);
                    x5 = *(void*)(x4);
                    x6 = *(void*)(x5 + 0x48);
                    if (x0 != x6) {
                        goto label_3549f4;
                    } else {
                        x6 = x5 + 8;
                        w7 = *(void*)(x6);
                        if ((w7 & 6) == 0) {
label_3547cc:
                            x1 += 1;
                            continue;
                        } else {
                            stack_40 = x5;
                            sub_30b8d0(x5, x1, w2, x3, x4, x5, x6);
                            x0 = stack_40;
                            w1 = *(void*)(x0 + 9);
                            if (((w1 >> 0) & 1) == 0) {
                                goto label_3549e0;
                            } else {
                                if (((w1 >> 2) & 1) == 0) {
                                    if (((w1 >> 1) & 1) == 0) {
                                        x3 = stack_28;
                                        w2 = stack_26;
                                    } else {
                                        x3 = *(void*)(x0 + 0x18);
                                        x4 = stack_38;
                                        *(void*)(x4 + 8) = x3;
                                        w3 = *(void*)(x0 + 9);
                                        x3 &= -3;
                                        *(void*)(x0 + 9) = w3;
                                        x3 = stack_28;
                                        x2 = 1;
                                    }
label_354964:
                                    stack_27 = w2;
                                    w1 = *(void*)(x0 + 9);
                                    x2 = stack_48;
                                    sub_30bda0(x0, w1, x2, x3);
                                    x0 = stack_68;
                                    x3 = stack_50;
                                    x1 = stack_30;
                                    w2 = stack_27;
                                    goto label_3547cc;
                                } else {
                                    x1 = stack_68;
                                    x2 = x1 + 0x24;
                                    w3 = *(uint64_t*)0x6e55b0;
                                    if (((w3 >> 0) & 1) == 0) {
                                        x3 = -1;
                                        while (true) {
                                            __asm("ldaxr w4, [x2]");
                                            x4 += x3;
                                            __asm("stlxr w27, w4, [x2]");
                                            if (x27 == 0) break;
                                        }
                                    } else {
                                        x3 = -1;
                                        __asm("ldaddal w3, w4, [x2]");
                                        x4 += x3;
                                    }
                                    w2 = *(void*)(x0 + 9);
                                    x2 &= -8;
                                    *(void*)(x0 + 9) = w2;
                                    x2 = *(void*)(x1 + 8)[0]; x3 = *(void*)(x1 + 8)[1];
                                    x4 = x3 - 1;
                                    if (x3 <= x4 /* unsigned */) {
                                        goto label_3549dc;
                                    } else {
                                        x5 = x2 + (x4 << 4);
                                        x5 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
                                        x7 = stack_28;
                                        if (x7 >= x3 /* unsigned */) {
                                            goto label_3549d8;
                                        } else {
                                            x2 += (x7 << 4);
                                            *(void*)(x2 + 8) = x6;
                                            w3 = *(uint64_t*)0x6e5aa0;
                                            if (w3 != 0) {
                                                sub_36bbd0(x0, x1, x2, *(void*)(x2));
                                                *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x3;
                                            }
                                            *(void*)(x2) = x5;
                                            x2 = *(void*)(x1 + 8)[0]; x3 = *(void*)(x1 + 8)[1];
                                            if (x3 <= x4 /* unsigned */) {
                                                goto label_3549d4;
                                            } else {
                                                x2 += (x4 << 4);
                                                *(void*)(x2 + 8) = xzr;
                                                w3 = *(uint64_t*)0x6e5aa0;
                                                if (w3 != 0) {
                                                    sub_36bbc0(x0, x1, x2, *(void*)(x2));
                                                    *(void*)(x25) = x3;
                                                }
                                                *(void*)(x2) = xzr;
                                                x2 = *(void*)(x1 + 0x18);
                                                if (x2 < x4 /* unsigned */) {
                                                    goto label_3549d0;
                                                } else {
                                                    *(void*)(x1 + 16) = x4;
                                                    w2 = *(uint64_t*)0x6e5aa0;
                                                    if (w2 != 0) {
                                                        sub_36bbc0(x0, x1, *(void*)(x0 + 0x48));
                                                        *(void*)(x25) = x2;
                                                    }
                                                    *(void*)(x0 + 0x48) = xzr;
                                                    x3 = x7 - 1;
                                                    x2 = 1;
                                                    goto label_354964;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (((w2 >> 0) & 1) != 0) {
            sub_3555b0();
            x0 = stack_68;
            x3 = stack_50;
        }
        x0 = *(void*)(x0 + 8)[0]; x1 = *(void*)(x0 + 8)[1];
        if (x1 != 0) {
            x0 = *(void*)(x0 + 8);
            *(void*)(x3) = x0;
        } else {
            *(void*)(x3) = xzr;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = x0 + 0x38;
        x2 = *(void*)(x2);
        if (x2 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x2 > x1) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                goto label_354778;
            }
        }
    }
label_3549d0:
    sub_36bea0();
label_3549d4:
    sub_36bea0();
label_3549d8:
    sub_36bea0();
label_3549dc:
    sub_36bea0();
label_3549e0:
    sub_365130("", 0x15);
label_3549f4:
    sub_365130("bad tshangupkillederrno %w: %s\n    \tuint16uint32uint64chan<-<-chan ValuevendorUNSPECVENDORpublicDirect空闲actionfexit+lsm....", 6);
label_354a04:
    sub_36bea0();
    goto label_354a0c;
}

