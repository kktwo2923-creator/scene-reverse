// sub_31cee0 at 0x31cee0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31cee0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_31d1d4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_31d1a4:
    x1 = *(void*)(x0 + 0x848);
    x0 = x2 + x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e5aa0;
    if (((w2 >> 0) & 1) == 0) {
label_31d1c0:
        sub_365130("", 0x18);
        goto label_31d1d4;
    }
    stack_48 = x0;
    stack_50 = x1;
    x2 = *(void*)(x0 + 0x848);
    x3 = *(void*)(x28 + 0x30);
    x2 = xzr - x2;
    x3 = *(void*)(x3 + 0xb8);
    stack_30 = x3;
    while (true) {
label_31cf30:
        w4 = *(void*)(x3 + 0xb1);
        if (((w4 >> 0) & 1) == 0) {
            x4 += 0xe04;
            w4 = *(uint64_t*)0x6e5e04;
            __asm("ubfx x4, x4, #0x0, #0x8");
            __asm("cset x4, eq");
        } else {
            x4 = xzr;
        }
    }
    goto label_31d1a4;
label_31cf24:
    x0 = x1;
    x1 = stack_50;
    x3 = stack_30;
    goto label_31cf30;
    if (((w4 >> 0) & 1) != 0) {
        x4 = *(void*)(x0 + 0x848);
        x4 = x2 + x4;
        if (x1 > x4) {
            stack_18 = x2;
            x4 = *(uint64_t*)0x6bb820;
            if (x4 == 0) {
                sub_325ad0();
                x0 = stack_48;
                x1 = stack_50;
                x2 = stack_18;
                x3 = stack_30;
            }
            x4 = *(void*)(x0 + 8);
            if (x4 == 0) {
label_31cfc4:
                x4 = xzr;
label_31cfc8:
                if (x4 != 0) {
                    x5 = xzr;
label_31d0e4:
                    if (x4 != 0) {
                        sub_31f930(x4, x0);
label_31d108:
                        x1 = stack_48;
                        x2 = *(void*)(x1 + 0x848);
                        if (x2 < 0x7d0) {
                            x2 = stack_18;
                        } else {
                            w3 = *(uint64_t*)0x6e65b0;
                            if (((w3 >> 0) & 1) == 0) {
                                x3 += 0xa00;
                                while (true) {
                                    __asm("ldaxr x4, [x3]");
                                    x4 += x2;
                                    __asm("stlxr w27, x4, [x3]");
                                    if (x27 == 0) break;
                                }
                            } else {
                                x3 += 0xa00;
                                __asm("ldaddal x2, x4, [x3]");
                                x4 += x2;
                            }
                            x3 = *(void*)(x1 + 0x848);
                            *(void*)(x1 + 0x848) = xzr;
                            x4 = stack_18;
                            x2 = x4 + x3;
                        }
                        w3 = *(void*)(x1 + 0x851);
                        if (((w3 >> 0) & 1) != 0) {
                            *(void*)(x1 + 0x851) = wzr;
                            w3 = *(uint64_t*)0x6e6600;
                            if (w3 == 1) {
                                x0 += 0x960;
                                sub_320340(x0, x1, x2);
                                x1 = stack_48;
                                x2 = stack_28;
                            }
                        }
                        goto label_31cf24;
                    } else {
                        if (x5 != 0) {
                            sub_31ef60(x5, x0);
                            goto label_31d108;
                        }
                    }
                } else {
                    w4 = *(void*)(x0 + 0x18)[0]; w5 = *(void*)(x0 + 0x18)[1];
                    if (w4 != w5) {
                        x5 = x0 + 0x20;
                        x6 = x4 & 0xff;
                        x4 += 1;
                        x5 = *(void*)(x5 + (x6 << 3));
                        *(void*)(x0 + 0x18) = w4;
                    } else {
                        x5 = xzr;
                    }
                    if (x5 == 0) {
                        x0 = sub_3257c0();
                        if (x0 == 0) {
                            x0 = sub_31e1c0(stack_48);
                            if (x0 == 0) {
                                sub_330a60();
                                x0 = sub_3257c0(stack_48);
                                if (x0 == 0) {
                                    stack_20 = x0;
                                    x0 = sub_31e1c0(stack_48);
                                    if (x0 != 0) {
label_31d0a4:
                                        x1 = x0;
                                        x0 = stack_20;
label_31d0ac:
                                        x2 = x0;
                                        x0 = x1;
                                        x1 = x2;
label_31d0b8:
                                        x2 = x1;
                                        x1 = x0;
                                        x0 = x2;
label_31d0c4:
                                        x2 = stack_18;
                                        x3 = stack_30;
                                        x5 = x1;
                                        x4 = x0;
                                        x0 = stack_48;
                                        x1 = stack_50;
                                        goto label_31d0e4;
                                    } else {
                                        x1 += 0xa98;
                                        w1 = *(uint64_t*)0x6bca98;
                                        x2 += 0xa9c;
                                        w2 = *(uint64_t*)0x6bca9c;
                                        if (w2 <= w1 /* unsigned */) {
label_31d074:
                                            sub_31ed20(stack_48);
                                            goto label_31d0a4;
                                        } else {
                                            sub_31c870();
                                            if (((w1 >> 0) & 1) != 0) {
                                                x0 = sub_31aa70(stack_48, x0, xzr);
                                                x3 = stack_18;
                                                x3 += x0;
                                                x1 = stack_48;
                                                x2 = x3;
                                                goto label_31cf24;
                                            } else {
                                                goto label_31d074;
                                            }
                                        }
                                    }
                                } else {
                                    x1 = xzr;
                                    goto label_31d0ac;
                                }
                            } else {
                                x1 = xzr;
                                goto label_31d0b8;
                            }
                        } else {
                            x1 = xzr;
                            goto label_31d0c4;
                        }
                    } else {
                        x4 = xzr;
                        goto label_31d0e4;
                    }
                }
            } else {
                x5 = *(void*)(x4 + 16);
                if (x5 == 0) {
                    goto label_31cfc4;
                } else {
                    x5 -= 1;
                    *(void*)(x4 + 16) = x5;
                    if (x5 >= 0xfd /* unsigned */) {
                        sub_36bea0(0xfd);
                        goto label_31d1c0;
                    } else {
                        x4 += 0x18;
                        x4 = *(void*)(x4 + (x5 << 3));
                        goto label_31cfc8;
                    }
                }
            }
        }
    }
    goto label_31d1a4;
}

