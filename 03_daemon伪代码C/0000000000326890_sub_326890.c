// sub_326890 at 0x326890, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_326890()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x6 = 0x10188;
    x6 = x0 + x6;
    x7 = *(void*)(x6);
    x8 = -0x8000000000000000;
    if (x7 >= x8 /* unsigned */) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_98 = x0;
        stack_a0 = x1;
        stack_80 = x6;
        x7 = *(void*)(x28 + 0x30);
        x9 = *(void*)(x7 + 0x108);
        x9 += 1;
        *(void*)(x7 + 0x108) = w9;
        x7 = *(void*)(x28 + 0x30);
        stack_60 = x7;
        w9 = *(uint64_t*)0x6bd530;
        if (((w9 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            x6 = stack_80;
            x7 = stack_60;
            x8 = -0x8000000000000000;
            x2 = x1;
            x3 = x0;
            x0 = stack_98;
            x1 = stack_a0;
        } else {
            x2 = xzr;
            x3 = xzr;
        }
        if (x2 != 0) {
            stack_58 = x3;
            sub_359ce0(x3, x2);
            x2 = stack_58;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x6 = x2 + 0x320;
                *(void*)(x6) = wzr;
            } else {
                x6 = x3 - 1;
                *(void*)(x2 + 0x350) = w6;
            }
            x6 = *(void*)(x2 + 0x108);
            x7 = x6 - 1;
            *(void*)(x2 + 0x108) = w7;
            if (w6 != 1) {
label_326998:
                x6 = -0x522;
            } else {
                w6 = *(void*)(x28 + 0xb1);
                if (((w6 >> 0) & 1) == 0) {
                    goto label_326998;
                } else {
                    x6 = -0x522;
                    *(void*)(x28 + 16) = x6;
                }
            }
            x0 = stack_98;
            x1 = stack_a0;
            x6 = stack_80;
            x7 = stack_60;
            x8 = -0x8000000000000000;
        }
        x27 = x0 + 0x2a0;
        x27 += 0x10000;
        x9 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        stack_50 = x2;
        stack_70 = x9;
        x27 = x0 + 0x10000;
        x3 = *(void*)(x27 + 0x2b0);
        stack_40 = x3;
        x4 = xzr;
        while (true) {
            if (x1 == 0) {
                break;
            } else {
                x10 = 0x10190;
                x10 = x0 + x10;
                x11 = *(void*)(x10);
                if (x11 == 0) {
                    w11 = *(uint64_t*)0x6e55b0;
                    if (((w11 >> 0) & 1) == 0) {
                        x11 = 0x200;
                        while (true) {
                            __asm("ldaxr x12, [x6]");
                            x12 += x11;
                            __asm("stlxr w27, x12, [x6]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x11 = 0x200;
                        __asm("ldaddal x11, x12, [x6]");
                        x12 += x11;
                    }
                    x12 -= 0x200;
                    if (x2 <= ((uint64_t)x12 >> 13) /* unsigned */) {
                        goto label_326b44;
                    } else {
                        stack_38 = x1;
                        stack_78 = x10;
                        if (((w4 >> 0) & 1) == 0) {
                            stack_48 = x12;
                            sub_30b8d0();
                            x0 = stack_98;
                            x2 = stack_50;
                            x3 = stack_40;
                            x9 = stack_70;
                            x12 = stack_48;
                        }
                        x0 = sub_326c40(x0, x9, x2, x3, x12, 0x200);
                        x6 = stack_38;
                        if (x0 > x6 /* unsigned */) {
                            x6 = x0 - x6;
                            w7 = *(uint64_t*)0x6e55b0;
                            if (((w7 >> 0) & 1) == 0) {
                                x7 = stack_78;
                                while (true) {
                                    __asm("ldaxr x8, [x7]");
                                    x8 += x6;
                                    __asm("stlxr w27, x8, [x7]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                x7 = stack_78;
                                __asm("ldaddal x6, x8, [x7]");
                                x8 += x6;
                            }
                            x6 = xzr;
                        } else {
                            x6 -= x0;
                        }
                        x0 = stack_98;
                        x2 = stack_50;
                        x3 = stack_40;
                        x7 = stack_60;
                        x8 = -0x8000000000000000;
                        x9 = stack_70;
                        x10 = x6;
                        x4 = 1;
                        x6 = stack_80;
label_3269e4:
                        x1 = x10;
                        continue;
                    }
                    break;
                } else {
                    __asm("csel x12, x1, x11, hi");
                    x13 = x11 - x12;
                    w14 = *(uint64_t*)0x6e55b0;
                    if (((w14 >> 0) & 1) == 0) {
                        while (true) {
                            __asm("ldaxr x27, [x10]");
                            if (x27 != x11) {
                                break;
                            } else {
                                __asm("stlxr w27, x13, [x10]");
                                if (x27 == 0) break;
                                continue;
                            }
                            break;
                        }
                        __asm("cset x14, eq");
                    } else {
                        x27 = x11;
                        __asm("casal x27, x13, [x10]");
                        __asm("cset x14, eq");
                    }
                    x10 = x1 - x12;
                    __asm("csel x10, x10, x1, ne");
                    goto label_3269e4;
                }
                break;
            }
            break;
        }
label_326b4c:
        if (((w4 >> 0) & 1) != 0) {
            sub_30bda0();
            x7 = stack_60;
        }
        w2 = *(uint64_t*)0x6bd530;
        if (((w2 >> 0) & 1) != 0) {
            sub_3596d0();
            x7 = stack_60;
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            sub_359e50(x0);
            x2 = stack_68;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x0 = x2 + 0x320;
                *(void*)(x0) = wzr;
            } else {
                x0 = x3 - 1;
                *(void*)(x2 + 0x350) = w0;
            }
            x0 = *(void*)(x2 + 0x108);
            x1 = x0 - 1;
            *(void*)(x2 + 0x108) = w1;
            if (w0 != 1) {
label_326be4:
                x0 = -0x522;
            } else {
                w0 = *(void*)(x28 + 0xb1);
                if (((w0 >> 0) & 1) == 0) {
                    goto label_326be4;
                } else {
                    x0 = -0x522;
                    *(void*)(x28 + 16) = x0;
                }
            }
            x7 = stack_60;
        }
        x0 = *(void*)(x7 + 0x108);
        x1 = x0 - 1;
        *(void*)(x7 + 0x108) = w1;
        if (w0 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_326b44:
    *(void*)(x6) = x8;
    goto label_326b4c;
}

