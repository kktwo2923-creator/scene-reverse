// sub_34b3f0 at 0x34b3f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34b3f0(int64_t x0)
{
    stack_70 = x30;
    stack_8 = x29;
    if (((w0 >> 0) & 1) == 0) {
        x3 = 1;
        *(uint64_t*)0x6e65c0 = w3;
    }
    w3 = *(uint64_t*)0x6e65be;
    if (((w3 >> 0) & 1) != 0) {
label_34b424:
        if (((w0 >> 0) & 1) != 0) {
label_34b434:
            x0 = xzr;
            while (true) {
                if (w0 >= 0x41 /* unsigned */) {
                    break;
                } else {
                    __asm("ubfiz x3, x0, #0x3, #0x20");
                    x3 += (x3 << 1);
                    x4 += 0x4a0;
                    x5 = *(void*)(x4 + x3);
                    if (w5 != 0) {
                        if (((w5 >> 4) & 1) == 0) {
                            stack_2c = w0;
                            stack_58 = x3;
                            w3 = w0;
                            stack_50 = x3;
                            x4 += 0xf40;
                            x3 = x4 + (x3 << 3);
                            stack_30[0] = xzr; stack_30[1] = xzr;
                            stack_40[0] = xzr; stack_40[1] = xzr;
                            sub_304240(x0, xzr, sp + 0x30, x3);
                            x3 = stack_30;
                            x4 = stack_50;
                            x5 += 0xf40;
                            *(void*)(x5 + (x4 << 3)) = x3;
                            w0 = stack_2c;
                            if (w0 == 0) {
label_34b4dc:
                                w3 = *(uint64_t*)0x698346;
                                if (((w3 >> 0) & 1) != 0) {
label_34b500:
                                    x3 = stack_58;
                                    x6 += 0x4a0;
                                    x3 = *(void*)(x6 + x3);
                                    if (((w3 >> 6) & 1) == 0) {
                                        w7 = *(uint64_t*)0x6e65be;
                                        if (((w7 >> 0) & 1) != 0) {
label_34b534:
                                            if (((w3 >> 3) & 1) != 0) {
label_34b550:
                                                x1 = 1;
                                            } else {
                                                if (w0 == 13) {
                                                    goto label_34b550;
                                                } else {
                                                    if (w0 == 0x17) {
                                                        goto label_34b550;
                                                    } else {
                                                        x1 = xzr;
                                                    }
                                                }
                                            }
                                        } else {
                                            w7 = *(uint64_t*)0x6e65bd;
                                            if (((w7 >> 0) & 1) == 0) {
                                                goto label_34b550;
                                            } else {
                                                goto label_34b534;
                                            }
                                        }
                                    } else {
                                        x1 = xzr;
                                    }
                                } else {
                                    if (w0 != 0x21) {
                                        goto label_34b500;
                                    } else {
                                        x6 += 0x4a0;
                                        x1 = 1;
                                    }
                                }
                            } else {
                                if (w0 > 2 /* unsigned */) {
                                    goto label_34b4dc;
                                } else {
                                    x3 = stack_60;
                                    x3 = *(void*)(x3);
                                    if (x3 != 1) {
                                        goto label_34b4dc;
                                    } else {
                                        x6 += 0x4a0;
                                        x1 = xzr;
                                    }
                                }
                            }
                            if (((w1 >> 0) & 1) != 0) {
                                x2 = 1;
                                x3 += 0x240;
                                sub_332ac0(x0, &sub_34be70, w2);
                                w0 = stack_2c;
                                x4 += 0x4a0;
                            } else {
                                x3 = *(void*)(x5 + (x4 << 3));
                                if (x3 != 0) {
                                    if (x3 != 1) {
                                        sub_332b40();
                                        w0 = stack_2c;
                                        x5 += 0xf40;
                                        x6 += 0x4a0;
                                    } else {
                                        __asm("ubfx x3, x0, #0x5, #0x1b");
                                        x4 += 0xee0;
                                        w7 = *(void*)(x4 + (x3 << 2));
                                        x3 = x4 + (x3 << 2);
                                        x4 = x0 & 0x1f;
                                        x8 = 1;
                                        __asm("lsl x4, x8, x4");
                                        x4 = x7 | x4;
                                        *(void*)(x3) = w4;
                                    }
                                }
                                x4 += 0x4a0;
                            }
                        }
                    }
                    x0 += 1;
                    continue;
                }
                break;
            }
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        }
    } else {
        w3 = *(uint64_t*)0x6e65bd;
        if (((w3 >> 0) & 1) == 0) {
            goto label_34b434;
        } else {
            goto label_34b424;
        }
    }
}

