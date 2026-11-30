// sub_31aa70 at 0x31aa70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31aa70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_14;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_a0 = x30;
    stack_8 = x29;
    stack_a8 = x0;
    stack_b0 = w1;
    stack_b4 = w2;
    stack_48 = xzr;
    w5 = *(uint64_t*)0x6bbaf0;
    if (w1 < w5 /* unsigned */) {
label_31aaec:
        w5 = *(uint64_t*)0x6bbaf4;
        if (w1 < w5 /* unsigned */) {
label_31ab3c:
            if (w1 != 0) {
                if (w1 == 1) {
                    x0 += 0x308;
                    sub_3699f0(x0);
                    x0 = xzr;
                } else {
                    if (w1 != 2) {
                        w3 = *(uint64_t*)0x6bbaf8;
                        if (w1 < w3 /* unsigned */) {
label_31aba0:
                            w3 = *(uint64_t*)0x6bbafc;
                            if (w1 < w3 /* unsigned */) {
label_31acb0:
                                sub_336a30();
                                sub_365130("markroot: bad index", 0x13);
label_31acc4:
                                stack_58 = x5;
                                x6 = x5 + 0x18;
                                w6 = *(void*)(x6);
                                x5 += 0x20;
                                __asm("ubfiz x6, x6, #0x3, #0x20");
                                x2 += 0x778;
                                sub_31d1f0(x5, x6 + (x6 << 1), x2, x0, xzr);
                                x5 = stack_58;
                                x5 = *(void*)(x5 + 16);
                                x0 = stack_a8;
                                w2 = stack_b4;
label_31ad04:
                                if (x5 != 0) {
                                    goto label_31acc4;
                                }
                                x0 = xzr;
                            } else {
                                w4 = *(uint64_t*)0x6bbb00;
                                if (w1 >= w4 /* unsigned */) {
                                    goto label_31acb0;
                                } else {
                                    x27 += 0xb08;
                                    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                                    x1 -= x3;
                                    if (x1 >= x5 /* unsigned */) {
                                        sub_36bea0();
                                        goto label_31acb0;
                                    } else {
                                        x1 = *(void*)(x4 + (x1 << 3));
                                        x27 = *(void*)(x1);
                                        x3 = x1 + 0x90;
                                        w3 = *(void*)(x3);
                                        if (w3 == 4) {
label_31ac00:
                                            x3 = *(void*)(x1 + 0xa8);
                                            if (x3 == 0) {
                                                x3 = *(uint64_t*)0x6bbaa8;
                                                *(void*)(x1 + 0xa8) = x3;
                                            }
                                        } else {
                                            if (w3 == 3) {
                                                goto label_31ac00;
                                            }
                                        }
                                        x2 = &sub_31ae60;
                                        stack_78[0] = x2; stack_78[1] = x1;
                                        x1 = sp + 0x48;
                                        stack_88[0] = x1; stack_88[1] = x0;
                                        x0 = sp + 0x78;
                                        sub_3699f0(x0);
                                        x0 += 0xa08;
                                    }
                                }
                            }
                        } else {
                            w4 = *(uint64_t*)0x6bbafc;
                            if (w1 >= w4 /* unsigned */) {
                                goto label_31aba0;
                            } else {
                                x2 = x1 - x3;
                                sub_31b170(x0, w2);
                                x0 = xzr;
                            }
                        }
                    } else {
                        x5 += 0x3a0;
                        x5 = *(uint64_t*)0x6bb3a0;
                        goto label_31ad04;
                    }
                }
            } else {
                x5 = *(uint64_t*)0x6e57a8;
                while (true) {
                    if (x5 != 0) {
                        stack_50 = x5;
                        x6 = x5 + 16;
                        w6 = *(void*)(x6);
                        x5 += 0x18;
                        __asm("ubfiz x6, x6, #0x3, #0x20");
                        x2 += 0xdc0;
                        sub_31d1f0(x5, x6 + (x6 << 2), x2, x0, xzr);
                        x5 = stack_50;
                        x5 = *(void*)(x5);
                        x0 = stack_a8;
                        w2 = stack_b4;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                x0 = xzr;
            }
        } else {
            w5 = *(uint64_t*)0x6bbaf8;
            if (w1 >= w5 /* unsigned */) {
                goto label_31ab3c;
            } else {
                x5 += 0xb90;
                x5 = *(uint64_t*)0x6b8b90;
                if (x5 == 0) {
                    x6 = xzr;
                    x5 = xzr;
                } else {
                    x5 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
                }
                stack_38 = x6;
                stack_68 = x5;
                x3 = xzr;
                while (true) {
                    if (x6 > x3) {
                        stack_60 = x3;
                        x5 = *(void*)(x5 + (x3 << 3));
                        x6 = *(void*)(x5 + 0xe0)[0]; x7 = *(void*)(x5 + 0xe0)[1];
                        x7 -= x6;
                        w5 = *(uint64_t*)0x6bbaf4;
                        x5 = x1 - x5;
                        x0 = sub_31af90(x6, x7, *(void*)(x5 + 0x238), x0, w5);
                        x5 = stack_48;
                        x5 += x0;
                        stack_48 = x5;
                        x5 = stack_60;
                        x3 = x5 + 1;
                        x0 = stack_a8;
                        w1 = stack_b0;
                        w2 = stack_b4;
                        x5 = stack_68;
                        x6 = stack_38;
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                x0 += 0xa10;
            }
        }
    } else {
        w5 = *(uint64_t*)0x6bbaf4;
        if (w1 >= w5 /* unsigned */) {
            goto label_31aaec;
        } else {
            x5 += 0xb90;
            x5 = *(uint64_t*)0x6b8b90;
            if (x5 == 0) {
                x6 = xzr;
                x5 = xzr;
            } else {
                x5 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
            }
            stack_40 = x6;
            stack_70 = x5;
            x3 = xzr;
            while (true) {
                if (x6 > x3) {
                    stack_60 = x3;
                    x5 = *(void*)(x5 + (x3 << 3));
                    x6 = *(void*)(x5 + 0xd0)[0]; x7 = *(void*)(x5 + 0xd0)[1];
                    x7 -= x6;
                    w5 = *(uint64_t*)0x6bbaf0;
                    x5 = x1 - x5;
                    x0 = sub_31af90(x6, x7, *(void*)(x5 + 0x228), x0, w5);
                    x5 = stack_48;
                    x5 += x0;
                    stack_48 = x5;
                    x5 = stack_60;
                    x3 = x5 + 1;
                    x0 = stack_a8;
                    w1 = stack_b0;
                    w2 = stack_b4;
                    x5 = stack_70;
                    x6 = stack_40;
                    continue;
                } else {
                    break;
                }
                break;
            }
            x0 += 0xa10;
        }
    }
    if (x0 != 0) {
        x1 = stack_48;
        if (x1 != 0) {
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr x2, [x0]");
                    x2 += x1;
                    __asm("stlxr w27, x2, [x0]");
                    if (x27 == 0) break;
                }
            } else {
                __asm("ldaddal x1, x2, [x0]");
                x2 += x1;
            }
            w0 = stack_b4;
            if (((w0 >> 0) & 1) != 0) {
                sub_31bf40(stack_48);
            }
        }
    }
    x0 = stack_48;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

