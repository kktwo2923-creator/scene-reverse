// sub_2faf00 at 0x2faf00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2faf00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb080:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
    x27 += 0xa90;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    stack_18 = x0;
    stack_30 = x3;
    x2 = xzr;
    x5 = xzr;
    while (true) {
label_2faf30:
        if (x4 <= x2) {
            goto label_2fb01c;
        } else {
            if (x1 <= x5) {
                goto label_2fb000;
            } else {
                if (x4 <= x2 /* unsigned */) {
                    goto label_2fb078;
                } else {
                    w6 = *(void*)(x3 + x2);
                    x7 = x6;
                    if (w7 == 0x5c) {
                        x6 = x2 + 3;
                        if (x4 <= x6) {
                            goto label_2fafe4;
                        } else {
                            x6 = xzr;
                            x7 = xzr;
                            while (true) {
                                if (x6 >= 3) {
                                    goto label_2fafc4;
                                } else {
                                    x8 = x2 + x6;
                                    x8 += 1;
                                    if (x4 <= x8 /* unsigned */) {
                                        goto label_2fb070;
                                    } else {
                                        w8 = *(void*)(x3 + x8);
                                        x8 -= 0x30;
                                        __asm("ubfx x9, x8, #0x0, #0x8");
                                        if (w9 <= 7 /* unsigned */) {
                                            __asm("ubfx x8, x8, #0x0, #0x8");
                                            x7 = x8 + (x7 << 3);
                                            x6 += 1;
                                            continue;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                            goto label_2fafc0;
                        }
                    } else {
                        if (x1 <= x5 /* unsigned */) {
                            goto label_2fb074;
                        } else {
                            *(void*)(x0 + x5) = w6;
                            x5 += 1;
                            x6 = x2 + 1;
label_2faf2c:
                            x2 = x6;
                            continue;
                        }
                    }
                }
            }
        }
    }
    goto label_2fafc0;
label_2fafc4:
    if (x7 > 0xff) {
        x27 += 0xa90;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = x5;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 <= x5 /* unsigned */) {
            sub_36bea0();
label_2fb070:
            sub_36bea0();
label_2fb074:
            sub_36bea0();
label_2fb078:
            sub_36bea0();
            goto label_2fb080;
        } else {
            *(void*)(x0 + x5) = w7;
            x5 += 1;
            x6 = x2 + 4;
            goto label_2faf2c;
        }
        goto label_2faf30;
    }
label_2fafe4:
    x27 += 0xa90;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fb000:
    x27 += 0xa90;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fb01c:
    x0 = x5;
    x1 = xzr;
    x2 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

