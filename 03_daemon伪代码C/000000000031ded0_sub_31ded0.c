// sub_31ded0 at 0x31ded0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ded0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31e1a0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31dff4:
    x3 = *(void*)(x1 + 0x840);
    x4 += 0xa00;
    w2 = *(void*)(x4 + (x2 << 1));
    x2 = x3 + x2;
    *(void*)(x1 + 0x840) = x2;
    x0 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e55b3;
    if (((w2 >> 0) & 1) != 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("lsr x2, x0, #0x1a");
        if (x2 < 0x400000 /* unsigned */) {
            x3 = *(uint64_t*)0x6d8f78;
            x27 = *(void*)(x3);
            x2 = *(void*)(x3 + (x2 << 3));
        } else {
            x2 = xzr;
        }
        if (x2 == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("ubfx x3, x0, #0x10, #0xa");
            __asm("ubfx x4, x0, #0xd, #0x3");
            x5 = 1;
            __asm("lsl x4, x5, x4");
            x6 = 0x10c00;
            x2 += x6;
            w2 = *(void*)(x2 + x3);
            x2 &= x4;
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 == 0) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x2 = x0 & -0x2000;
                x3 = 0x1f80;
                x3 = x2 + x3;
                w4 = *(void*)(x3 + 0x7f);
                __asm("ubfx x4, x4, #0x1, #0x7");
                __asm("sxtb x4, w4");
                x6 = x0 - x2;
                if (x4 >= 0x44 /* unsigned */) {
label_31e194:
                    sub_36bea0(0x44);
                    goto label_31e1a0;
                } else {
                    x7 += 0x8a0;
                    w4 = *(void*)(x7 + (x4 << 2));
                    x4 = x6 * x4;
                    __asm("ubfx x6, x4, #0x20, #0x3");
                    __asm("ubfx x7, x4, #0x23, #0xd");
                    __asm("lsl x5, x5, x6");
                    if (x7 >= 0x3f /* unsigned */) {
label_31e18c:
                        sub_36bea0(0x3f);
                        goto label_31e194;
                    } else {
                        x6 = x3 + 0x40;
                        x6 = x7 + x6;
                        w7 = *(void*)(x6);
                        x7 = x5 & x7;
                        __asm("ubfx x7, x7, #0x0, #0x8");
                        if (w7 != 0) {
                            x0 = 1;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            w7 = *(uint64_t*)0x6e55b0;
                            if (((w7 >> 0) & 1) == 0) {
                                while (true) {
                                    __asm("ldaxrb w8, [x6]");
                                    x7 = x8 | x5;
                                    __asm("stlxrb w27, w7, [x6]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                __asm("ldsetalb w5, w7, [x6]");
                            }
                            w5 = *(void*)(x3 + 0x7f);
                            if (((w5 >> 0) & 1) == 0) {
                                x0 = sub_31dd40(x3, x1, x2, x3, x4);
                                if (((w0 >> 0) & 1) == 0) {
                                    x0 = 1;
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    x2 = stack_40;
                                    x27 = *(void*)(x2);
                                    x3 = stack_20;
                                    __asm("lsr x3, x3, #0x20");
                                    __asm("ubfx x2, x3, #0x0, #0x10");
                                    x3 = stack_18;
                                    x0 = sub_31e310(x2 + 0x18, x3 | x2);
                                    if (((w0 >> 0) & 1) == 0) {
                                        x0 = 1;
                                        x0 = 1;
                                        x29 = stack_8;
                                        x30 = stack_0;
                                        return x0;
                                    } else {
                                        w1 = *(uint64_t*)0x6e6600;
                                        if (w1 != 1) {
                                            x0 = 1;
                                            x3 = stack_40;
label_31e11c:
                                            *(void*)(x3 + 0x850) = w0;
                                            x0 = 1;
                                            x29 = stack_8;
                                            x30 = stack_0;
                                            return x0;
                                        } else {
                                            x27 += 0x9d8;
                                            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                            x3 = stack_40;
                                            x4 = *(void*)(x3);
                                            x5 = x4 & 0x1f;
                                            __asm("ubfx x4, x4, #0x5, #0x1b");
                                            x6 = 1;
                                            __asm("lsl x5, x6, x5");
                                            if (x2 <= x4 /* unsigned */) {
label_31e180:
                                                sub_36bea0();
label_31e184:
                                                sub_36bea0(0x44);
                                                goto label_31e18c;
                                            } else {
                                                x1 += (x4 << 2);
                                                w1 = *(void*)(x1);
                                                if ((w1 & w5) != 0) {
label_31e108:
                                                    x0 = 1;
                                                    *(void*)(x3 + 0x851) = w0;
                                                    goto label_31e11c;
                                                } else {
                                                    x27 += 0x9d8;
                                                    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                                                    x4 = *(void*)(x3);
                                                    __asm("sbfx x5, x4, #0x1f, #0x1");
                                                    x5 = x4 + ((uint64_t)x5 >> 27);
                                                    __asm("sbfx x7, x5, #0x5, #0x1b");
                                                    x4 -= (x7 << 5);
                                                    if (((w4 >> 31) & 1) != 0) {
label_31e17c:
                                                        sub_3331a0();
                                                        goto label_31e180;
                                                    } else {
                                                        __asm("sbfx x5, x5, #0x5, #0x1b");
                                                        __asm("lsl x4, x6, x4");
                                                        if (x2 <= x5 /* unsigned */) {
                                                            sub_36bea0();
                                                            goto label_31e17c;
                                                        } else {
                                                            x1 += (x5 << 2);
                                                            w2 = *(uint64_t*)0x6e65b0;
                                                            if (((w2 >> 0) & 1) == 0) {
                                                                while (true) {
                                                                    __asm("ldaxr w5, [x1]");
                                                                    x2 = x5 | x4;
                                                                    __asm("stlxr w27, w2, [x1]");
                                                                    if (x27 == 0) break;
                                                                }
                                                            } else {
                                                                __asm("ldsetal w4, w2, [x1]");
                                                            }
                                                            goto label_31e108;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                x27 = *(void*)(x1);
                                __asm("ubfx x2, x5, #0x1, #0x7");
                                __asm("sxtb x2, w2");
                                if (x2 >= 0x44 /* unsigned */) {
                                    goto label_31e184;
                                } else {
                                    goto label_31dff4;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

