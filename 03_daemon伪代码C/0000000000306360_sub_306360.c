// sub_306360 at 0x306360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_306360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30676c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3063c4:
    x2 = 1;
    *(void*)(x1 + 0x1c) = w2;
    stack_18 = xzr;
    stack_20 = wzr;
    while (true) {
label_306400:
        x3 = *(void*)(x1 + 0x40);
        if (x3 == 0) {
            x3 = xzr;
        } else {
            x4 = *(void*)(x3 + 8);
            if (x4 == 0) {
                w4 = *(uint64_t*)0x6e6aa0;
                if (w4 != 0) {
                    x4 = *(void*)(x1 + 0x40)[0]; x5 = *(void*)(x1 + 0x40)[1];
                    sub_36bbd0();
                    *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
                }
                *(void*)(x1 + 0x40)[0] = xzr; *(void*)(x1 + 0x40)[1] = xzr;
            } else {
                w5 = *(uint64_t*)0x6e6aa0;
                if (w5 != 0) {
                    sub_36bbf0(x0, x1, x2, x3, x4, *(void*)(x4 + 16), *(void*)(x1 + 0x40), *(void*)(x3 + 8));
                    *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x4;
                    *(void*)(x25 + 16)[0] = x6; *(void*)(x25 + 16)[1] = x7;
                }
                *(void*)(x4 + 16) = xzr;
                *(void*)(x1 + 0x40) = x4;
                *(void*)(x3 + 8) = xzr;
            }
            w4 = *(void*)(x3 + 0x3c);
            if (((w4 >> 0) & 1) != 0) {
                x4 = *(void*)(x3);
                x27 = *(void*)(x4);
                x4 += 0x178;
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x4]");
                        if (w27 != wzr) {
                            break;
                        } else {
                            __asm("stlxr w27, w2, [x4]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x5, eq");
                } else {
                    w27 = wzr;
                    __asm("casal w27, w2, [x4]");
                    __asm("cset x5, eq");
                }
                if (((w5 >> 0) & 1) == 0) {
                    continue;
                } else {
                }
            }
        }
    }
    while (true) {
label_306588:
        x3 = *(void*)(x1 + 0x50);
        if (x3 == 0) {
            x3 = xzr;
        } else {
            x4 = *(void*)(x3 + 8);
            if (x4 == 0) {
                w4 = *(uint64_t*)0x6e6aa0;
                if (w4 != 0) {
                    x4 = *(void*)(x1 + 0x50)[0]; x5 = *(void*)(x1 + 0x50)[1];
                    sub_36bbd0();
                    *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
                }
                *(void*)(x1 + 0x50)[0] = xzr; *(void*)(x1 + 0x50)[1] = xzr;
            } else {
                w5 = *(uint64_t*)0x6e6aa0;
                if (w5 != 0) {
                    sub_36bbf0(x0, x1, x2, x3, x4, *(void*)(x4 + 16), *(void*)(x1 + 0x50), *(void*)(x3 + 8));
                    *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x4;
                    *(void*)(x25 + 16)[0] = x6; *(void*)(x25 + 16)[1] = x7;
                }
                *(void*)(x4 + 16) = xzr;
                *(void*)(x1 + 0x50) = x4;
                *(void*)(x3 + 8) = xzr;
            }
            w4 = *(void*)(x3 + 0x3c);
            if (((w4 >> 0) & 1) != 0) {
                x4 = *(void*)(x3);
                x27 = *(void*)(x4);
                x4 += 0x178;
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w27, [x4]");
                        if (w27 != wzr) {
                            break;
                        } else {
                            __asm("stlxr w27, w2, [x4]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x5, eq");
                } else {
                    w27 = wzr;
                    __asm("casal w27, w2, [x4]");
                    __asm("cset x5, eq");
                }
                if (((w5 >> 0) & 1) == 0) {
                    continue;
                } else {
                }
            }
        }
    }
label_3066bc:
    sub_30bda0(stack_38);
    while (true) {
        x0 = stack_18;
        if (x0 == 0) {
            break;
        } else {
            if (x0 != 0) {
                x1 = *(void*)(x0 + 0xa0);
                stack_18 = x1;
                x1 = stack_20;
                x1 -= 1;
                stack_20 = w1;
            }
            *(void*)(x0 + 0xa0) = xzr;
            x1 = &sub_306780;
            stack_40 = x1;
            x1 = 3;
            stack_48[0] = x0; stack_48[1] = x1;
            x0 = sp + 0x40;
            sub_3699f0(x0);
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    if (x0 == 0) {
label_306754:
        x0 += 0xf20;
        x1 += 0x450;
        sub_364d90();
        goto label_30676c;
    }
    stack_68 = x0;
    x2 = *(void*)(x0 + 0x60);
    if (x2 != 0) {
        x3 = *(void*)(x28 + 0x188);
        if (x3 != x2) {
            sub_334430("while lock is availableP has cached GC work at end of mark terminationfailed to acquire lock to start a GC transitionfin...", 0x2d);
            x0 = stack_68;
        }
    }
    x0 += 0x68;
    sub_30b8d0(x0);
    x1 = stack_68;
    w2 = *(void*)(x1 + 0x1c);
    if (w2 != 0) {
        sub_30bda0(stack_38);
        x0 += 0xf20;
        x1 += 0x460;
        sub_364d90();
        goto label_306754;
    }
    goto label_3063c4;
label_3063d8:
    *(void*)(x4 + 0x88) = x3;
    *(void*)(x3 + 0x3d) = wzr;
    x3 = stack_18;
    *(void*)(x4 + 0xa0) = x3;
    stack_18 = x4;
    x3 = stack_20;
    x3 += 1;
    stack_20 = w3;
    goto label_306400;
    if (x3 != 0) {
        stack_30 = x3;
        x4 = *(void*)(x3 + 0x20);
        if (x4 != 0) {
            sub_30ea00(*(void*)(x1 + 0x28), x4);
            w2 = *(uint64_t*)0x6e6aa0;
            if (w2 != 0) {
                x2 = stack_30;
                sub_36bbc0(x0, x1, x2, *(void*)(x2 + 0x18));
                *(void*)(x25) = x3;
            } else {
                x2 = stack_30;
            }
            *(void*)(x2 + 0x18) = xzr;
            x3 = xzr;
            *(void*)(x2 + 0x20) = x3;
            x1 = stack_68;
            x2 = 1;
            x3 = stack_30;
        }
        x4 = *(void*)(x3 + 0x30);
        if (x4 != 0) {
            sub_36c7b0();
            x0 = stack_8;
            x1 = stack_30;
            *(void*)(x1 + 0x30) = x0;
            x2 = 1;
            x3 = x1;
            x1 = stack_68;
        }
        x4 = *(void*)(x3);
        x27 = *(void*)(x4);
        w5 = *(uint64_t*)0x6e6aa0;
        if (w5 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x4 + 0x88));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x5;
        }
        goto label_3063d8;
    }
    goto label_306588;
label_306560:
    *(void*)(x4 + 0x88) = x3;
    *(void*)(x3 + 0x3d) = wzr;
    x3 = stack_18;
    *(void*)(x4 + 0xa0) = x3;
    stack_18 = x4;
    x3 = stack_20;
    x3 += 1;
    stack_20 = w3;
    goto label_306588;
    if (x3 != 0) {
        w4 = *(uint64_t*)0x6e6aa0;
        if (w4 != 0) {
            sub_36bbc0(x0, x1, x2, x3, *(void*)(x3 + 0x18));
            *(void*)(x25) = x4;
        }
        *(void*)(x3 + 0x18) = xzr;
        x4 = xzr;
        *(void*)(x3 + 0x20) = x4;
        x4 = *(void*)(x3 + 0x30);
        if (x4 != 0) {
            sub_36c7b0(x0, x1, x2, x3);
            x0 = stack_8;
            x1 = stack_28;
            *(void*)(x1 + 0x30) = x0;
            x2 = 1;
            x3 = x1;
            x1 = stack_68;
        }
        x4 = *(void*)(x3);
        x27 = *(void*)(x4);
        w5 = *(uint64_t*)0x6e5aa0;
        if (w5 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x4 + 0x88));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x5;
        }
        goto label_306560;
    }
    goto label_3066bc;
}

