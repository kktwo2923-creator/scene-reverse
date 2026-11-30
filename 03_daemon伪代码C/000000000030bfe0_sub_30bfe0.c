// sub_30bfe0 at 0x30bfe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30bfe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0);
    x4 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x4 + 0x668);
    x6 = 0x5f89e29b87429bd1;
    x5 -= x6;
    x6 = -0x18fc812e5f4bd725;
    x6 ^= x5;
    __asm("umulh x7, x5, x6");
    x6 = x5 * x6;
    x6 ^= x7;
    *(void*)(x4 + 0x668) = x5;
    __asm("ubfx x4, x6, #0x1c, #0x4");
    if (((w1 >> 0) & 1) != 0) {
label_30c0c0:
        if (x2 != 0) {
            x5 = x3 & -0x400;
            if (x5 != 0) {
                x6 += 0xc60;
                x7 = x6 & -0x400;
                if (x7 != x5) {
                    x5 += 8;
                    x6 = x5;
                }
            } else {
                x6 = xzr;
            }
            x1 = x6;
            x5 = xzr;
            while (true) {
                x5 += 1;
                x7 = *(void*)(x6 + 0x290);
                if (x7 != 0) {
                    x6 = x7;
                    continue;
                } else {
                    break;
                }
                break;
            }
            stack_38 = x0;
            stack_20 = x4;
            stack_18 = x3;
            x3 = *(void*)(x1 + 0x298);
            x3 = x2 - x3;
            x4 = *(void*)(x6 + 0x298);
            *(void*)(x6 + 0x298) = x2;
            *(void*)(x1 + 0x298) = x2;
            x2 -= x4;
            x2 = x3 + x2;
            x2 += ((uint64_t)x2 >> 63);
            __asm("asr x2, x2, #0x1");
            x3 = *(void*)(x28 + 0x30);
            x27 = *(void*)(x3);
            sub_32eb60(x3 + 0x2a8, x2 * x5);
            x0 = stack_38;
            x3 = stack_18;
            x4 = stack_20;
        }
        x1 = xzr;
        while (true) {
label_30c118:
            x2 = x3 & -0x400;
            if (x2 != 0) {
                x5 += 0xc60;
                x6 = x5 & -0x400;
                if (x6 != x2) {
                    x5 = x2 + 8;
                }
            } else {
                x5 = xzr;
            }
        }
label_30c1e0:
        if (x5 != 0) {
            x0 = x5 + 0x530;
            w2 = *(uint64_t*)0x6e65b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = 1;
                while (true) {
                    __asm("ldaxr w3, [x0]");
                    x3 += x2;
                    __asm("stlxr w27, w3, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                x2 = 1;
                __asm("ldaddal w2, w3, [x0]");
                x3 += x2;
            }
            if (w3 == 0) {
                sub_3321e0(x0, 1);
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (w4 == 0) {
            while (true) {
label_30c074:
                if ((x3 & -0x400) == 0) {
                    goto label_30c0fc;
                } else {
                    if (((w3 >> 9) & 1) != 0) {
                        goto label_30c0fc;
                    } else {
                        x5 = x3 | 0x200;
                        w6 = *(uint64_t*)0x6e65b0;
                        if (((w6 >> 0) & 1) == 0) {
                            while (true) {
                                __asm("ldaxr x27, [x0]");
                                if (x27 != x3) {
                                    break;
                                } else {
                                    __asm("stlxr w27, x5, [x0]");
                                    if (x27 == 0) break;
                                    continue;
                                }
                                break;
                            }
                            __asm("cset x6, eq");
                        } else {
                            x27 = x3;
                            __asm("casal x27, x5, [x0]");
                            __asm("cset x6, eq");
                        }
                        if (((w6 >> 0) & 1) == 0) {
                            x3 = *(void*)(x0);
                            continue;
                        } else {
                            break;
                        }
                    }
                }
            }
            goto label_30c0c0;
        } else {
            if (((w3 >> 8) & 1) == 0) {
                goto label_30c074;
            } else {
                x5 += 0x5a0;
                if (x0 == x5) {
                    goto label_30c074;
                } else {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
label_30c0fc:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30c110:
    x3 = *(void*)(x0);
    x1 = x6;
    goto label_30c118;
    if (x1 == 0) {
        if (((w3 >> 8) & 1) == 0) {
label_30c168:
            x1 = x5;
        } else {
            x6 += 0x5a0;
            if (x0 != x6) {
                x1 = x5;
                x5 = xzr;
            } else {
                goto label_30c168;
            }
        }
        if (w4 != 0) {
            x6 = xzr;
        } else {
            x5 = x1;
            x6 = x5;
            while (true) {
                x7 = *(void*)(x1 + 0x290);
                x8 = x7;
                if (x7 != 0) {
                    x6 = x1;
                    x1 = x7;
                    continue;
                } else {
                    break;
                }
                break;
            }
            if (x5 == x1) {
                x6 = x1;
                x1 = xzr;
            } else {
                *(void*)(x6 + 0x290) = x8;
                x7 = *(void*)(x1 + 0x298);
                *(void*)(x6 + 0x298) = x7;
                x6 = x1;
            }
            x7 = x1;
            x1 = x5;
            x5 = x6;
            x6 = x7;
        }
    } else {
        x6 = x1;
        x1 = x5;
        x5 = x6;
    }
    if (x1 == x5) {
        x7 = *(void*)(x1 + 0x290);
        x2 = x7 & -0x400;
    }
    x7 = x3 & 0x1ff;
    x2 |= x7;
    w7 = *(uint64_t*)0x6e65b0;
    if (((w7 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x27, [x0]");
            if (x27 != x3) {
                break;
            } else {
                __asm("stlxr w27, x2, [x0]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x7, eq");
    } else {
        x27 = x3;
        __asm("casal x27, x2, [x0]");
        __asm("cset x7, eq");
    }
    if (((w7 >> 0) & 1) == 0) {
        goto label_30c110;
    }
    goto label_30c1e0;
}

