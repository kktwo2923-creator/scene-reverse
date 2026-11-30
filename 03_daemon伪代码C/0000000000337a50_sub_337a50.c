// sub_337a50 at 0x337a50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337a50(int64_t x0)
{
    stack_80 = x30;
    stack_8 = x29;
    x5 = *(void*)(x0 + 0x20);
    if (x5 != 0) {
        sub_365130("", 0x20);
        __halt(); /* stops here */
    } else {
        w5 = *(void*)(x0 + 0x3c);
        if (((w5 >> 0) & 1) != 0) {
label_337ce8:
            sub_365130("", 0x26);
            sub_365130("", 0x20);
            __halt(); /* stops here */
        } else {
            x5 = *(void*)(x0 + 8);
            if (x5 != 0) {
label_337cd8:
                sub_365130("", 0x20);
                goto label_337ce8;
            } else {
                x5 = *(void*)(x0 + 16);
                if (x5 != 0) {
label_337cc8:
                    sub_365130("", 0x20);
                    goto label_337cd8;
                } else {
                    x5 = *(void*)(x0 + 0x48);
                    if (x5 != 0) {
label_337cb8:
                        sub_365130(" m->g0 stackstartm: P required for spinning=trueupdateMaxProcsGoroutine: phase errorruntime: wrong goroutine in newstack...", 0x24);
                        goto label_337cc8;
                    } else {
                        x5 = *(void*)(x0 + 0x60);
                        if (x5 != 0) {
label_337ca8:
                            sub_365130("", 0x1d);
                            goto label_337cb8;
                        } else {
                            x5 = *(void*)(x28 + 0x88);
                            if (x5 != 0) {
label_337c98:
                                sub_365130("", 0x2b);
                                goto label_337ca8;
                            } else {
                                stack_88 = x0;
                                x5 = *(void*)(x28 + 0x30);
                                x6 = *(void*)(x5 + 0x108);
                                x6 += 1;
                                *(void*)(x5 + 0x108) = w6;
                                x5 = *(void*)(x28 + 0x30);
                                stack_58 = x5;
                                x6 = *(void*)(x5 + 0xd0);
                                stack_70 = x6;
                                x27 = x6 + 0x9b8;
                                x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
                                if (x7 != x8) {
label_337adc:
                                    x27 = x6 + 0x9b0;
                                    x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
                                    x2 = *(void*)(x6 + 0x9c0);
                                    x1 = x8 + 1;
                                    if (x2 < x1 /* unsigned */) {
                                        x4 += 0xae0;
                                        sub_366eb0(x7, x1, x2, 1);
                                        x5 = stack_70;
                                        *(void*)(x5 + 0x9c0) = x2;
                                        w6 = *(uint64_t*)0x6e5aa0;
                                        if (w6 != 0) {
                                            x0 = sub_36bbd0(x0, x1, *(void*)(x5 + 0x9b0));
                                            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                                        }
                                        *(void*)(x5 + 0x9b0) = x0;
                                        x6 = x5;
                                        x7 = x0;
                                        x0 = stack_88;
                                        x5 = stack_58;
                                    }
                                    *(void*)(x6 + 0x9b8) = x1;
                                    x1 -= 1;
                                    w2 = *(uint64_t*)0x6e5aa0;
                                    if (w2 != 0) {
                                        x0 = sub_36bbd0(x0, x1, *(void*)(x7 + (x1 << 3)));
                                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                                    }
                                    *(void*)(x7 + (x1 << 3)) = x0;
                                    x0 = *(void*)(x5 + 0x108);
                                    x1 = x0 - 1;
                                    *(void*)(x5 + 0x108) = w1;
                                    if (w0 == 1) {
                                        w0 = *(void*)(x28 + 0xb1);
                                        if (((w0 >> 0) & 1) != 0) {
                                            x0 = -0x522;
                                            *(void*)(x28 + 16) = x0;
                                        }
                                    }
                                    x29 = stack_8;
                                    x30 = stack_0;
                                    return x0;
                                } else {
                                    x1 = xzr;
                                    x2 = xzr;
                                    while (true) {
                                        x27 = x6 + 0x9b0;
                                        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                                        x7 = *(void*)(x6 + 0x9c0);
                                        if (x4 <= ((uint64_t)x7 >> 1)) {
                                            break;
                                        } else {
                                            x4 -= 1;
                                            x7 = *(void*)(x3 + (x4 << 3));
                                            w8 = *(uint64_t*)0x6e5aa0;
                                            if (w8 != 0) {
                                                x8 = *(void*)(x3 + (x4 << 3));
                                                sub_36bbc0();
                                                *(void*)(x25) = x8;
                                            }
                                            *(void*)(x3 + (x4 << 3)) = xzr;
                                            x3 = *(void*)(x6 + 0x9c0);
                                            if (x3 < x4 /* unsigned */) {
                                                goto label_337c94;
                                            } else {
                                                *(void*)(x6 + 0x9b8) = x4;
                                                if (x1 == 0) {
                                                    x1 = x7;
                                                } else {
                                                    x27 = *(void*)(x2);
                                                    w3 = *(uint64_t*)0x6e5aa0;
                                                    if (w3 != 0) {
                                                        sub_36bbd0(x0, x1, x2, *(void*)(x2 + 8));
                                                        *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x3;
                                                    }
                                                    *(void*)(x2 + 8) = x7;
                                                }
                                                x2 = x7;
                                                continue;
                                            }
                                        }
                                    }
                                    x0 += 0x660;
                                    sub_30b8d0(x0, x1, x2);
                                    x1 = stack_60;
                                    x27 = *(void*)(x1);
                                    x2 = *(uint64_t*)0x6bd668;
                                    w3 = *(uint64_t*)0x6e5aa0;
                                    if (w3 != 0) {
                                        sub_36bbf0(x0, x1, x2, *(void*)(x1 + 8), *(uint64_t*)0x6bd668);
                                        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
                                        x3 = stack_68;
                                        *(void*)(x25 + 16)[0] = x3; *(void*)(x25 + 16)[1] = x4;
                                    } else {
                                        x3 = stack_68;
                                    }
                                    x0 += 0x660;
                                    sub_30bda0(x0, x1, x2, x3);
                                    x0 = stack_88;
                                    x5 = stack_58;
                                    x6 = stack_70;
                                    goto label_337adc;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
label_337c94:
    sub_36bea0();
    goto label_337c98;
}

