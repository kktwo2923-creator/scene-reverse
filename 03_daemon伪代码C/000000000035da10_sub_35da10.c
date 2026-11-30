// sub_35da10 at 0x35da10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35da10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x290;
        if (x17 <= x16 /* unsigned */) {
label_35dec4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_35dac8:
    stack_98 = x0;
    x3 -= 1;
    x3 = xzr - x3;
    __asm("asr x3, x3, #0x3f");
    x3 &= 8;
    x6 = *(void*)(x4);
    x3 = x4 + x3;
    stack_d0 = x3;
    x4 = x5 - 1;
    stack_90 = x4;
    x1 = xzr;
    while (true) {
        if (x1 >= x4) {
            break;
        } else {
            stack_88 = x1;
            stack_58 = x6;
            x5 = *(void*)(x6 + 0x168)[0]; x7 = *(void*)(x6 + 0x168)[1];
            stack_80 = x7;
            stack_c8 = x5;
            x8 = *(void*)(x3 + (x1 << 3));
            stack_78 = x8;
            x2 = xzr;
            while (true) {
                if (x2 >= x7) {
                    break;
                } else {
                    stack_70 = x2;
                    x9 = *(void*)(x5 + (x2 << 2));
                    x10 = *(void*)(x6 + 0x240);
                    if (x10 != 0) {
                        x0 += 0x6a0;
                        x0 = sub_300170(x0, x10, x9);
                        x9 = *(void*)(x0);
                        x0 = stack_98;
                    } else {
                        x10 = *(void*)(x6 + 0x128);
                        x9 = x10 + x9;
                    }
                    stack_b0 = x9;
                    x0 += 0x8a0;
                    x0 = sub_300170(x0, x0, *(void*)(x9 + 16));
                    x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
                    x5 = stack_b0;
                    x1 = xzr;
                    while (true) {
                        if (x1 >= x4) {
                            goto label_35dbe4;
                        } else {
                            x6 = *(void*)(x3 + (x1 << 3));
                            if (x5 != x6) {
                                x1 += 1;
                                continue;
                            } else {
                                goto label_35dbe0;
                            }
                            break;
                        }
                        break;
                    }
label_35db38:
                    x9 = stack_70;
                    x2 = x9 + 1;
                    x0 = stack_98;
                    x1 = stack_88;
                    x3 = stack_d0;
                    x4 = stack_90;
                    x5 = stack_c8;
                    x6 = stack_58;
                    x7 = stack_80;
                    x8 = stack_78;
                    continue;
                }
                break;
            }
            x5 = *(void*)(x8 + 0x240);
            if (x5 == 0) {
                x0 += 0x6a0;
                sub_3633a0(x0, *(void*)(x8 + 0x170), xzr);
                x27 += 0x730;
                x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                x1 = x4 + 1;
                x2 = *(uint64_t*)0x6b9740;
                if (x2 < x1 /* unsigned */) {
                    stack_a0 = x0;
                    x4 += 0x6a0;
                    sub_366eb0(x3, x1, x2, 1);
                    *(uint64_t*)0x6b9740 = x2;
                    w5 = *(uint64_t*)0x6e5aa0;
                    if (w5 != 0) {
                        x0 = sub_36bbd0(x0, x1, x2, *(uint64_t*)0x6b9730);
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
                    }
                    *(uint64_t*)0x6b9730 = x0;
                    x3 = x0;
                    x0 = stack_a0;
                }
                *(uint64_t*)0x6b9738 = x1;
                x4 = x1 - 1;
                w5 = *(uint64_t*)0x6e5aa0;
                if (w5 != 0) {
                    x6 = stack_78;
                    x0 = sub_36bbe0(x0, x1, x2, x3, x4, *(void*)(x3 + (x4 << 3)), x6, *(void*)(x6 + 0x240));
                    *(void*)(x25) = x0;
                    *(void*)(x25 + 8)[0] = x5; *(void*)(x25 + 8)[1] = x7;
                } else {
                    x6 = stack_78;
                }
                *(void*)(x3 + (x4 << 3)) = x0;
                *(void*)(x6 + 0x240) = x0;
                x3 = *(void*)(x6 + 0x168)[0]; x4 = *(void*)(x6 + 0x168)[1];
                stack_80 = x4;
                stack_c8 = x3;
                x0 = xzr;
                while (true) {
                    if (x0 >= x4) {
                        break;
                    } else {
                        stack_70 = x0;
                        x3 = *(void*)(x3 + (x0 << 2));
                        stack_54 = w3;
                        x4 = *(void*)(x6 + 0x128);
                        x3 = x4 + x3;
                        stack_c0 = x3;
                        x0 += 0x8a0;
                        x0 = sub_300170(x0, stack_98, *(void*)(x3 + 16));
                        x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
                        stack_68 = x4;
                        stack_b8 = x3;
                        x0 = xzr;
                        while (true) {
                            if (x0 >= x4) {
                                goto label_35de50;
                            } else {
                                stack_60 = x0;
                                x0 = *(void*)(x3 + (x0 << 3));
                                stack_a8 = x0;
                                x0 = sp + 0x1a0;
                                *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
                                *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
                                x0 = sp + 0xd8;
                                x1 = 3;
                                while (true) {
                                    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
                                    x1 -= 1;
                                    if (x1 == 0) break;
                                }
                                *(void*)(x0) = xzr;
                                x0 = -0x7f7f7f7f7f7f7f80;
                                stack_d8 = x0;
                                x0 = sp + 0xd8;
                                x0 = sub_365c40(x0);
                                stack_1a8 = x0;
                                x0 = sub_35ded0(stack_c0, stack_a8, sp + 0x1a0);
                                if (((w0 >> 0) & 1) == 0) {
                                    x5 = stack_60;
                                    x0 = x5 + 1;
                                    x3 = stack_b8;
                                    x4 = stack_68;
                                    continue;
                                } else {
                                    goto label_35de48;
                                }
                                break;
                            }
                            break;
                        }
label_35de54:
                        stack_a8 = x0;
                        x3 = stack_78;
                        x0 += 0x6a0;
                        sub_300600(x0, *(void*)(x3 + 0x240), stack_54);
                        w3 = *(uint64_t*)0x6e5aa0;
                        if (w3 != 0) {
                            sub_36bbd0(x0, x1, x2, *(void*)(x0));
                            x4 = stack_a8;
                            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x3;
                        } else {
                            x4 = stack_a8;
                        }
                        *(void*)(x0) = x4;
                        x5 = stack_70;
                        x0 = x5 + 1;
                        x3 = stack_c8;
                        x4 = stack_80;
                        x6 = stack_78;
                        continue;
                    }
                    break;
                }
                x0 = stack_98;
                x1 = stack_88;
                x3 = stack_d0;
                x4 = stack_90;
                x8 = x6;
            }
            x1 += 1;
            x6 = x8;
            continue;
        }
        break;
    }
    return x0;
    x20 = sp - 0x310;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x3 = *(uint64_t*)0x697328;
    if (x3 == 0) {
        return x0;
    } else {
        x1 = *(uint64_t*)0x697250;
        x2 = sp + 0x2d8;
        *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
        *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
        *(void*)(x2 + 0x20)[0] = xzr; *(void*)(x2 + 0x20)[1] = xzr;
        if (x1 <= 8) {
            x3 = sp + 0x1d0;
            x4 = 4;
            while (true) {
                *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
                x4 -= 1;
                if (x4 == 0) break;
            }
            *(void*)(x3) = xzr;
            x3 = -0x7f7f7f7f7f7f7f80;
            stack_1d0 = x3;
            x3 = sp + 0x1d0;
            stack_2e8 = x3;
        }
        x0 += 0x8a0;
        sub_3633a0();
        x3 += 0xb90;
        x3 = *(uint64_t*)0x6b8b90;
        if (x3 == 0) {
            x5 = xzr;
            x4 = xzr;
            x3 = xzr;
        } else {
            x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
            x3 = *(void*)(x3 + 16);
        }
        if (x5 == 0) {
            sub_36bea0();
            goto label_35dec4;
        } else {
            goto label_35dac8;
        }
    }
label_35dbe0:
    goto label_35db38;
label_35dbe4:
    x2 = *(void*)(x0 + 16);
    x1 = x4 + 1;
    if (x2 < x1 /* unsigned */) {
        x4 += 0x660;
        x0 = sub_366eb0(x3, x1, x2, 1);
        x5 = stack_b0;
        x3 = x0;
    }
    stack_68 = x1;
    stack_60 = x2;
    x4 = x1 - 1;
    w6 = *(uint64_t*)0x6e5aa0;
    if (w6 != 0) {
        sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x3 + (x4 << 3)));
        *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
    }
    stack_b8 = x3;
    *(void*)(x3 + (x4 << 3)) = x5;
    x0 += 0x8a0;
    x0 = sub_300600(x0, stack_98, *(void*)(x5 + 16));
    x3 = stack_68;
    x4 = stack_60;
    *(void*)(x0 + 8)[0] = x3; *(void*)(x0 + 8)[1] = x4;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x0));
        x4 = stack_b8;
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x3;
    } else {
        x4 = stack_b8;
    }
    *(void*)(x0) = x4;
    goto label_35db38;
label_35de48:
    x0 = stack_a8;
    goto label_35de54;
label_35de50:
    x0 = stack_c0;
    goto label_35de54;
}

