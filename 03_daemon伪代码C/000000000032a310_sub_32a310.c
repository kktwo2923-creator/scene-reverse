// sub_32a310 at 0x32a310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32a310()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32a690:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32a5a8:
    x1 = *(uint64_t*)0x6e6cd0;
    *(void*)(x0 + 8) = x1;
    x1 += 0xcd0;
    *(uint64_t*)0x6e6cd0 = x0;
    x0 += 0xcc0;
    sub_30bda0(x0, x1, x2);
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x1 = x0 + 0x3f;
    __asm("lsr x1, x1, #0x6");
    x2 += 0xcd0;
    x2 = *(uint64_t*)0x6e6cd0;
    if (x2 == 0) {
        x3 = 1;
    } else {
        x3 = *(void*)(x2);
        x3 += (x1 << 3);
        x4 = 0xfff0;
        __asm("cset x3, hi");
    }
    __asm("lsl x4, x1, #0x3");
    if (((w3 >> 0) & 1) == 0) {
        x27 = *(void*)(x2);
        w3 = *(uint64_t*)0x6e65b0;
        if (((w3 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x3, [x2]");
                x3 += x4;
                __asm("stlxr w27, x3, [x2]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal x4, x3, [x2]");
            x3 += x4;
        }
        x5 = 0xfff0;
        if (x3 <= x5 /* unsigned */) {
            x3 -= (x1 << 3);
            if (x3 >= x5 /* unsigned */) {
label_32a684:
                sub_36bea0(0xfff0);
                goto label_32a690;
            } else {
                x2 += 16;
                x2 = x3 + x2;
            }
        } else {
            x2 = xzr;
        }
    } else {
        x2 = xzr;
    }
    if (x2 != 0) {
        x0 = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 += 0xcc0;
        sub_30b8d0(x0, x1, x2, x3, x4);
        x1 = *(uint64_t*)0x6e6cd0;
        if (x1 == 0) {
            x3 = stack_40;
            x2 = 1;
        } else {
            x2 = *(void*)(x1);
            x3 = stack_40;
            x2 += (x3 << 3);
            x4 = 0xfff0;
            __asm("cset x2, hi");
        }
        if (((w2 >> 0) & 1) == 0) {
            x27 = *(void*)(x1);
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = stack_38;
                while (true) {
                    __asm("ldaxr x4, [x1]");
                    x4 += x2;
                    __asm("stlxr w27, x4, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x2 = stack_38;
                __asm("ldaddal x2, x4, [x1]");
                x4 += x2;
            }
            x5 = 0xfff0;
            if (x4 <= x5 /* unsigned */) {
                x4 -= (x3 << 3);
                if (x4 >= x5 /* unsigned */) {
label_32a67c:
                    sub_36bea0(0xfff0);
                    goto label_32a684;
                } else {
                    x1 += 16;
                    x1 = x4 + x1;
label_32a47c:
                    if (x1 != 0) {
                        x0 += 0xcc0;
                        sub_30bda0(x0, x1);
                        x0 = stack_30;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        sub_32a780();
                        x1 = *(uint64_t*)0x6e6cd0;
                        if (x1 == 0) {
                            x3 = stack_40;
                            x2 = 1;
                        } else {
                            x2 = *(void*)(x1);
                            x3 = stack_40;
                            x2 += (x3 << 3);
                            x4 = 0xfff0;
                            __asm("cset x2, hi");
                        }
                        if (((w2 >> 0) & 1) == 0) {
                            x27 = *(void*)(x1);
                            w2 = *(uint64_t*)0x6e65b0;
                            if (((w2 >> 0) & 1) == 0) {
                                x2 = stack_38;
                                while (true) {
                                    __asm("ldaxr x4, [x1]");
                                    x4 += x2;
                                    __asm("stlxr w27, x4, [x1]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                x2 = stack_38;
                                __asm("ldaddal x2, x4, [x1]");
                                x4 += x2;
                            }
                            x5 = 0xfff0;
                            if (x4 <= x5 /* unsigned */) {
                                x4 -= (x3 << 3);
                                if (x4 >= x5 /* unsigned */) {
label_32a674:
                                    sub_36bea0(0xfff0);
                                    goto label_32a67c;
                                } else {
                                    x5 = x1 + 16;
                                    x4 += x5;
label_32a520:
                                    if (x4 != 0) {
                                        x1 = *(uint64_t*)0x6e6cc8;
                                        *(uint64_t*)0x6e6cc8 = x0;
                                        x0 += 0xcc0;
                                        sub_30bda0(x0, x1, x2, x3, x4);
                                        x0 = stack_28;
                                        x29 = stack_8;
                                        x30 = stack_0;
                                        return x0;
                                    } else {
                                        if (x0 == 0) {
                                            x4 = 1;
                                        } else {
                                            x4 = *(void*)(x0);
                                            x4 += (x3 << 3);
                                            x5 = 0xfff0;
                                            __asm("cset x4, hi");
                                        }
                                        if (((w4 >> 0) & 1) == 0) {
                                            x27 = *(void*)(x0);
                                            w4 = *(uint64_t*)0x6e65b0;
                                            if (((w4 >> 0) & 1) == 0) {
                                                while (true) {
                                                    __asm("ldaxr x4, [x0]");
                                                    x4 += x2;
                                                    __asm("stlxr w27, x4, [x0]");
                                                    if (x27 == 0) break;
                                                }
                                            } else {
                                                __asm("ldaddal x2, x4, [x0]");
                                                x4 += x2;
                                            }
                                            x2 = 0xfff0;
                                            if (x4 <= x2 /* unsigned */) {
                                                x3 = x4 - (x3 << 3);
                                                if (x3 >= x2 /* unsigned */) {
label_32a66c:
                                                    sub_36bea0(0xfff0);
                                                    goto label_32a674;
                                                } else {
                                                    x2 = x0 + 16;
                                                    x2 = x3 + x2;
label_32a5a4:
                                                    if (x2 == 0) {
                                                        sub_365130("te pm list packag", 0x11);
                                                        goto label_32a66c;
                                                    } else {
                                                        goto label_32a5a8;
                                                    }
                                                }
                                            } else {
                                                x2 = xzr;
                                                goto label_32a5a4;
                                            }
                                        } else {
                                            x2 = xzr;
                                            goto label_32a5a4;
                                        }
                                    }
                                }
                            } else {
                                x4 = xzr;
                                goto label_32a520;
                            }
                        } else {
                            x2 = stack_38;
                            x4 = xzr;
                            goto label_32a520;
                        }
                    }
                }
            } else {
                x1 = xzr;
                goto label_32a47c;
            }
        } else {
            x2 = stack_38;
            x1 = xzr;
            goto label_32a47c;
        }
    }
}

