// sub_4ee7c0 at 0x4ee7c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_4ee7c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_4ee998:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        }
    }
label_4ee95c:
    x5 = stack_28;
    w8 = stack_f;
    x9 = stack_38;
    x10 = stack_50;
label_4ee974:
    x0 = x10;
    x1 = x9;
    x2 = x5;
    x3 = x8;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_70 = x1;
    stack_68 = x0;
    stack_80 = w3;
    x27 = *(void*)(x0);
    x4 = x0;
    x5 = xzr;
    x6 = xzr;
    x7 = xzr;
    x8 = xzr;
    x9 = xzr;
    x10 = xzr;
    while (true) {
        if (x0 == 0) {
            goto label_4ee970;
        } else {
            x11 = *(void*)(x0 + 16);
            if (x7 >= x11) {
                x11 = x7;
                x12 = x6;
                x6 = x5;
                x5 = x12;
            } else {
                if (((w3 >> 0) & 1) == 0) {
label_4ee854:
                    x10 = *(void*)(x0)[0]; x9 = *(void*)(x0)[1];
                    x6 = x5;
                    x8 = 1;
                } else {
                    if (x0 != x4) {
                        goto label_4ee854;
                    } else {
                        x11 = x7;
                        x12 = x6;
                        x6 = x5;
                        x5 = x12;
                    }
                }
            }
            if (x2 == 0) {
                break;
            } else {
                x7 = *(void*)(x0 + 0x30)[0]; x12 = *(void*)(x0 + 0x30)[1];
                if (x7 == 0) {
                    x7 = *(void*)(x0 + 0x18)[0]; x12 = *(void*)(x0 + 0x18)[1];
                    if (x12 == 0) {
                        break;
                    } else {
                        if (x2 < x12) {
                            break;
                        } else {
                            stack_40 = x0;
                            stack_38 = x9;
                            stack_50 = x10;
                            stack_18 = x2;
                            stack_48 = x1;
                            stack_f = w8;
                            stack_10 = x11;
                            stack_20 = x12;
                            x0 = sub_2f3790(x1, x7, x12, x3, x4, x5, x6);
                            if (((w0 >> 0) & 1) == 0) {
                                goto label_4ee95c;
                            } else {
                                x4 = stack_20;
                                x5 = stack_18;
                                x8 = x4 - x5;
                                x8 = x4 & ((int64_t)x8 >> 63);
                                x9 = stack_40;
                                x7 = *(void*)(x9 + 0x28);
                                x9 = stack_30;
                                x6 = x9 + x4;
                                x9 = stack_48;
                                x13 = x8 + x9;
                                x12 = x5 - x4;
                                w3 = stack_80;
                                x4 = stack_68;
                                x5 = stack_28;
                                w8 = stack_f;
                                x9 = stack_38;
                                x10 = stack_50;
                                x11 = stack_10;
label_4ee808:
                                x0 = x7;
                                x7 = x11;
                                x2 = x12;
                                x1 = x13;
                                x14 = x5;
                                x5 = x6;
                                x6 = x14;
                                continue;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                } else {
                    x13 = x4 + 0x50;
                    w14 = *(void*)(x1);
                    w13 = *(void*)(x13 + x14);
                    x14 = *(void*)(x4 + 0x48);
                    if (x13 == x14) {
                        break;
                    } else {
                        if (x13 >= x12 /* unsigned */) {
                            goto label_4ee990;
                        } else {
                            x12 = x2 - 1;
                            x14 = xzr - x12;
                            __asm("asr x14, x14, #0x3f");
                            x14 &= 1;
                            x7 = *(void*)(x7 + (x13 << 3));
                            x13 = x14 + x1;
                            x6 += 1;
                            goto label_4ee808;
                        }
                    }
                    break;
                }
                break;
            }
            break;
        }
        break;
    }
    goto label_4ee974;
label_4ee970:
    x5 = x6;
    goto label_4ee974;
label_4ee990:
    sub_36bea0();
    goto label_4ee998;
}

