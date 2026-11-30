// sub_3324d0 at 0x3324d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3324d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_332718:
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
label_332530:
    x27 += 0x698;
    *(void*)(x27)[0] = x0; *(void*)(x27)[1] = x0;
    w0 = *(uint64_t*)0x6e6aa0;
    if (w0 != 0) {
        x0 = sub_36bbd0(*(uint64_t*)0x6ba690);
        x1 = stack_38;
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x0;
    } else {
        x1 = stack_38;
    }
    *(uint64_t*)0x6ba690 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x3 = x0 + 1;
    while (true) {
        __asm("sxtw x4, w3");
        x4 = *(void*)(x1 + (x4 << 3));
        if (x4 != 0) {
            x3 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x3 += 1;
    __asm("sxtw x3, w3");
    x0 = x1 + (x3 << 3);
    x1 = 0x10000000;
    x0 = sub_332740(x0, x1, x1);
    if (x0 == 0) {
        x27 += 0x920;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        if (x1 == 0) {
            sub_36bea0();
label_33270c:
            sub_36bea0(x0, 0x10000000);
            goto label_332718;
        } else {
            stack_8[0] = x0; stack_8[1] = xzr;
            sub_36c4d0();
            x0 = stack_18;
            if (((w0 >> 31) & 1) == 0) {
                stack_2c = w0;
                stack_8 = w0;
                x0 += 0x3a0;
                stack_10 = x0;
                x0 = 0x400;
                sub_36c540(w0);
                x0 = stack_20;
                stack_28 = w0;
                x0 = stack_2c;
                sub_36c500(w0);
                x0 = stack_28;
                if (((w0 >> 31) & 1) != 0) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    *(uint64_t*)0x6e8790 = xzr;
                    x0 += 0x3a0;
                    x1 = 0x80;
                    x0 = sub_332740(x0, x1, x1);
                    x3 = x0 + x0;
                    if (x3 > 0x80 /* unsigned */) {
                        sub_36bea0(0x80);
label_33268c:
                        x2 = stack_30;
                        x1 = x2 + x2;
                        x0 = stack_40;
label_332698:
                        if (x1 < 0x40000 /* unsigned */) {
                            stack_30 = x1;
                            x0 += x1;
                            stack_8 = x0;
                            x0 = 1;
                            x1 += 0x5b5;
                            stack_10[0] = x0; stack_10[1] = x1;
                            sub_36c6b0();
                            x0 = stack_20;
                            if (w0 != 0) {
                                goto label_33268c;
                            } else {
                                x2 = stack_30;
                                *(uint64_t*)0x6e5748 = x2;
                                x0 = stack_40;
                            }
                        }
                        x2 = *(uint64_t*)0x6e5748;
                        if (x2 != 0) {
                            x1 = 0x40000;
                        } else {
                            x1 = 0x40000;
                            *(uint64_t*)0x6e5748 = x1;
                        }
                        sub_304180();
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x27 += 0x698;
                        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
                        w0 = *(uint64_t*)0x6e6aa0;
                        if (w0 != 0) {
                            x0 = sub_36bbc0(*(uint64_t*)0x6ba690);
                            *(void*)(x25) = x0;
                        }
                        x0 += 0x3a0;
                        *(uint64_t*)0x6ba690 = x0;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            } else {
                sub_304080(xzr, 0x40000, 3, 0x22, -1, xzr);
                if (x1 != 0) {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    stack_40 = x0;
                    x1 = 0x1000;
                    goto label_332698;
                }
            }
        }
    } else {
        x0 += x0;
        x1 = 0x10000000;
        if (x0 > x1 /* unsigned */) {
            goto label_33270c;
        } else {
            goto label_332530;
        }
    }
}

