// sub_35c6c0 at 0x35c6c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c6c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_35ca10:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35c938:
    x1 = stack_3c;
    x2 = x4 + x5;
    x3 = xzr;
    while (true) {
        if (x3 >= 10) {
            break;
        } else {
            if (x1 >= 0x80 /* unsigned */) {
                x5 = x1 | -0x80;
                *(void*)(x2 + x3) = w5;
                x3 += 1;
                __asm("lsr x1, x1, #0x7");
                continue;
            } else {
                goto label_35c968;
            }
            break;
        }
        break;
    }
label_35c974:
    x1 = &sub_35ca30;
    stack_78 = x1;
    x1 = stack_60;
    stack_90 = x1;
    x1 = stack_68;
    x2 = stack_58;
    stack_80[0] = x1; stack_80[1] = x2;
    x1 = stack_b8;
    stack_98[0] = x0; stack_98[1] = x1;
    x0 = sp + 0x78;
    sub_3699f0(x0, x1, x2, x3, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_b0 = x30;
    stack_8 = x29;
    stack_b8 = x0;
    stack_c0 = x1;
    sub_357cc0(xzr, x0, xzr, xzr, 0x35);
    x5 = *(void*)(x3 + 16);
    x6 = 0xffe0;
    if (x5 >= x6 /* unsigned */) {
label_35ca04:
        sub_36bea0(0xffe0);
        goto label_35ca10;
    }
    x4 = x3 + 0x20;
    x7 = 0x32;
    *(void*)(x4 + x5) = w7;
    x5 = *(void*)(x3 + 16);
    x5 += 1;
    *(void*)(x3 + 16) = x5;
    if (x5 >= x6 /* unsigned */) {
label_35c9fc:
        sub_36bea0(0xffe0);
        goto label_35ca04;
    }
    x7 = 8;
    *(void*)(x4 + x5) = w7;
    x5 = *(void*)(x3 + 16);
    x7 = x5 + 1;
    *(void*)(x3 + 16) = x7;
    x8 = x5 + 11;
    if (x8 > x6 /* unsigned */) {
label_35c9f4:
        sub_36bea0(0xffe0);
        goto label_35c9fc;
    }
    if (x8 < x7 /* unsigned */) {
label_35c9f0:
        sub_36bea0();
        goto label_35c9f4;
    }
    stack_70 = x4;
    stack_60 = x2;
    stack_58 = x1;
    stack_68 = x0;
    x6 = x7 + x4;
    x8 = stack_c0;
    x9 = xzr;
    while (true) {
        if (x9 >= 10) {
            break;
        } else {
            if (x8 >= 0x80 /* unsigned */) {
                x10 = x8 | -0x80;
                *(void*)(x6 + x9) = w10;
                x9 += 1;
                __asm("lsr x8, x8, #0x7");
                continue;
            } else {
                goto label_35c7a0;
            }
            break;
        }
        break;
    }
label_35c7ac:
    stack_50 = x3;
    x0 = sub_3684c0(x0, x1, x2, x3, x4, x5, x6, x7);
    sub_36c7b0(x0, w1, x2);
    x0 = stack_50;
    x1 = *(void*)(x0 + 8);
    x2 = stack_8;
    __asm("asr x3, x2, #0x3f");
    x2 += ((uint64_t)x3 >> 58);
    __asm("asr x3, x2, #0x6");
    __asm("csinc x2, x3, x1, lo");
    *(void*)(x0 + 8) = x2;
    x3 = *(void*)(x0 + 16);
    x1 = x2 - x1;
    x2 = 0xffe0;
    if (x3 >= x2 /* unsigned */) {
label_35c9e8:
        sub_36bea0(0xffe0);
        goto label_35c9f0;
    }
    x4 = 0x33;
    x5 = stack_70;
    *(void*)(x5 + x3) = w4;
    x3 = *(void*)(x0 + 16);
    x4 = x3 + 1;
    *(void*)(x0 + 16) = x4;
    x6 = x3 + 11;
    if (x6 > x2 /* unsigned */) {
label_35c9e0:
        sub_36bea0(0xffe0);
        goto label_35c9e8;
    }
    if (x6 < x4 /* unsigned */) {
label_35c9dc:
        sub_36bea0();
        goto label_35c9e0;
    }
    x6 = x4 + x5;
    x7 = xzr;
    while (true) {
        if (x7 >= 10) {
            break;
        } else {
            if (x1 >= 0x80 /* unsigned */) {
                x8 = x1 | -0x80;
                *(void*)(x6 + x7) = w8;
                x7 += 1;
                __asm("lsr x1, x1, #0x7");
                continue;
            } else {
                goto label_35c864;
            }
            break;
        }
        break;
    }
label_35c870:
    *(void*)(x0 + 16) = x4;
    x1 = x4 + 10;
    if (x1 > x2 /* unsigned */) {
label_35c9d4:
        sub_36bea0(0xffe0);
        goto label_35c9dc;
    }
    if (x4 > x1 /* unsigned */) {
label_35c9d0:
        sub_36bea0();
        goto label_35c9d4;
    }
    x1 = x4 + x5;
    x3 = stack_48;
    x6 = xzr;
    while (true) {
        if (x6 >= 10) {
            break;
        } else {
            if (x3 >= 0x80 /* unsigned */) {
                x7 = x3 | -0x80;
                *(void*)(x1 + x6) = w7;
                x6 += 1;
                __asm("lsr x3, x3, #0x7");
                continue;
            } else {
                goto label_35c8bc;
            }
            break;
        }
        break;
    }
label_35c8c8:
    *(void*)(x0 + 16) = x4;
    x1 = x4 + 10;
    if (x1 > x2 /* unsigned */) {
label_35c9c8:
        sub_36bea0(0xffe0);
        goto label_35c9d0;
    }
    if (x4 > x1 /* unsigned */) {
label_35c9c4:
        sub_36bea0();
        goto label_35c9c8;
    }
    x1 = x4 + x5;
    x3 = stack_40;
    x6 = xzr;
    while (true) {
        if (x6 >= 10) {
            break;
        } else {
            if (x3 >= 0x80 /* unsigned */) {
                x7 = x3 | -0x80;
                *(void*)(x1 + x6) = w7;
                x6 += 1;
                __asm("lsr x3, x3, #0x7");
                continue;
            } else {
                goto label_35c914;
            }
            break;
        }
        break;
    }
label_35c920:
    *(void*)(x0 + 16) = x4;
    x1 = x4 + 10;
    if (x1 > x2 /* unsigned */) {
label_35c9bc:
        sub_36bea0(0xffe0);
        goto label_35c9c4;
    }
    if (x4 > x1 /* unsigned */) {
        sub_36bea0();
        goto label_35c9bc;
    }
    goto label_35c938;
label_35c7a0:
    *(void*)(x6 + x9) = w8;
    x5 = x9 + x5;
    x7 = x5 + 2;
    goto label_35c7ac;
label_35c864:
    *(void*)(x6 + x7) = w1;
    x1 = x7 + x3;
    x4 = x1 + 2;
    goto label_35c870;
label_35c8bc:
    *(void*)(x1 + x6) = w3;
    x1 = x6 + x4;
    x4 = x1 + 1;
    goto label_35c8c8;
label_35c914:
    *(void*)(x1 + x6) = w3;
    x1 = x6 + x4;
    x4 = x1 + 1;
    goto label_35c920;
label_35c968:
    *(void*)(x2 + x3) = w1;
    x1 = x3 + x4;
    x4 = x1 + 1;
    goto label_35c974;
}

