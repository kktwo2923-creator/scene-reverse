// sub_339050 at 0x339050, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_339050(int64_t x0, int64_t x1, int64_t x2)
{
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = w1;
    stack_84 = w2;
    if (((w1 >> 12) & 1) != 0) {
label_339078:
        x0 = &sub_3393f0;
        stack_38 = x0;
        stack_40[0] = w1; stack_40[1] = w2;
        x0 = sp + 0x38;
        sub_3699f0(x0);
        x0 = stack_78;
        w1 = stack_80;
        w2 = stack_84;
    } else {
        if (((w2 >> 12) & 1) != 0) {
            goto label_339078;
        } else {
            if (w2 == w1) {
                goto label_339078;
            }
        }
    }
    x3 = xzr;
    x4 = xzr;
    while (true) {
label_3390c0:
        x27 = *(void*)(x0);
        x5 = x0 + 0x90;
        w6 = *(uint64_t*)0x6e65b0;
        if (((w6 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr w27, [x5]");
                if (w27 != w1) {
                    break;
                } else {
                    __asm("stlxr w27, w2, [x5]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x6, eq");
        } else {
            __asm("sxtw x27, w1");
            __asm("casal w27, w2, [x5]");
            __asm("cset x6, eq");
        }
    }
label_339194:
    x3 = *(void*)(x0 + 0x188);
    if (x3 != 0) {
        x3 = &sub_3393b0;
        stack_50[0] = x3; stack_50[1] = x0;
        stack_60[0] = w1; stack_60[1] = w2;
        x0 = sp + 0x50;
        sub_3699f0(x0);
        x0 = stack_78;
        w1 = stack_80;
        w2 = stack_84;
    }
    x3 = x1 | 1;
    if (w3 == 3) {
        x3 = x2 | 1;
        if (w3 != 3) {
            w3 = *(uint64_t*)0x6e65ba;
            if (((w3 >> 0) & 1) != 0) {
label_3391f4:
                x3 = 1;
                *(void*)(x0 + 0xbe) = w3;
            } else {
                w3 = *(void*)(x0 + 0xbf);
                if ((w3 & 7) == 0) {
                    goto label_3391f4;
                }
            }
            w3 = *(void*)(x0 + 0xbf);
            x3 += 1;
            *(void*)(x0 + 0xbf) = w3;
        }
    }
    w3 = *(void*)(x0 + 0xbe);
    if (((w3 >> 0) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w1 == 1) {
            sub_36c7b0();
            x0 = stack_78;
            x1 = *(void*)(x0 + 0xc0)[0]; x2 = *(void*)(x0 + 0xc0)[1];
            x3 = stack_8;
            x1 = x3 - x1;
            x1 = x2 + x1;
            *(void*)(x0 + 0xc0)[0] = xzr; *(void*)(x0 + 0xc0)[1] = x1;
            w2 = stack_84;
        } else {
            if (w1 == 4) {
                w3 = *(void*)(x0 + 0xb0);
                x4 = x3 | 1;
                __asm("ubfx x4, x4, #0x0, #0x8");
                if (w4 == 0x17) {
label_33923c:
                    sub_36c7b0();
                    x0 = stack_78;
                    x1 = *(void*)(x0 + 0xc0);
                    x2 = stack_8;
                    x1 = x2 - x1;
                    __asm("lsl x1, x1, #0x3");
                    w2 = *(uint64_t*)0x6e65b0;
                    if (((w2 >> 0) & 1) == 0) {
                        x2 += 0xc00;
                        while (true) {
                            __asm("ldaxr x3, [x2]");
                            x3 += x1;
                            __asm("stlxr w27, x3, [x2]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x2 += 0xc00;
                        __asm("ldaddal x1, x3, [x2]");
                        x3 += x1;
                    }
                    *(void*)(x0 + 0xc0) = xzr;
                    w2 = stack_84;
                } else {
                    if (w3 == 0x18) {
                        goto label_33923c;
                    }
                }
            }
        }
        if (w2 == 1) {
            sub_36c7b0();
            x0 = stack_8;
            x1 = stack_78;
            *(void*)(x1 + 0xc0) = x0;
        } else {
            if (w2 == 2) {
                *(void*)(x0 + 0xbe) = wzr;
                x0 += 0x6e8;
                sub_3098d0(x0, *(void*)(x0 + 0xc8));
                x2 = stack_78;
                *(void*)(x2 + 0xc8) = xzr;
            } else {
                if (w2 == 4) {
                    w1 = *(void*)(x0 + 0xb0);
                    x2 = x1 | 1;
                    __asm("ubfx x2, x2, #0x0, #0x8");
                    if (w2 == 0x17) {
label_3392f4:
                        sub_36c7b0();
                        x0 = stack_8;
                        x1 = stack_78;
                        *(void*)(x1 + 0xc0) = x0;
                    } else {
                        if (w1 == 0x18) {
                            goto label_3392f4;
                        }
                    }
                }
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_3390ac:
    x5 = stack_28;
    x3 = x5 + 1;
    x0 = stack_78;
    w1 = stack_80;
    w2 = stack_84;
    goto label_3390c0;
    if (((w6 >> 0) & 1) == 0) {
        stack_48 = x5;
        stack_28 = x3;
        if (w1 == 4) {
            w6 = *(void*)(x5);
            if (w6 == 1) {
                x0 += 0xfe0;
                sub_3699f0(x0, x1, x2, x3, x4);
                x0 = stack_78;
                w1 = stack_80;
                w2 = stack_84;
                x3 = stack_28;
                x4 = stack_20;
                x5 = stack_48;
            }
        }
        if (x3 == 0) {
            sub_36c7b0();
            x0 = stack_8;
            x1 = 0x1388;
            x4 = x1 + x0;
        }
        sub_36c7b0(x0, x1, x2, x3, x4);
        x0 = stack_8;
        x1 = stack_30;
        if (x1 <= x0) {
            sub_36ccf0();
            sub_36c7b0();
            x0 = stack_8;
            x4 = x0 + 0x9c4;
        } else {
            x0 = xzr;
            while (true) {
label_339378:
                if (x0 >= 10) {
                    x2 = stack_48;
                    w4 = stack_80;
                    x3 = xzr;
                } else {
                    x2 = stack_48;
                    w3 = *(void*)(x2);
                    w4 = stack_80;
                    __asm("cset x3, ne");
                }
            }
label_3393a8:
            x4 = x1;
        }
        goto label_3390ac;
    }
    goto label_339194;
label_339358:
    stack_18 = x0;
    x0 = 1;
    sub_36b8d0(w0);
    x0 = stack_18;
    x0 += 1;
    x1 = stack_30;
    goto label_339378;
    if (((w3 >> 0) & 1) != 0) {
        goto label_339358;
    }
    goto label_3393a8;
}

