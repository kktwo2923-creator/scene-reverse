// sub_327490 at 0x327490, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327490()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_327b0c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_19 = w3;
            sub_36d420(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            w3 = stack_19;
            continue;
        }
    }
label_327560:
    x2 = xzr;
label_32766c:
    x7 += 0x968;
    x7 = *(uint64_t*)0x6e7968;
    x8 += 0xe04;
    w8 = *(uint64_t*)0x6e6e04;
    __asm("ubfx x8, x8, #0x0, #0x8");
    if (w8 == 0) {
        x8 += 0xa98;
        x8 = *(uint64_t*)0x6e6a98;
        x8 = x1 + x8;
        x10 = x8 - x7;
        __asm("csel x7, x10, xzr, lo");
        __asm("cset x8, lo");
    } else {
        x7 = xzr;
        x8 = xzr;
    }
    x10 += 0xc20;
    x10 = *(uint64_t*)0x6e5c20;
    xzr = x10 + 1;
    if (xzr != 0) {
        if (x2 != 0) {
            x11 += 0xa70;
            x11 = *(uint64_t*)0x6e6a70;
            x12 += 0xa80;
            x12 = *(uint64_t*)0x6e6a80;
            x11 += x12;
            x11 += x2;
            if (x10 < x11 /* unsigned */) {
                x10 = x11 - x10;
                __asm("csel x10, x10, x2, hi");
                __asm("csel x7, x10, x7, lo");
            }
        }
    }
    stack_50 = x1;
    stack_78 = x0;
    stack_80 = x9;
    x2 = stack_a0;
    if (x2 != 0) {
        if (x7 != 0) {
            stack_43 = w8;
            x0 = 0x1238;
            x0 = x2 + x0;
            sub_36c7b0(x0, x1, x2, x3, x4, x5, x6, x7);
            x0 = stack_8;
            stack_48 = x0;
            x1 = stack_90;
            x2 = *(void*)(x1);
            __asm("lsr x2, x2, #0x3d");
            __asm("ubfx x2, x2, #0x0, #0x8");
            stack_44 = w2;
            if (w2 == 0) {
                x4 = x0 & 0x1fffffffffffffff;
                x4 |= 0x6000000000000000;
                *(void*)(x1) = x4;
            }
            x4 = stack_b8;
            x27 = *(void*)(x4);
            x2 += 0xf88;
            sub_321f10(x4 + 8, stack_70, x2, stack_43);
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                x1 += 0xe78;
                while (true) {
                    __asm("ldaxr x2, [x1]");
                    x2 += x0;
                    __asm("stlxr w27, x2, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x1 += 0xe78;
                __asm("ldaddal x0, x2, [x1]");
                x2 += x0;
            }
            sub_36c7b0();
            x2 = stack_8;
            w0 = stack_44;
            if (w0 == 0) {
                x3 = stack_a0;
                x4 = 0x1238;
                sub_31a350(x3 + x4, 3, x2);
                x2 = stack_58;
            }
            x7 = stack_48;
            x7 = x2 - x7;
            w8 = *(uint64_t*)0x6e55b0;
            if (((w8 >> 0) & 1) == 0) {
                x8 += 0xc30;
                while (true) {
                    __asm("ldaxr x9, [x8]");
                    x9 += x7;
                    __asm("stlxr w27, x9, [x8]");
                    if (x27 == 0) break;
                }
            } else {
                x8 += 0xc30;
                __asm("ldaddal x7, x9, [x8]");
                x9 += x7;
            }
            x0 = stack_78;
            x1 = stack_50;
            x9 = stack_80;
        }
    }
    sub_327b30(stack_b8, x9, stack_c8, stack_c9, x0, stack_c0, x1);
    x7 = stack_c0;
    __asm("lsl x1, x7, #0xd");
    stack_60 = x1;
    x0 = stack_50;
    if (x0 != 0) {
        x2 = stack_78;
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 += 0xa98;
            while (true) {
                __asm("ldaxr x4, [x3]");
                x4 += x0;
                __asm("stlxr w27, x4, [x3]");
                if (x27 == 0) break;
            }
        } else {
            x3 += 0xa98;
            __asm("ldaddal x0, x4, [x3]");
            x4 += x0;
        }
        sub_313190(x2);
        x2 = stack_50;
        x0 += 0xa78;
        sub_330740(x0, xzr - x2);
        x0 = stack_50;
        x7 = stack_c0;
    }
    x0 += 0xa80;
    sub_330740(x0, x0 - (x7 << 13));
    w2 = stack_c8;
    stack_44 = w2;
    if (w2 == 0) {
        x0 += 0xa70;
        sub_330740(x0, stack_60);
    }
    x0 += 0xdc0;
    x0 = sub_3307c0();
    x27 = *(void*)(x0);
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = stack_50;
        while (true) {
            __asm("ldaxr x2, [x0]");
            x2 += x1;
            __asm("stlxr w27, x2, [x0]");
            if (x27 == 0) break;
        }
    } else {
        x1 = stack_50;
        __asm("ldaddal x1, x2, [x0]");
        x2 += x1;
    }
    x2 = x0 + 8;
    x1 = xzr - x1;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x3, [x2]");
            x3 += x1;
            __asm("stlxr w27, x3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x1, x3, [x2]");
        x3 += x1;
    }
    w1 = stack_44;
    if (w1 != 0) {
        if (w1 != 1) {
            if (w1 == 2) {
                x1 = x0 + 0x20;
                w2 = *(uint64_t*)0x6e55b0;
                if (((w2 >> 0) & 1) == 0) {
                    x2 = stack_60;
                    while (true) {
                        __asm("ldaxr x3, [x1]");
                        x3 += x2;
                        __asm("stlxr w27, x3, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    x2 = stack_60;
                    __asm("ldaddal x2, x3, [x1]");
                    x3 += x2;
                }
            }
        } else {
            x1 = x0 + 0x18;
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 = stack_60;
                while (true) {
                    __asm("ldaxr x3, [x1]");
                    x3 += x2;
                    __asm("stlxr w27, x3, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x2 = stack_60;
                __asm("ldaddal x2, x3, [x1]");
                x3 += x2;
            }
        }
    } else {
        x1 = x0 + 16;
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 = stack_60;
            while (true) {
                __asm("ldaxr x3, [x1]");
                x3 += x2;
                __asm("stlxr w27, x3, [x1]");
                if (x27 == 0) break;
            }
        } else {
            x2 = stack_60;
            __asm("ldaddal x2, x3, [x1]");
            x3 += x2;
        }
    }
    x0 += 0xdc0;
    sub_330890();
    w1 = *(uint64_t*)0x6bd531;
    if (((w1 >> 0) & 1) != 0) {
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            sub_3596d0();
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            sub_356470(x0, x1, stack_80);
            x3 = stack_88;
            w4 = *(void*)(x3 + 0x350);
            if (w4 == 0) {
                x1 = x3 + 0x320;
                *(void*)(x1) = wzr;
            } else {
                x1 = x4 - 1;
                *(void*)(x3 + 0x350) = w1;
            }
            x1 = *(void*)(x3 + 0x108);
            x2 = x1 - 1;
            *(void*)(x3 + 0x108) = w2;
            if (w1 == 1) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
        }
    }
    x0 = stack_80;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_b0 = x30;
    stack_8 = x29;
    stack_b8 = x0;
    stack_c0 = x1;
    stack_c8 = w2;
    stack_c9 = w3;
    x4 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x4 + 0xd0);
    stack_a0 = x4;
    if (x4 == 0) {
        x5 = xzr;
        x9 = xzr;
        x6 = xzr;
label_327598:
        stack_80 = x9;
        x27 = *(void*)(x0);
        sub_30b8d0(x0, x1, x2, x3, x4, x5, x6);
        x0 = stack_78;
        if (x0 == 0) {
            x2 = stack_b8;
            x0 = x2 + 8;
            x0 = sub_32bb70(x0, stack_c0);
            if (x0 == 0) {
                sub_327e60(stack_b8, stack_c0);
                if (((w1 >> 0) & 1) != 0) {
                    stack_68 = x0;
                    x0 = sub_32bb70(stack_98, stack_c0);
                    if (x0 == 0) {
                        sub_365130("", 0x2b);
label_327b00:
                        sub_36bea0(0x80);
                        goto label_327b0c;
                    } else {
                        x2 = stack_68;
label_32762c:
                        stack_50 = x1;
                        stack_78 = x0;
                        stack_68 = x2;
                        x3 = stack_80;
                        if (x3 == 0) {
                            x0 = sub_3273a0(stack_b8);
                            x3 = x0;
                        }
                        sub_30bda0(stack_b8, x1, x2, x3);
                        x1 = stack_50;
                        x2 = stack_68;
                        x9 = stack_80;
                        x0 = stack_78;
                        goto label_32766c;
                    }
                } else {
                    sub_30bda0(stack_b8);
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                x2 = xzr;
                goto label_32762c;
            }
        } else {
            x1 = stack_50;
            x2 = xzr;
            goto label_32762c;
        }
    } else {
        if (x1 >= 16 /* unsigned */) {
            x5 = xzr;
            x9 = xzr;
            x6 = xzr;
            goto label_327598;
        } else {
            x5 = *(void*)(x4 + 0x48);
            if (x5 == 0) {
                x27 = *(void*)(x0);
                x1 = x0 + 8;
                sub_30b8d0(x0, x1);
                x0 = sub_32d050(stack_98);
                x3 = stack_a0;
                *(void*)(x3 + 0x40) = x0;
                *(void*)(x3 + 0x48)[0] = x1; *(void*)(x3 + 0x48)[1] = x2;
                sub_30bda0(stack_b8);
                x1 = stack_c0;
                x4 = stack_a0;
            }
            x0 = sub_32ccf0(x4 + 0x40);
            if (x0 == 0) {
                x9 = xzr;
label_32756c:
                x5 = x0;
                x6 = x1;
                x0 = stack_b8;
                goto label_327598;
            } else {
                x7 = *(void*)(x28 + 0x30);
                x7 = *(void*)(x7 + 0xd0);
                if (x7 == 0) {
label_327558:
                    x9 = xzr;
label_32755c:
                    if (x9 == 0) {
                        goto label_32756c;
                    } else {
                        goto label_327560;
                    }
                } else {
                    x8 = *(void*)(x7 + 0xdc8);
                    if (x8 == 0) {
                        goto label_327558;
                    } else {
                        x8 -= 1;
                        if (x8 >= 0x80 /* unsigned */) {
                            goto label_327b00;
                        } else {
                            x9 = x7 + 0xdd0;
                            x9 = *(void*)(x9 + (x8 << 3));
                            *(void*)(x7 + 0xdc8) = x8;
                            goto label_32755c;
                        }
                    }
                }
            }
        }
    }
}

