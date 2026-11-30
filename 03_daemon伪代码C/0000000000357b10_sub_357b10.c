// sub_357b10 at 0x357b10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357b10(int64_t x0, int64_t x4, int64_t x5, int64_t x6)
{
    stack_60 = x30;
    stack_8 = x29;
    stack_88 = w4;
    stack_98 = x6;
    stack_90 = x5;
    x5 = x6 + x6;
    x5 += (x5 << 2);
    x0 = sub_357cc0(x0, x1, x2, x3, x5 + 11);
    sub_36c7b0(x0, x1, x2, x3);
    x3 = stack_48;
    x5 = *(void*)(x3 + 8);
    x6 = stack_8;
    __asm("asr x7, x6, #0x3f");
    x6 += ((uint64_t)x7 >> 58);
    __asm("asr x7, x6, #0x6");
    __asm("csinc x6, x7, x5, lo");
    *(void*)(x3 + 8) = x6;
    x7 = *(void*)(x3 + 16);
    x5 = x6 - x5;
    x6 = 0xffe0;
    if (x7 >= x6 /* unsigned */) {
        sub_36bea0(0xffe0);
        __halt(); /* stops here */
    } else {
        x4 = x3 + 0x20;
        w8 = stack_88;
        *(void*)(x4 + x7) = w8;
        x7 = *(void*)(x3 + 16);
        x8 = x7 + 1;
        *(void*)(x3 + 16) = x8;
        x9 = x7 + 11;
        if (x9 > x6 /* unsigned */) {
label_357ca0:
            sub_36bea0(0xffe0);
            sub_36bea0(0xffe0);
            __halt(); /* stops here */
        } else {
            if (x9 < x8 /* unsigned */) {
label_357c9c:
                sub_36bea0();
                goto label_357ca0;
            } else {
                x9 = x8 + x4;
                x0 = xzr;
                while (true) {
                    if (x0 >= 10) {
                        break;
                    } else {
                        if (x5 >= 0x80 /* unsigned */) {
                            x10 = x5 | -0x80;
                            *(void*)(x9 + x0) = w10;
                            x0 += 1;
                            __asm("lsr x5, x5, #0x7");
                            continue;
                        } else {
                            goto label_357bec;
                        }
                        break;
                    }
                    break;
                }
label_357bf8:
                *(void*)(x3 + 16) = x8;
                x5 = stack_98;
                x7 = stack_90;
                x0 = xzr;
                while (true) {
                    if (x5 <= x0) {
                        break;
                    } else {
                        x8 = *(void*)(x3 + 16);
                        x9 = x8 + 10;
                        x10 = *(void*)(x7 + (x0 << 3));
                        if (x9 > x6 /* unsigned */) {
                            goto label_357c94;
                        } else {
                            if (x8 > x9 /* unsigned */) {
                                goto label_357c90;
                            } else {
                                x9 = x8 + x4;
                                x1 = xzr;
                                while (true) {
                                    if (x1 >= 10) {
                                        break;
                                    } else {
                                        if (x10 >= 0x80 /* unsigned */) {
                                            x11 = x10 | -0x80;
                                            *(void*)(x9 + x1) = w11;
                                            x1 += 1;
                                            __asm("lsr x10, x10, #0x7");
                                            continue;
                                        } else {
                                            goto label_357c68;
                                        }
                                        break;
                                    }
                                    break;
                                }
label_357c0c:
                                *(void*)(x3 + 16) = x8;
                                x0 += 1;
                                continue;
                            }
                        }
                    }
                }
                x0 = stack_50;
                x1 = stack_40;
                x2 = stack_38;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
label_357bec:
    *(void*)(x9 + x0) = w5;
    x5 = x0 + x7;
    x8 = x5 + 2;
    goto label_357bf8;
label_357c68:
    *(void*)(x9 + x1) = w10;
    x9 = x1 + x8;
    x8 = x9 + 1;
    goto label_357c0c;
label_357c90:
    sub_36bea0();
label_357c94:
    sub_36bea0(0xffe0);
    goto label_357c9c;
}

