// sub_34cf00 at 0x34cf00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34cf00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34d1a4:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_34cf8c:
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = -1;
        while (true) {
            __asm("ldaxr w2, [x5]");
            x2 += x1;
            __asm("stlxr w27, w2, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x1 = -1;
        __asm("ldaddal w1, w2, [x5]");
        x2 += x1;
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = x0 & 0x1f;
    x3 = 1;
    __asm("lsl x2, x3, x2");
    if (w0 >= 0x60 /* unsigned */) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        w4 = *(uint64_t*)0x6e55b0;
        if (((w4 >> 0) & 1) == 0) {
            x4 = 1;
            x5 += 0xefc;
            while (true) {
                __asm("ldaxr w6, [x5]");
                x6 += x4;
                __asm("stlxr w27, w6, [x5]");
                if (x27 == 0) break;
            }
        } else {
            x4 = 1;
            x5 += 0xefc;
            __asm("ldaddal w4, w6, [x5]");
            x6 += x4;
        }
        __asm("ubfx x4, x0, #0x5, #0x1b");
        x6 += 0xed4;
        x6 += (x4 << 2);
        w6 = *(void*)(x6);
        if ((w2 & w6) != 0) {
            while (true) {
                x6 += 0xec8;
                w7 = *(void*)(x6 + (x4 << 2));
                x6 += (x4 << 2);
                if ((w7 & w2) != 0) {
                    goto label_34d03c;
                } else {
                    x8 = x7 | x2;
                    w9 = *(uint64_t*)0x6e55b0;
                    if (((w9 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr w27, [x6]");
                            if (w27 != w7) {
                                break;
                            } else {
                                __asm("stlxr w27, w8, [x6]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x9, eq");
                    } else {
                        __asm("sxtw x27, w7");
                        __asm("casal w27, w8, [x6]");
                        __asm("cset x9, eq");
                    }
                    if (((w9 >> 0) & 1) != 0) break;
                    continue;
                }
            }
            while (true) {
                x2 += 0xef8;
                w4 = *(uint64_t*)0x6e6ef8;
                if (w4 != 0) {
                    if (w4 != 1) {
                        goto label_34d134;
                    } else {
                        w4 = *(uint64_t*)0x6e65b0;
                        if (((w4 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr w27, [x2]");
                                if (w27 != w3) {
                                    break;
                                } else {
                                    __asm("stlxr w27, wzr, [x2]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x4, eq");
                        } else {
                            __asm("sxtw x27, w3");
                            __asm("casal w27, wzr, [x2]");
                            __asm("cset x4, eq");
                        }
                        if (((w4 >> 0) & 1) != 0) {
                            goto label_34d124;
                        } else {
                            x4 = 2;
                            continue;
                        }
                    }
                } else {
                    w4 = *(uint64_t*)0x6e65b0;
                    if (((w4 >> 0) & 1) == 0) {
                        x4 = 2;
                        while (true) {
                            __asm("ldaxr w27, [x2]");
                            if (w27 != wzr) {
                                break;
                            } else {
                                __asm("stlxr w27, w4, [x2]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x6, eq");
                    } else {
                        x4 = 2;
                        w27 = wzr;
                        __asm("casal w27, w4, [x2]");
                        __asm("cset x6, eq");
                    }
                    if (((w6 >> 0) & 1) != 0) break;
                    continue;
                }
            }
label_34d13c:
            w1 = *(uint64_t*)0x6e65b0;
            if (((w1 >> 0) & 1) == 0) {
                x1 = -1;
                x2 += 0xefc;
                while (true) {
                    __asm("ldaxr w3, [x2]");
                    x3 += x1;
                    __asm("stlxr w27, w3, [x2]");
                    if (x27 == 0) break;
                }
            } else {
                x1 = -1;
                x2 += 0xefc;
                __asm("ldaddal w1, w3, [x2]");
                x3 += x1;
            }
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        } else {
            goto label_34cf8c;
        }
    }
label_34d03c:
    w1 = *(uint64_t*)0x6e65b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = -1;
        while (true) {
            __asm("ldaxr w2, [x5]");
            x2 += x1;
            __asm("stlxr w27, w2, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x1 = -1;
        __asm("ldaddal w1, w2, [x5]");
        x2 += x1;
    }
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
label_34d124:
    x0 += 0xec0;
    sub_30b390();
    goto label_34d13c;
label_34d134:
    if (w4 != 2) {
        sub_365130("", 0x1b);
        goto label_34d1a4;
    } else {
        goto label_34d13c;
    }
}

