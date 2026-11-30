// sub_35fbd0 at 0x35fbd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35fbd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35fdc8:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    if (x1 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_60 = x1;
        stack_58 = x0;
        x2 = *(uint64_t*)0x6e564c;
        if (w2 != 0) {
label_35fc58:
            sub_347670();
            x2 = *(uint64_t*)0x6e564c;
            if (w2 != 1) {
                if (w2 == 2) {
                    x0 = sub_360080();
                    x3 = x0;
                } else {
                    x3 = xzr;
                }
            } else {
                x3 = *(uint64_t*)0x6a79e8;
            }
            if (x3 > 0x400 /* unsigned */) {
label_35fdb8:
                sub_36bea0(0x400);
label_35fdc0:
                sub_36bea0();
                goto label_35fdc8;
            } else {
                stack_28 = x3;
                x4 = x3 - 0x400;
                x4 = x3 & ((int64_t)x4 >> 63);
                x5 = 0x400;
                x5 -= x3;
                stack_30 = x5;
                x6 += 0x7a0;
                x4 = x6 + x4;
                stack_40 = x4;
                x6 = stack_60;
                x7 = stack_58;
                x0 = xzr;
                while (true) {
                    if (x6 <= x0) {
                        break;
                    } else {
                        w8 = *(void*)(x7 + x0);
                        x9 = x8;
                        x10 = *(uint64_t*)0x6e58d0;
                        x9 = 0x30;
                        __asm("csel x8, x9, x8, eq");
                        if (x10 >= x5 /* unsigned */) {
                            goto label_35fdb4;
                        } else {
                            *(void*)(x4 + x10) = w8;
                            x10 = *(uint64_t*)0x6e58d0;
                            x10 += 1;
                            *(uint64_t*)0x6e58d0 = x10;
                            __asm("ubfx x8, x8, #0x0, #0x8");
                            if (w8 == 10) {
label_35fd40:
                                if (x5 <= x10 /* unsigned */) {
                                    goto label_35fdb0;
                                } else {
                                    stack_38 = x0;
                                    *(void*)(x4 + x10) = wzr;
                                    x4 = *(uint64_t*)0x6e58d0;
                                    x1 += 0x7a0;
                                    sub_368470(*(uint64_t*)0x6e58c8, x1, x3 + x4);
                                    sub_36bf00(stack_40, stack_30);
                                    *(uint64_t*)0x6e58d0 = xzr;
                                    x0 = stack_38;
                                    x3 = stack_28;
                                    x4 = stack_40;
                                    x5 = stack_30;
                                    x6 = stack_60;
                                    x7 = stack_58;
                                    x9 = 0x30;
label_35fcdc:
                                    x0 += 1;
                                    continue;
                                }
                            } else {
                                x8 = 0x3ff;
                                x8 -= x3;
                                if (x8 != x10) {
                                    goto label_35fcdc;
                                } else {
                                    goto label_35fd40;
                                }
                            }
                        }
                    }
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x27 += 0xa20;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            if (x3 == 0) {
                goto label_35fdc0;
            } else {
                x0 = 2;
                sub_36cd20(w0, x1, x2);
                x0 = stack_18;
                if (x0 != 0) {
                    x0 = 1;
                    sub_35fdf0(w0);
                } else {
                    x0 = 2;
                    sub_35fee0(w0);
                }
                x0 = stack_58;
                x1 = stack_60;
                goto label_35fc58;
            }
        }
    }
label_35fdb0:
    sub_36bea0();
label_35fdb4:
    sub_36bea0();
    goto label_35fdb8;
}

