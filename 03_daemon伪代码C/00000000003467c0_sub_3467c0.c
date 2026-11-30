// sub_3467c0 at 0x3467c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3467c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_346d10:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_346824:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x5 = xzr;
    x6 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        goto label_346824;
    } else {
        x7 = *(void*)(x0 + 0x60);
        x8 = *(void*)(x0);
        if (x8 == x7) {
label_34684c:
            stack_58 = x0;
            stack_60 = x1;
            stack_38 = x7;
            while (true) {
                x8 = x0 + 8;
                x9 = *(void*)(x8);
                x10 = x9 - x7;
                __asm("sbfx x10, x10, #0x0, #0x1e");
                if (x10 != 0) {
                    x8 = *(void*)(x0 + 0x30)[0]; x11 = *(void*)(x0 + 0x30)[1];
                    if (w11 == 0) {
label_346b60:
                        sub_333200();
label_346b64:
                        x9 = *(void*)(x10);
                        x11 = *(void*)(x8);
label_346b74:
                        if (w9 == 0) {
                            x11 = xzr;
                        } else {
                            __asm("lsr x12, x9, #0x20");
                            x12 += 1;
                            __asm("lsl x12, x12, #0x20");
                            w13 = *(uint64_t*)0x6e55b0;
                            if (((w13 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxr x27, [x10]");
                                    if (x27 != x9) {
                                        break;
                                    } else {
                                        __asm("stlxr w27, x12, [x10]");
                                        if (x27 == 0) break;
                                        continue;
                                    }
                                    break;
                                }
                                __asm("cset x13, eq");
                            } else {
                                x27 = x9;
                                __asm("casal x27, x12, [x10]");
                                __asm("cset x13, eq");
                            }
                            if (((w13 >> 0) & 1) == 0) {
                                goto label_346b64;
                            } else {
                            }
                        }
                        if (w9 == 0) {
                            continue;
                        } else {
                            goto label_346bcc;
                        }
                    } else {
                        __asm("udiv w12, w7, w11");
                        w12 *= w11;
                        if (x12 > x11 /* unsigned */) {
label_346b5c:
                            sub_36bea0();
                            goto label_346b60;
                        } else {
                            x13 = x11 - x12;
                            x14 = *(void*)(x0 + 0x40);
                            x15 = x12 - x14;
                            x15 = x12 & ((int64_t)x15 >> 63);
                            x16 = x14 - x12;
                            x17 = x8 + (x15 << 3);
                            if (x10 >= x13) {
                                x12 += x10;
                                x10 = x12 - x11;
label_3469f8:
                                if (x13 == 0) {
label_346b50:
                                    sub_36bea0();
label_346b54:
                                    sub_36bea0(x16);
                                    goto label_346b5c;
                                } else {
                                    x12 = *(void*)(x8 + (x15 << 3));
                                    if (x12 != 0) {
                                        x14 = x16;
                                        x10 = x13;
                                        x8 = x17;
                                        x13 = xzr;
label_346a30:
                                        __asm("lsr x9, x9, #0x22");
                                        x9 -= ((uint64_t)x7 >> 34);
                                        __asm("sbfx x9, x9, #0x0, #0x1e");
                                        if (x9 == 0) {
label_346b3c:
                                            sub_365130("", 0x3c);
label_346b4c:
                                            sub_36bea0();
                                            goto label_346b50;
                                        } else {
                                            x11 = *(void*)(x0 + 0x48)[0]; x12 = *(void*)(x0 + 0x48)[1];
                                            if (w12 == 0) {
label_346b38:
                                                sub_333200();
                                                goto label_346b3c;
                                            } else {
                                                __asm("lsr x15, x7, #0x22");
                                                __asm("udiv w16, w15, w12");
                                                w15 = w16 * w12;
                                                if (x15 > x12 /* unsigned */) {
label_346b34:
                                                    sub_36bea0();
                                                    goto label_346b38;
                                                } else {
                                                    x12 -= x15;
                                                    x16 = *(void*)(x0 + 0x58);
                                                    x17 = x15 - x16;
                                                    x17 = x15 & ((int64_t)x17 >> 63);
                                                    x5 = x16 - x15;
                                                    x3 = x11 + (x17 << 3);
                                                    if (x9 >= x12) {
                                                        x9 = x12;
label_346a8c:
                                                        x1 = xzr;
                                                        x2 = xzr;
                                                        while (true) {
                                                            if (x1 >= x10) {
                                                                goto label_346acc;
                                                            } else {
                                                                if (/* AboveEq */ flags) {
                                                                    goto label_346b2c;
                                                                } else {
                                                                    x11 = *(void*)(x8 + (x1 << 3));
                                                                    if (x11 == 0) {
                                                                        goto label_346acc;
                                                                    } else {
                                                                        if (x2 >= x9) {
                                                                            goto label_346acc;
                                                                        } else {
                                                                            x12 = x1 + x11;
                                                                            if (x10 >= x12 /* unsigned */) {
                                                                                x1 = x11 + x1;
                                                                                x2 += 1;
                                                                                continue;
                                                                            } else {
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
label_346b1c:
                                                        sub_365130("", 0x30);
label_346b2c:
                                                        sub_36bea0();
label_346b30:
                                                        sub_36bea0();
                                                        goto label_346b34;
                                                    } else {
                                                        if (x9 <= x5 /* unsigned */) {
                                                            goto label_346a8c;
                                                        } else {
                                                            goto label_346b30;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (x10 >= x11) {
                                            x10 = x11;
                                            goto label_346a30;
                                        } else {
                                            if (x10 <= x14 /* unsigned */) {
                                                goto label_346a30;
                                            } else {
                                                goto label_346b4c;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (x10 > x16 /* unsigned */) {
                                    goto label_346b54;
                                } else {
                                    x13 = x10;
                                    goto label_3469f8;
                                }
                            }
                        }
                    }
                } else {
                    x10 = x0 + 16;
                    x11 = *(void*)(x10);
                    if (w11 == 0) {
                        x10 = x0 + 0x20;
                        w10 = *(void*)(x10);
                        if (w10 != 0) {
                            goto label_346980;
                        } else {
                            if (((x9 >> 33) & 1) == 0) {
                                if (x1 == 1) {
                                    break;
                                } else {
                                    x10 = x9 | 0x100000000;
                                    w11 = *(uint64_t*)0x6e55b0;
                                    if (((w11 >> 0) & 1) == 0) {
                                        while (true) {
                                            __asm("ldaxr x27, [x8]");
                                            if (x27 != x9) {
                                                break;
                                            } else {
                                                __asm("stlxr w27, x10, [x8]");
                                                if (x27 == 0) break;
                                                continue;
                                            }
                                            break;
                                        }
                                        __asm("cset x11, eq");
                                    } else {
                                        x27 = x9;
                                        __asm("casal x27, x10, [x8]");
                                        __asm("cset x11, eq");
                                    }
                                    if (((w11 >> 0) & 1) == 0) {
                                        continue;
                                    } else {
                                        x0 += 0x80;
                                        sub_30b6f0(x0, -1);
                                        x0 = stack_58;
                                        *(void*)(x0 + 0x80) = xzr;
                                        x1 = stack_60;
                                        x7 = stack_38;
                                        continue;
                                    }
                                }
                            } else {
                                x10 = x9 & -0x200000001;
                                w11 = *(uint64_t*)0x6e55b0;
                                if (((w11 >> 0) & 1) == 0) {
                                    while (true) {
                                        __asm("ldaxr x27, [x8]");
                                        if (x27 != x9) {
                                            break;
                                        } else {
                                            __asm("stlxr w27, x10, [x8]");
                                            if (x27 == 0) break;
                                            continue;
                                        }
                                        break;
                                    }
                                    __asm("cset x11, eq");
                                    continue;
                                } else {
                                    x27 = x9;
                                    __asm("casal x27, x10, [x8]");
                                    __asm("cset x11, eq");
                                    continue;
                                }
                            }
                        }
                    } else {
                        x8 = x0 + 0x18;
                        x9 = *(void*)(x10);
                        x11 = *(void*)(x8);
                        goto label_346b74;
                    }
                }
            }
            x0 = xzr;
            x1 = xzr;
            x2 = xzr;
            x3 = xzr;
            x4 = xzr;
            x5 = xzr;
            x6 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("lsr x9, x7, #0x22");
            x9 -= ((uint64_t)x8 >> 34);
            x10 = *(void*)(x0 + 0x50);
            if (w10 == 0) {
label_346d08:
                sub_333200();
                goto label_346d10;
            } else {
                __asm("lsr x8, x8, #0x22");
                __asm("udiv w11, w8, w10");
                w8 = w11 * w10;
                __asm("sbfx x9, x9, #0x0, #0x1e");
                x2 = xzr;
label_346ccc:
                if (x2 >= x9) {
                    *(void*)(x0) = x7;
                    goto label_34684c;
                } else {
                    x10 = *(void*)(x0 + 0x48)[0]; x11 = *(void*)(x0 + 0x48)[1];
                    if (x8 >= x11 /* unsigned */) {
                        sub_36bea0();
                        goto label_346d08;
                    } else {
                        w11 = *(uint64_t*)0x6e5aa0;
                        if (w11 != 0) {
                            x11 = *(void*)(x10 + (x8 << 3));
                            sub_36bbc0();
                            *(void*)(x25) = x11;
                        }
label_346cb4:
                        *(void*)(x10 + (x8 << 3)) = xzr;
                        x10 = x8 + 1;
                        x11 = *(void*)(x0 + 0x50);
                        x2 += 1;
                        __asm("csel x8, x10, xzr, ne");
                        goto label_346ccc;
                    }
                }
            }
        }
    }
label_346980:
    x0 = xzr;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x5 = xzr;
    x6 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_346acc:
    x9 = x13 + x1;
    x10 = x2 & 0x3fffffff;
    x10 += ((uint64_t)x7 >> 34);
    x7 += x9;
    x7 |= (x10 << 34);
    *(void*)(x0 + 0x60) = x7;
    if (x1 > x14 /* unsigned */) {
label_346b18:
        sub_36bea0();
        goto label_346b1c;
    } else {
        if (x2 > x5 /* unsigned */) {
            sub_36bea0();
            goto label_346b18;
        } else {
            x0 = x8;
            x4 = x2;
            x6 = xzr;
            x2 = x14;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_346bcc:
    x2 = *(void*)(x0 + 0x78);
    x7 = *(void*)(x0 + 0x68)[0]; x8 = *(void*)(x0 + 0x68)[1];
    if (x8 == 0) {
label_346cb0:
        sub_36bea0();
        goto label_346cb4;
    } else {
        x10 = *(void*)(x0 + 0x28);
        x10 += 3;
        *(void*)(x7) = x10;
        if (x8 <= 1 /* unsigned */) {
label_346cac:
            sub_36bea0();
            goto label_346cb0;
        } else {
            *(void*)(x7 + 8) = x11;
            x10 = *(void*)(x0 + 0x28);
            x11 = x10 + 2;
            if (x2 < x11 /* unsigned */) {
label_346ca8:
                sub_36bea0();
                goto label_346cac;
            } else {
                if (x11 < 2 /* unsigned */) {
label_346ca4:
                    sub_36bea0();
                    goto label_346ca8;
                } else {
                    x11 = x2 - 2;
                    x11 = xzr - x11;
                    __asm("asr x11, x11, #0x3f");
                    x11 &= 16;
                    x11 = x7 + x11;
                    if (!(/* Eq */ flags)) {
                        stack_28 = x8;
                        stack_20 = x9;
                        __asm("lsl x1, x10, #0x3");
                        sub_36bf00(x11, x1, x2, x3, x4, x5, x6, x7);
                        x0 = stack_58;
                        x2 = stack_30;
                        x7 = stack_40;
                        x8 = stack_28;
                        x9 = stack_20;
                    }
                    x10 = *(void*)(x0 + 0x28);
                    x10 += 2;
                    if (x8 <= x10 /* unsigned */) {
label_346ca0:
                        sub_36bea0();
                        goto label_346ca4;
                    } else {
                        w8 = w9;
                        *(void*)(x7 + (x10 << 3)) = x8;
                        x8 = *(void*)(x0 + 0x28);
                        x1 = x8 + 3;
                        if (x2 < x1 /* unsigned */) {
                            sub_36bea0();
                            goto label_346ca0;
                        } else {
                            x0 = x7;
                            x3 += 0xb50;
                            x4 = 1;
                            x5 = x4;
                            x6 = xzr;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                }
            }
        }
    }
}

