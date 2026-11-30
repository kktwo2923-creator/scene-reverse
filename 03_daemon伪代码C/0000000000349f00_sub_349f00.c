// sub_349f00 at 0x349f00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_349f00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34a244:
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, w1, x2, x30, w4);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18[0]; x3 = stack_18[1];
            w4 = stack_28;
            continue;
        }
    }
label_349f28:
    while (true) {
        w5 = *(void*)(x0);
        if (w5 == 0) {
            goto label_349f80;
        } else {
            x6 = x5 - 1;
            w7 = *(uint64_t*)0x6e55b0;
            if (((w7 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x0]");
                    if (w27 != w5) {
                        break;
                    } else {
                        __asm("stlxr w27, w6, [x0]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x7, eq");
            } else {
                __asm("sxtw x27, w5");
                __asm("casal w27, w6, [x0]");
                __asm("cset x7, eq");
            }
            if (((w7 >> 0) & 1) != 0) break;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x5 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x5 + 0xb8);
    if (x28 != x5) {
        sub_365130("", 0x1d);
        goto label_34a244;
    }
    goto label_349f28;
label_349f80:
    x0 = sub_3377c0(x0, w1, x2, x3, w4);
    stack_38 = x0;
    x1 = stack_58;
    x2 = x1;
    __asm("lsr x1, x1, #0x3");
    x3 = 0x5197f7d73404147;
    __asm("umulh x3, x1, x3");
    x4 = x1 - x3;
    x3 += ((uint64_t)x4 >> 1);
    __asm("lsr x3, x3, #0x7");
    x4 = 0xfb;
    x1 = x4 * x3;
    *(void*)(x0 + 0x28)[0] = xzr; *(void*)(x0 + 0x28)[1] = xzr;
    *(void*)(x0 + 0x38) = wzr;
    x3 += 0xfe0;
    x1 = x3 + (x1 << 7);
    stack_40 = x1;
    x3 = stack_68;
    if (((w3 >> 0) & 1) == 0) {
        x4 = xzr;
    } else {
        x4 = *(uint64_t*)0x6e57c8;
        if (x4 != 0) {
            sub_36c7b0();
            x0 = stack_8;
            x1 = -1;
            x2 = stack_38;
            *(void*)(x2 + 0x30) = x1;
            x1 = stack_40;
            x2 = stack_58;
            x3 = stack_68;
            x4 = x0;
            x0 = stack_38;
        } else {
            x4 = xzr;
        }
    }
    if (((w3 >> 1) & 1) != 0) {
        x3 = *(uint64_t*)0x6e67d0;
        if (x3 != 0) {
            if (x4 == 0) {
                sub_36c7b0();
                x4 = stack_8;
                x0 = stack_38;
                x1 = stack_40;
                x2 = stack_58;
            }
            *(void*)(x0 + 0x28) = x4;
        }
    }
    stack_30 = x4;
    while (true) {
label_34a080:
        sub_30b8d0(x1);
        x0 = stack_40;
        x1 = x0 + 16;
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x4 = 1;
            while (true) {
                __asm("ldaxr w5, [x1]");
                x5 += x4;
                __asm("stlxr w27, w5, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x4 = 1;
            __asm("ldaddal w4, w5, [x1]");
            x5 += x4;
        }
    }
label_34a1f8:
    x0 = stack_38;
    x2 = *(void*)(x0 + 0x30);
    if (x2 > 0) {
        x3 = stack_30;
        x2 = stack_70;
        sub_364020(x2 - x3, x2 + 3);
        x0 = stack_38;
    }
    sub_337a50();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_34a07c:
    x1 = stack_40;
    goto label_34a080;
    x4 = stack_58;
    while (true) {
        w5 = *(void*)(x4);
        if (w5 == 0) {
            break;
        } else {
            x6 = x5 - 1;
            w7 = *(uint64_t*)0x6e65b0;
            if (((w7 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x4]");
                    if (w27 != w5) {
                        break;
                    } else {
                        __asm("stlxr w27, w6, [x4]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x7, eq");
            } else {
                __asm("sxtw x27, w5");
                __asm("casal w27, w6, [x4]");
                __asm("cset x7, eq");
            }
            if (((w7 >> 0) & 1) != 0) break;
            continue;
        }
        break;
    }
    if (w5 != 0) {
        w2 = *(uint64_t*)0x6e65b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = -1;
            while (true) {
                __asm("ldaxr w3, [x1]");
                x3 += x2;
                __asm("stlxr w27, w3, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x2 = -1;
            __asm("ldaddal w2, w3, [x1]");
            x3 += x2;
        }
        sub_30bda0();
    } else {
        sub_34a510(x0, x4, stack_38, stack_60);
        x4 = stack_70;
        x4 += 4;
        x0 += 0x350;
        sub_3651c0(x0, stack_40, stack_78, 5);
        x0 = stack_38;
        w4 = *(void*)(x0 + 0x38);
        if (w4 == 0) {
            x2 = stack_58;
            while (true) {
                w3 = *(void*)(x2);
                if (w3 == 0) {
                    break;
                } else {
                    x4 = x3 - 1;
                    w5 = *(uint64_t*)0x6e65b0;
                    if (((w5 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr w27, [x2]");
                            if (w27 != w3) {
                                break;
                            } else {
                                __asm("stlxr w27, w4, [x2]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x5, eq");
                    } else {
                        __asm("sxtw x27, w3");
                        __asm("casal w27, w4, [x2]");
                        __asm("cset x5, eq");
                    }
                    if (((w5 >> 0) & 1) != 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x3, ne");
        } else {
            x2 = stack_58;
            x3 = 1;
        }
        if (((w3 >> 0) & 1) == 0) {
            goto label_34a07c;
        } else {
            goto label_34a1b4;
        }
    }
    goto label_34a1f8;
}

