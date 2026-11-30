// sub_30eff0 at 0x30eff0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30eff0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_70 = x30;
    stack_8 = x29;
    x5 = x1 | x0;
    x5 = x2 | x5;
    if ((x5 & 7) != 0) {
        sub_365130("", 0x28);
        __halt(); /* stops here */
    } else {
        w5 = *(uint64_t*)0x6e6aa0;
        if (((w5 >> 0) & 1) == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("lsr x5, x0, #0x1a");
            if (x5 < 0x400000 /* unsigned */) {
                x6 = *(uint64_t*)0x6d9f78;
                x27 = *(void*)(x6);
                x5 = *(void*)(x6 + (x5 << 3));
                if (x5 == 0) {
                    x5 = xzr;
                } else {
                    __asm("lsr x6, x0, #0xa");
                    x6 &= 0xfff8;
                    x5 = *(void*)(x5 + x6);
                }
            } else {
                x5 = xzr;
            }
            if (x5 != 0) {
                x4 = x5 + 0x63;
                w4 = *(void*)(x4);
                __asm("ubfx x4, x4, #0x0, #0x8");
                if (w4 != 1) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x4 = *(void*)(x5 + 0x18);
                    if (x0 < x4 /* unsigned */) {
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x4 = *(void*)(x5 + 0x70);
                        if (x0 < x4 /* unsigned */) {
                            stack_78 = x0;
                            stack_80 = x1;
                            stack_88 = x2;
                            x4 = *(void*)(x28 + 0x30);
                            x4 = *(void*)(x4 + 0xd0);
                            stack_60 = x4;
                            x27 = *(void*)(x4);
                            if (x3 == 0) {
                                sub_30ea60(x5, x0);
                            } else {
                                sub_30ebe0(x5, x3, x0);
                            }
                            x4 = stack_80;
                            if (x4 == 0) {
                                while (true) {
                                    x5 = stack_88;
                                    x6 = stack_78;
                                    sub_30ec60(x0, x1, x2, x3, x5 + x6);
                                    if (x4 == 0) {
                                        break;
                                    } else {
                                        x5 = stack_60;
                                        x27 = x5 + 0x550;
                                        x27 += 0x2000;
                                        x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
                                        x6 += 8;
                                        if (x7 < x6 /* unsigned */) {
                                            sub_330a60(x0, x1, x2, x3, x4);
                                            x0 = stack_30;
                                            x1 = stack_38;
                                            x2 = stack_40;
                                            x3 = stack_58;
                                            x4 = stack_50;
                                            x5 = stack_60;
                                        }
                                        x6 = *(void*)(x5 + 0x2550);
                                        x7 = x6;
                                        x7 += 8;
                                        *(void*)(x5 + 0x2550) = x7;
                                        x7 = *(void*)(x4);
                                        *(void*)(x6) = x7;
                                        continue;
                                    }
                                    break;
                                }
                            } else {
                                while (true) {
                                    x5 = stack_88;
                                    x6 = stack_78;
                                    sub_30ec60(x0, x1, x2, x3, x5 + x6);
                                    if (x4 == 0) {
                                        break;
                                    } else {
                                        x5 = stack_78;
                                        x6 = x4 - x5;
                                        x7 = stack_80;
                                        x6 = x7 + x6;
                                        x8 = stack_60;
                                        x27 = x8 + 0x550;
                                        x27 += 0x2000;
                                        x9 = *(void*)(x27)[0]; x10 = *(void*)(x27)[1];
                                        x9 += 16;
                                        if (x10 < x9 /* unsigned */) {
                                            sub_330a60(x0, x1, x2, x3, x4, x5, x6);
                                            x0 = stack_30;
                                            x1 = stack_38;
                                            x2 = stack_40;
                                            x3 = stack_58;
                                            x4 = stack_50;
                                            x5 = stack_78;
                                            x6 = stack_48;
                                            x7 = stack_80;
                                            x8 = stack_60;
                                        }
                                        x9 = *(void*)(x8 + 0x2550);
                                        x10 = x9;
                                        x10 += 16;
                                        *(void*)(x8 + 0x2550) = x10;
                                        x10 = *(void*)(x4);
                                        *(void*)(x9) = x10;
                                        x6 = *(void*)(x6);
                                        *(void*)(x9 + 8) = x6;
                                        continue;
                                    }
                                    break;
                                }
                            }
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        }
                    }
                }
            } else {
                x5 += 0xb90;
                x6 = *(uint64_t*)0x6b9b90;
                if (x6 == 0) {
                    x7 = xzr;
                    x6 = xzr;
                } else {
                    x6 = *(void*)(x6)[0]; x7 = *(void*)(x6)[1];
                }
                x3 = xzr;
                while (true) {
                    if (x7 <= x3) {
                        goto label_30f28c;
                    } else {
                        x8 = *(void*)(x6 + (x3 << 3));
                        x9 = *(void*)(x8 + 0xd0);
                        if (x0 < x9 /* unsigned */) {
label_30f24c:
                            x3 += 1;
                            continue;
                        } else {
                            x10 = *(void*)(x8 + 0xd8);
                            if (x0 >= x10 /* unsigned */) {
                                goto label_30f24c;
                            } else {
                                break;
                            }
                        }
                    }
                }
                sub_30fb50(x0, x1, x2, x0 - x9, *(void*)(x8 + 0x228));
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_30f28c:
    x5 = *(void*)(x5);
    if (x5 == 0) {
        x6 = xzr;
        x5 = xzr;
    } else {
        x5 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
    }
    x3 = xzr;
    while (true) {
        if (x6 <= x3) {
            goto label_30f2ec;
        } else {
            x7 = *(void*)(x5 + (x3 << 3));
            x8 = *(void*)(x7 + 0xe0);
            if (x0 < x8 /* unsigned */) {
label_30f2ac:
                x3 += 1;
                continue;
            } else {
                x9 = *(void*)(x7 + 0xe8);
                if (x0 >= x9 /* unsigned */) {
                    goto label_30f2ac;
                } else {
                    break;
                }
            }
        }
    }
    sub_30fb50(x0, x1, x2, x0 - x8, *(void*)(x7 + 0x238));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_30f2ec:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

