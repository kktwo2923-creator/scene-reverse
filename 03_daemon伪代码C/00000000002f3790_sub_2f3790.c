// sub_2f3790 at 0x2f3790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_2f3790(int64_t x2)
{
    if (x2 == 0) {
        x0 = 1;
        return w0;
    } else {
        if (x1 == x0) {
            x0 = 1;
            return w0;
        } else {
            if (x2 == 1) {
label_2f38a8:
                w4 = *(void*)(x0);
                w5 = *(void*)(x1);
                if (x5 != x4) {
label_2f38c0:
                    w0 = wzr;
                    return w0;
                } else {
                    x0 = 1;
                    return w0;
                }
            } else {
                if (x2 < 16 /* unsigned */) {
label_2f3830:
                    if (((w2 >> 3) & 1) == 0) {
                        if (((w2 >> 2) & 1) == 0) {
                            if (((w2 >> 1) & 1) == 0) {
label_2f38a4:
                                if (((w2 >> 0) & 1) == 0) {
                                    x0 = 1;
                                    return w0;
                                } else {
                                    goto label_2f38a8;
                                }
                            } else {
                                w4 = *(void*)(x0);
                                w5 = *(void*)(x1);
                                if (x5 != x4) {
                                    w0 = wzr;
                                    return w0;
                                } else {
                                    goto label_2f38a4;
                                }
                            }
                        } else {
                            w4 = *(void*)(x0);
                            w5 = *(void*)(x1);
                            x5 ^= x4;
                            if (x5 != 0) {
                                w0 = wzr;
                                return w0;
                            } else {
                                x6 = x2 - 4;
                                w4 = *(void*)(x0 + x6);
                                w5 = *(void*)(x1 + x6);
                                x5 ^= x4;
                                if (x5 != 0) {
                                    w0 = wzr;
                                    return w0;
                                } else {
                                    x0 = 1;
                                    return w0;
                                }
                            }
                        }
                    } else {
                        x4 = *(void*)(x0);
                        x5 = *(void*)(x1);
                        x5 ^= x4;
                        if (x5 != 0) {
                            w0 = wzr;
                            return w0;
                        } else {
                            x6 = x2 - 8;
                            x4 = *(void*)(x0 + x6);
                            x5 = *(void*)(x1 + x6);
                            x5 ^= x4;
                            if (x5 != 0) {
                                w0 = wzr;
                                return w0;
                            } else {
                                x0 = 1;
                                return w0;
                            }
                        }
                    }
                } else {
                    x3 = x2 & -0x40;
                    if (x3 == 0) {
label_2f37fc:
                        x3 = x2 & -16;
                        if (x3 == 0) {
                            goto label_2f3830;
                        } else {
                            x6 = x0 + x3;
                            while (true) {
                                x4 = *(void*)(x0)[0]; x5 = *(void*)(x0)[1];
                                x7 = *(void*)(x1)[0]; x9 = *(void*)(x1)[1];
                                x7 ^= x4;
                                if (x7 != 0) {
                                    goto label_2f38c0;
                                } else {
                                    x9 ^= x5;
                                    if (x9 != 0) {
                                        goto label_2f38c0;
                                    } else {
                                        if (x6 == x0) break;
                                        continue;
                                    }
                                }
                            }
                            x2 &= 15;
                            if (x2 == 0) {
                                x0 = 1;
                                return w0;
                            } else {
                                goto label_2f3830;
                            }
                        }
                    } else {
                        x6 = x0 + x3;
                        while (true) {
                            __asm("ld1 {v0.2d, v1.2d, v2.2d, v3.2d}, [x0], #0x40");
                            __asm("ld1 {v4.2d, v5.2d, v6.2d, v7.2d}, [x1], #0x40");
                            __asm("cmeq v8.2d, v4.2d, v0.2d");
                            __asm("cmeq v9.2d, v5.2d, v1.2d");
                            __asm("cmeq v10.2d, v6.2d, v2.2d");
                            __asm("cmeq v11.2d, v7.2d, v3.2d");
                            0 &= 0;
                            0 &= 0;
                            0 &= 0;
                            __asm("mov x4, v8.d[0]");
                            __asm("mov x5, v8.d[1]");
                            if (x4 == 0) {
                                goto label_2f38c0;
                            } else {
                                if (x5 == 0) {
                                    goto label_2f38c0;
                                } else {
                                    if (!(/* Ne */ flags)) break;
                                    continue;
                                }
                            }
                        }
                        x2 &= 0x3f;
                        if (x2 == 0) {
                            x0 = 1;
                            return w0;
                        } else {
                            goto label_2f37fc;
                        }
                    }
                }
            }
        }
    }
}

