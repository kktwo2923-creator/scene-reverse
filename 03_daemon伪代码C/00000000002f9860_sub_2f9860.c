// sub_2f9860 at 0x2f9860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f9a74:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    x2 = x1;
    while (true) {
label_2f9888:
        __asm("lsr x4, x3, #0x1d");
        if (x4 == 0) {
            goto label_2f9978;
        } else {
            __asm("lsr x4, x3, #0x1");
            x5 = -0x768fa0bec94b5a68;
            __asm("umulh x4, x4, x5");
            __asm("lsr x4, x4, #0x1c");
            x5 = 0x3b9aca00;
            x3 = x5 * x4;
            x6 = xzr;
            while (true) {
                if (x6 >= 4) {
                    goto label_2f9934;
                } else {
                    __asm("ubfx x7, x3, #0x1, #0x1f");
                    x8 = 0xa3d70a3e;
                    x7 *= x8;
                    __asm("lsr x7, x7, #0x25");
                    x8 = 0x64;
                    w3 = w7 * w8;
                    x9 = x3 + x3;
                    x10 = x1 - 2;
                    __asm("ubfiz x3, x3, #0x1, #0x1f");
                    x9 += 1;
                    x11 = "";
                    w3 = *(void*)(x11 + x3);
                    w9 = *(void*)(x11 + x9);
                    if (x2 <= x10 /* unsigned */) {
                        goto label_2f9a6c;
                    } else {
                        *(void*)(x0 + x10) = w3;
                        x1 -= 1;
                        if (x2 > x1 /* unsigned */) {
                            *(void*)(x0 + x1) = w9;
                            x6 += 1;
                            x3 = x7;
                            x1 = x10;
                            continue;
                        } else {
                            break;
                        }
                    }
                }
            }
            goto label_2f9930;
        }
    }
label_2f9a68:
    sub_36bea0();
label_2f9a6c:
    sub_36bea0();
    goto label_2f9a74;
label_2f9884:
    x3 = x4;
    goto label_2f9888;
label_2f9934:
    x3 += x3;
    x3 += 1;
    if (x3 >= 0xc8 /* unsigned */) {
label_2f9a60:
        sub_36bea0(0xc8);
        goto label_2f9a68;
    } else {
        x1 -= 1;
        x6 = "";
        w3 = *(void*)(x6 + x3);
        if (x2 <= x1 /* unsigned */) {
            sub_36bea0();
            goto label_2f9a60;
        } else {
            *(void*)(x0 + x1) = w3;
            if (x4 != 0) {
                goto label_2f9884;
            } else {
                goto label_2f9968;
            }
        }
    }
label_2f996c:
    *(void*)(x0 + x1) = w6;
    x3 = x4;
    x1 = x7;
    while (true) {
label_2f9978:
        if (w3 < 0x64 /* unsigned */) {
            goto label_2f99dc;
        } else {
            __asm("ubfx x4, x3, #0x1, #0x1f");
            x5 = 0xa3d70a3e;
            x4 *= x5;
            __asm("lsr x4, x4, #0x25");
            x5 = 0x64;
            w3 = w4 * w5;
            x6 = x3 + x3;
            x7 = x1 - 2;
            __asm("ubfiz x3, x3, #0x1, #0x1f");
            x6 += 1;
            x8 = "";
            w3 = *(void*)(x8 + x3);
            w6 = *(void*)(x8 + x6);
            if (x2 <= x7 /* unsigned */) {
                goto label_2f9a48;
            } else {
                *(void*)(x0 + x7) = w3;
                x1 -= 1;
                if (x2 > x1 /* unsigned */) {
                    goto label_2f996c;
                } else {
                    break;
                }
            }
        }
    }
label_2f9a44:
    sub_36bea0();
label_2f9a48:
    sub_36bea0();
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2f99dc:
    x4 = x1 - 1;
    x5 = x3 + x3;
    x5 += 1;
    x6 = "";
    w5 = *(void*)(x6 + x5);
    if (x2 <= x4 /* unsigned */) {
label_2f9a40:
        sub_36bea0();
        goto label_2f9a44;
    } else {
        *(void*)(x0 + x4) = w5;
        if (w3 < 10 /* unsigned */) {
            x1 = x4;
            x0 = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 -= 2;
            __asm("ubfiz x3, x3, #0x1, #0x1f");
            w3 = *(void*)(x6 + x3);
            if (x2 <= x1 /* unsigned */) {
                sub_36bea0();
                goto label_2f9a40;
            } else {
                *(void*)(x0 + x1) = w3;
                x0 = x1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

