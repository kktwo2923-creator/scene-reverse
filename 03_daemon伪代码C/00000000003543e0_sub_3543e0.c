// sub_3543e0 at 0x3543e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3543e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3545f8:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x27 = *(void*)(x0);
    stack_38 = x28;
    while (true) {
        x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
        if (x3 == 0) {
            goto label_3545cc;
        } else {
            x4 = stack_38;
            w5 = *(void*)(x4 + 0xb2);
            if (((w5 >> 0) & 1) != 0) {
                goto label_3545c0;
            } else {
                x3 -= 1;
                x2 += (x3 << 4);
                x2 = *(void*)(x2);
                x27 = *(void*)(x2);
                x5 = x2 + 8;
                w6 = *(void*)(x5);
                if (((w6 >> 2) & 1) != 0) {
                    stack_30 = x2;
                    sub_30b8d0(x2, x1, x2, x3, x4, x5);
                    x0 = stack_30;
                    w1 = *(void*)(x0 + 9);
                    if (((w1 >> 2) & 1) == 0) {
label_354588:
                        w1 = *(void*)(x0 + 9);
                        x2 = stack_40;
                        sub_30bda0(x0, w1);
label_354408:
                        x0 = stack_58;
                        continue;
                    } else {
                        x1 &= -8;
                        *(void*)(x0 + 9) = w1;
                        w1 = *(uint64_t*)0x6e6aa0;
                        if (w1 != 0) {
                            sub_36bbc0(x0, *(void*)(x0 + 0x48));
                            *(void*)(x25) = x1;
                        }
                        *(void*)(x0 + 0x48) = xzr;
                        x1 = stack_58;
                        x2 = x1 + 0x24;
                        w3 = *(uint64_t*)0x6e65b0;
                        if (((w3 >> 0) & 1) == 0) {
                            x3 = -1;
                            while (true) {
                                __asm("ldaxr w4, [x2]");
                                x4 += x3;
                                __asm("stlxr w27, w4, [x2]");
                                if (x27 == 0) break;
                            }
                        } else {
                            x3 = -1;
                            __asm("ldaddal w3, w4, [x2]");
                            x4 += x3;
                        }
                        x2 = *(void*)(x1 + 8)[0]; x3 = *(void*)(x1 + 8)[1];
                        x4 = stack_20;
                        if (x3 <= x4 /* unsigned */) {
                            goto label_3545dc;
                        } else {
                            x2 += (x4 << 4);
                            *(void*)(x2 + 8) = xzr;
                            w3 = *(uint64_t*)0x6e6aa0;
                            if (w3 != 0) {
                                sub_36bbc0(x0, x1, x2, *(void*)(x2));
                                *(void*)(x25) = x3;
                            }
                            *(void*)(x2) = xzr;
                            x2 = *(void*)(x1 + 0x18);
                            if (x2 < x4 /* unsigned */) {
                                goto label_3545d8;
                            } else {
                                *(void*)(x1 + 16) = x4;
                                goto label_354588;
                            }
                        }
                    }
                } else {
                    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
                    if (x3 == 0) {
                        goto label_3545f0;
                    } else {
                        x2 = *(void*)(x2);
                        x3 = *(void*)(x2 + 0x48);
                        if (x0 != x3) {
                            goto label_3545e0;
                        } else {
                            x1 = x2 + 8;
                            w3 = *(void*)(x1);
                            if ((w3 & 6) == 0) {
                                goto label_3545b4;
                            } else {
                                stack_28 = x2;
                                sub_30b8d0(x2, x1);
                                x0 = sub_353550(stack_28);
                                stack_1f = w0;
                                x0 = stack_28;
                                w1 = *(void*)(x0 + 9);
                                x2 = stack_40;
                                sub_30bda0(x0, w1);
                                w0 = stack_1f;
                                if (((w0 >> 0) & 1) != 0) {
                                    goto label_354408;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    goto label_3544b4;
label_3545b4:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3545c0:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3545cc:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3545d8:
    sub_36bea0();
label_3545dc:
    sub_36bea0();
label_3545e0:
    sub_365130("", 6);
label_3545f0:
    sub_36bea0();
    goto label_3545f8;
}

