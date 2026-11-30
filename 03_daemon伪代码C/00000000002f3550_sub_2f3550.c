// sub_2f3550 at 0x2f3550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f3550(int64_t x0, int64_t x2)
{
    if (x2 == x0) {
        __asm("cset x0, ne");
        __asm("cneg x0, x0, lo");
        return x0;
    } else {
        __asm("csel x6, x3, x1, lt");
        if (x6 == 0) {
            __asm("cset x0, ne");
            __asm("cneg x0, x0, lo");
            return x0;
        } else {
            x10 = x6 & -16;
            if (x10 == 0) {
                if (((w6 >> 3) & 1) == 0) {
                    if (((w6 >> 2) & 1) == 0) {
label_2f362c:
                        if (((w6 >> 1) & 1) == 0) {
label_2f3648:
                            if (((w6 >> 0) & 1) == 0) {
                                __asm("cset x0, ne");
                                __asm("cneg x0, x0, lo");
                                return x0;
                            } else {
                                w4 = *(void*)(x0);
                                w5 = *(void*)(x2);
                                if (w5 != w4) {
                                    x0 = 1;
                                    __asm("cneg x0, x0, hi");
                                    return x0;
                                } else {
                                    __asm("cset x0, ne");
                                    __asm("cneg x0, x0, lo");
                                    return x0;
                                }
                            }
                        } else {
                            w4 = *(void*)(x0);
                            w5 = *(void*)(x2);
                            if (w5 != w4) {
label_2f35c4:
                                __asm("rev x4, x4");
                                __asm("rev x5, x5");
                                x0 = 1;
                                __asm("cneg x0, x0, hi");
                                return x0;
                            } else {
                                x0 += 2;
                                x2 += 2;
                                goto label_2f3648;
                            }
                        }
                    } else {
                        w4 = *(void*)(x0);
                        w5 = *(void*)(x2);
                        if (w5 != w4) {
                            goto label_2f35c4;
                        } else {
                            x6 -= 4;
                            if (x6 == 0) {
                                __asm("cset x0, ne");
                                __asm("cneg x0, x0, lo");
                                return x0;
                            } else {
                                x0 += 4;
                                x2 += 4;
                                goto label_2f362c;
                            }
                        }
                    }
                } else {
                    x4 = *(void*)(x0);
                    x5 = *(void*)(x2);
                    if (x5 != x4) {
                        goto label_2f35c4;
                    } else {
                        x6 -= 8;
                        if (x6 == 0) {
                            __asm("cset x0, ne");
                            __asm("cneg x0, x0, lo");
                            return x0;
                        } else {
                            x0 += 8;
                            x2 += 8;
                            x6 -= 8;
label_2f35b4:
                            x4 = *(void*)(x0 + x6);
                            x5 = *(void*)(x2 + x6);
                            if (x5 == x4) {
                                __asm("cset x0, ne");
                                __asm("cneg x0, x0, lo");
                                return x0;
                            } else {
                                goto label_2f35c4;
                            }
                        }
                    }
                }
            } else {
                x10 += x0;
                while (true) {
                    x4 = *(void*)(x0)[0]; x8 = *(void*)(x0)[1];
                    x5 = *(void*)(x2)[0]; x9 = *(void*)(x2)[1];
                    if (x5 != x4) {
                        goto label_2f35c4;
                    } else {
                        if (x9 != x8) {
                            goto label_2f366c;
                        } else {
                            if (x0 == x10) break;
                            continue;
                        }
                    }
                }
                x6 &= 15;
                if (x6 == 0) {
                    __asm("cset x0, ne");
                    __asm("cneg x0, x0, lo");
                    return x0;
                } else {
                    x6 -= 8;
                    if (x6 < 0) {
                        goto label_2f35b4;
                    } else {
                        x4 = *(void*)(x0);
                        x5 = *(void*)(x2);
                        if (x5 != x4) {
                            goto label_2f35c4;
                        } else {
                            x6 -= 8;
                            goto label_2f35b4;
                        }
                    }
                }
            }
        }
    }
label_2f366c:
    __asm("rev x4, x8");
    __asm("rev x5, x9");
    x0 = 1;
    __asm("cneg x0, x0, hi");
    return x0;
}

