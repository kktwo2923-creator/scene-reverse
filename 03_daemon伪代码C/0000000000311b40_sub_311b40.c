// sub_311b40 at 0x311b40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311b40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_311cac:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    x27 += 0x18;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    stack_58 = x4;
    stack_60 = x3;
    x1 = xzr;
    while (true) {
        if (x1 >= x4) {
            goto label_311c88;
        } else {
            x5 = *(void*)(x3 + (x1 << 3));
            x6 = *(uint64_t*)0x6d8f78;
            x27 = *(void*)(x6);
            if (x5 >= 0x400000 /* unsigned */) {
                goto label_311ca0;
            } else {
                stack_50 = x1;
                x5 = *(void*)(x6 + (x5 << 3));
                stack_48 = x5;
                x27 = *(void*)(x5);
                x2 = xzr;
                while (true) {
                    if (x2 >= 0x400) {
                        break;
                    } else {
                        x6 = 0x10800;
                        x6 = x5 + x6;
                        x6 += x2;
                        w6 = *(void*)(x6);
                        __asm("ubfx x7, x6, #0x0, #0x8");
                        if (w7 == 0) {
label_311bb4:
                            x2 += 1;
                            continue;
                        } else {
                            stack_40 = x2;
                            stack_27 = w6;
                            x7 = xzr;
                            while (true) {
                                if (x7 >= 8 /* unsigned */) {
                                    break;
                                } else {
                                    x8 = 1;
                                    __asm("lsl x9, x8, x7");
                                    x9 = x6 & x9;
                                    __asm("ubfx x9, x9, #0x0, #0x8");
                                    if (w9 == 0) {
label_311bec:
                                        x7 += 1;
                                        continue;
                                    } else {
                                        stack_38 = x7;
                                        x9 = x7 + (x2 << 3);
                                        x9 = *(void*)(x5 + (x9 << 3));
                                        stack_30 = x9;
                                        x10 = *(void*)(x9 + 0x80);
                                        while (true) {
                                            if (x10 == 0) {
                                                break;
                                            } else {
                                                stack_28 = x10;
                                                x4 = *(void*)(x10 + 8);
                                                x5 = *(void*)(x9 + 0x18);
                                                x4 = x5 + x4;
                                                x26 = x0;
                                                x0 = (*x3)(x4, x9, x10, *(void*)(x0));
                                                if (((w0 >> 0) & 1) != 0) {
                                                    x11 = stack_28;
                                                    x10 = *(void*)(x11);
                                                    x0 = stack_78;
                                                    x1 = stack_50;
                                                    x2 = stack_40;
                                                    x3 = stack_60;
                                                    x4 = stack_58;
                                                    x5 = stack_48;
                                                    w6 = stack_27;
                                                    x7 = stack_38;
                                                    x8 = 1;
                                                    x9 = stack_30;
                                                    continue;
                                                } else {
                                                    goto label_311c84;
                                                }
                                            }
                                        }
                                        goto label_311bec;
                                    }
                                }
                            }
                            goto label_311bb4;
                        }
                    }
                }
                x1 += 1;
                continue;
            }
        }
    }
    goto label_311c84;
label_311c88:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_311ca0:
    sub_36bea0(0x400000);
    goto label_311cac;
}

