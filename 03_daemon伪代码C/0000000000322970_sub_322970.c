// sub_322970 at 0x322970, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322970()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322bac:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_3229dc:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x2 = x0 + 0x30;
    if (((w1 >> 0) & 1) != 0) {
        x2 = x0 + 0x38;
    }
    x3 = *(void*)(x2);
    if (((x3 >> 63) & 1) == 0) {
        x4 = x3;
    } else {
        x4 = xzr - x3;
    }
    x5 = *(uint64_t*)0x6e57d8;
    if (x4 == x5) {
        goto label_3229dc;
    } else {
        x5 = x0 + 0x28;
        w6 = *(void*)(x0 + 0x48);
        x5 = *(void*)(x5);
        __asm("lsr x7, x4, #0x16");
        while (true) {
            if (x5 > x7 /* unsigned */) {
                goto label_322ad8;
            } else {
                x8 = *(void*)(x0)[0]; x9 = *(void*)(x0)[1];
                if (x7 >= x9 /* unsigned */) {
                    goto label_322ba4;
                } else {
                    x8 += (x7 << 3);
                    x8 = *(void*)(x8);
                    __asm("ubfx x9, x8, #0x1a, #0x1");
                    if (w9 == 0) {
label_3229f0:
                        x7 -= 1;
                        continue;
                    } else {
                        if (((w1 >> 0) & 1) != 0) {
                            break;
                        } else {
                            __asm("lsr x9, x8, #0x20");
                            if (w6 != w9) {
                                __asm("ubfx x9, x8, #0x0, #0x10");
                                __asm("cset x8, lo");
                            } else {
                                __asm("ubfx x9, x8, #0x0, #0x10");
                                if (w9 >= 0x1f0 /* unsigned */) {
                                    x8 = xzr;
                                } else {
                                    __asm("ubfx x8, x8, #0x10, #0xa");
                                    __asm("cset x8, lo");
                                }
                            }
                            if (((w8 >> 0) & 1) == 0) {
                                goto label_3229f0;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (x7 == ((uint64_t)x4 >> 22)) {
            __asm("ubfx x1, x4, #0xd, #0x9");
            x0 = x7;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("lsl x5, x7, #0x16");
            x5 += 0x3fe000;
            if (((x3 >> 63) & 1) != 0) {
                x3 = xzr - x4;
                w4 = *(uint64_t*)0x6e55b0;
                if (((w4 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr x27, [x2]");
                        if (x27 != x3) {
                            break;
                        } else {
                            __asm("stlxr w27, x5, [x2]");
                            if (x27 == 0) break;
                            continue;
                        }
                        break;
                    }
                    __asm("cset x4, eq");
                } else {
                    x27 = x3;
                    __asm("casal x27, x5, [x2]");
                    __asm("cset x4, eq");
                }
            } else {
                while (true) {
                    x3 = *(void*)(x2);
                    if (x3 < x5) {
                        break;
                    } else {
                        w4 = *(uint64_t*)0x6e55b0;
                        if (((w4 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr x27, [x2]");
                                if (x27 != x3) {
                                    break;
                                } else {
                                    __asm("stlxr w27, x5, [x2]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x4, eq");
                        } else {
                            x27 = x3;
                            __asm("casal x27, x5, [x2]");
                            __asm("cset x4, eq");
                        }
                        if (((w4 >> 0) & 1) == 0) {
                            continue;
                        } else {
                            goto label_322ba0;
                        }
                        break;
                    }
                    break;
                }
            }
label_322b40:
            x0 = x7;
            x1 = 0x1ff;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_322ad8:
    while (true) {
        x3 = *(void*)(x2);
        if (((x3 >> 63) & 1) != 0) {
            break;
        } else {
            x4 = *(uint64_t*)0x6e57d8;
            w5 = *(uint64_t*)0x6e55b0;
            if (((w5 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x27, [x2]");
                    if (x27 != x3) {
                        break;
                    } else {
                        __asm("stlxr w27, x4, [x2]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x5, eq");
            } else {
                x27 = x3;
                __asm("casal x27, x4, [x2]");
                __asm("cset x5, eq");
            }
            if (((w5 >> 0) & 1) != 0) break;
            continue;
        }
        break;
    }
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_322ba0:
    goto label_322b40;
label_322ba4:
    sub_36bea0();
    goto label_322bac;
}

