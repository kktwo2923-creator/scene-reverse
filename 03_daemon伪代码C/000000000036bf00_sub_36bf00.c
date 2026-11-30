// sub_36bf00 at 0x36bf00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36bf00(int64_t x1)
{
    if (x1 == 16) {
        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
        return x0;
    } else {
        if (/* Above */ flags) {
            x4 = xzr - x0;
            x4 &= 15;
            if (x4 != 0) {
                *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                x1 -= x4;
                x0 += x4;
            }
            if (x1 <= 0x3f) {
label_36bf70:
                x3 = x1 & 0x30;
                if (x3 != 0) {
                    if (w3 == 0x20) {
label_36bf88:
                        *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                    } else {
                        if (!(/* Lt */ flags)) {
                            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                            goto label_36bf88;
                        }
                    }
                    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                }
                x1 &= 15;
                if (x1 != 0) {
                    x0 += x1;
                    *(void*)(x0 - 16)[0] = xzr; *(void*)(x0 - 16)[1] = xzr;
                }
                return x0;
            } else {
                if (x1 < 0x80) {
label_36bfb0:
                    x0 -= 16;
                    x1 -= 0x40;
                    while (true) {
                        *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
                        *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
                        *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
                        *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
                        x1 -= 0x40;
                        if (x1 < 0) break;
                    }
                    x0 += 16;
                    if ((x1 & 0x3f) != 0) {
                        goto label_36bf70;
                    } else {
                        return x0;
                    }
                } else {
                    x5 = *(uint64_t*)0x6e58e8;
                    if (((w5 >> 31) & 1) != 0) {
                        goto label_36bfb0;
                    } else {
                        if (x5 != 0) {
label_36c040:
                            if (x1 < x5 /* unsigned */) {
                                goto label_36bfb0;
                            } else {
                                x6 = x5 - 1;
                                x4 = xzr - x0;
                                x4 &= x6;
                                if (x4 == 0) {
label_36c08c:
                                    x1 -= x5;
                                    while (true) {
                                        __asm("sys #0x3, c7, c4, #0x1, x0");
                                        x0 += x5;
                                        x1 -= x5;
                                        if (x1 < 0 /* unsigned */) break;
                                    }
                                    x1 &= x6;
                                    if (x1 != 0) {
                                        if (x1 >= 0x40 /* unsigned */) {
                                            goto label_36bfb0;
                                        } else {
                                            goto label_36bf70;
                                        }
                                    } else {
                                        return x0;
                                    }
                                } else {
                                    x3 = x1 - x4;
                                    __asm("ccmp x3, x5, #0xa, ge");
                                    if (x3 < 0) {
                                        goto label_36bfb0;
                                    } else {
                                        x1 = x3;
                                        while (true) {
                                            *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                            *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
                                            *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
                                            x4 -= 0x40;
                                            *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
                                            x0 += 0x40;
                                            if (x4 < 0) break;
                                        }
                                        x0 += x4;
                                        goto label_36c08c;
                                    }
                                }
                            }
                        } else {
                            __asm("mrs x3, s3_3_c0_c0_7");
                            if (((w3 >> 4) & 1) == 0) {
                                w9 = 4;
                                w5 = w3 & 15;
                                __asm("lsl w5, w9, w5");
                                *(uint64_t*)0x6e68e8 = w5;
                                x9 = x5 & 0x3f;
                                if (x9 != 0) {
                                    goto label_36bfb0;
                                } else {
                                    goto label_36c040;
                                }
                            } else {
                                w5 = -1;
                                *(uint64_t*)0x6e68e8 = w5;
                                goto label_36bfb0;
                            }
                        }
                    }
                }
            }
        } else {
            x7 = x0 + x1;
            if (((w1 >> 3) & 1) == 0) {
                if (((w1 >> 2) & 1) == 0) {
                    if (x1 != 0) {
                        *(void*)(x0) = wzr;
                        if (((w1 >> 1) & 1) != 0) {
                            *(void*)(x7 - 2) = wzr;
                        }
                    }
                    return x0;
                } else {
                    *(void*)(x0) = wzr;
                    *(void*)(x7 - 4) = wzr;
                    return x0;
                }
            } else {
                *(void*)(x0) = xzr;
                *(void*)(x7 - 8) = xzr;
                return x0;
            }
        }
    }
}

