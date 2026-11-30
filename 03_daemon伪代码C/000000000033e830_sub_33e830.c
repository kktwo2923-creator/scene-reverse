// sub_33e830 at 0x33e830, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e830()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0);
    if (x3 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_98 = x0;
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            x2 = x0;
            x0 = stack_98;
        } else {
            x1 = xzr;
            x2 = xzr;
        }
        stack_38 = x1;
        stack_70 = x2;
        x3 = *(void*)(x0);
        x4 = xzr;
        while (true) {
            if (x3 == 0) {
                break;
            } else {
                stack_78 = x3;
                sub_339050(x3, 4, 1);
                x0 = stack_38;
                if (x0 != 0) {
                    sub_35a4b0(stack_70, x0, stack_78, xzr);
                    x0 = stack_38;
                }
                x4 = stack_78;
                x3 = *(void*)(x4 + 0xa0);
                x0 = stack_98;
                x1 = stack_38;
                x2 = stack_70;
                continue;
            }
            break;
        }
        if (x1 != 0) {
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x3 = x2 + 0x320;
                *(void*)(x3) = wzr;
            } else {
                x3 -= 1;
                *(void*)(x2 + 0x350) = w3;
            }
            x3 = *(void*)(x2 + 0x108);
            x5 = x3 - 1;
            *(void*)(x2 + 0x108) = w5;
            if (w3 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
        }
        x2 = *(void*)(x0);
        x3 = *(void*)(x0 + 8);
        stack_40[0] = x2; stack_40[1] = x4;
        stack_50 = w3;
        *(void*)(x0) = xzr;
        *(void*)(x0 + 8) = wzr;
        x2 = *(void*)(x28 + 0x30);
        x0 = *(void*)(x2 + 0xd0);
        if (x0 == 0) {
            x0 += 0x5a0;
            sub_30b8d0(x0, x1, x2, w3);
            x1 = stack_50;
            x2 = stack_40[0]; x3 = stack_40[1];
            if (x3 != 0) {
                x4 = x3;
                *(void*)(x3 + 0xa0) = xzr;
                x3 = *(uint64_t*)0x6bd608;
                if (x3 == 0) {
                    *(uint64_t*)0x6bd600 = x2;
                } else {
                    *(void*)(x3 + 0xa0) = x2;
                }
                *(uint64_t*)0x6bd608 = x4;
                x2 = *(uint64_t*)0x6bd610;
                x1 += x2;
                *(uint64_t*)0x6bd610 = w1;
            }
            stack_40[0] = xzr; stack_40[1] = xzr;
            stack_50 = wzr;
            x0 += 0x5a0;
            sub_30bda0();
            x26 += 0x2f8;
            (*0x6872f8)(stack_34, *(uint64_t*)0x6872f8);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            stack_58[0] = xzr; stack_58[1] = xzr;
            stack_68 = wzr;
            x2 += 0x5f0;
            w2 = *(uint64_t*)0x6bd5f0;
            while (true) {
                if (w2 <= 0) {
                    break;
                } else {
                    x3 = stack_40;
                    if (x3 == 0) {
                        break;
                    } else {
                        if (x3 != 0) {
                            x4 = *(void*)(x3 + 0xa0);
                            stack_40 = x4;
                            if (x4 == 0) {
                                stack_48 = xzr;
                            }
                            x4 = stack_50;
                            x4 -= 1;
                            stack_50 = w4;
                        }
                        *(void*)(x3 + 0xa0) = xzr;
                        x4 = stack_60;
                        if (x4 == 0) {
                            x4 = x3;
                            stack_58 = x3;
                            x5 = x4;
                        } else {
                            x5 = x3;
                            *(void*)(x4 + 0xa0) = x3;
                        }
                        stack_60 = x5;
                        x3 = stack_68;
                        x3 += 1;
                        stack_68 = w3;
                        x2 -= 1;
                        continue;
                    }
                    break;
                }
                break;
            }
            x2 = stack_58;
            if (x2 != 0) {
                stack_80 = x0;
                x1 = stack_68;
                x0 += 0x5a0;
                sub_30b8d0(x0, w1);
                x1 = stack_68;
                x2 = stack_58[0]; x3 = stack_58[1];
                if (x3 != 0) {
                    x4 = x3;
                    *(void*)(x3 + 0xa0) = xzr;
                    x3 = *(uint64_t*)0x6bd608;
                    if (x3 == 0) {
                        *(uint64_t*)0x6bd600 = x2;
                    } else {
                        *(void*)(x3 + 0xa0) = x2;
                    }
                    *(uint64_t*)0x6bd608 = x4;
                    x2 = *(uint64_t*)0x6bd610;
                    x1 += x2;
                    *(uint64_t*)0x6bd610 = w1;
                }
                stack_58[0] = xzr; stack_58[1] = xzr;
                stack_68 = wzr;
                x0 += 0x5a0;
                sub_30bda0();
                x26 += 0x2f8;
                (*0x6872f8)(stack_30, *(uint64_t*)0x6872f8);
                x0 = stack_80;
            }
            sub_345770(x0, sp + 0x40);
            x2 = stack_40;
            if (x2 != 0) {
                x0 += 0x5a0;
                sub_30b8d0();
                x1 = stack_50;
                x2 = stack_40[0]; x3 = stack_40[1];
                if (x3 != 0) {
                    x4 = x3;
                    *(void*)(x3 + 0xa0) = xzr;
                    x3 = *(uint64_t*)0x6bd608;
                    if (x3 == 0) {
                        *(uint64_t*)0x6bd600 = x2;
                    } else {
                        *(void*)(x3 + 0xa0) = x2;
                    }
                    *(uint64_t*)0x6bd608 = x4;
                    x2 = *(uint64_t*)0x6bd610;
                    x1 += x2;
                    *(uint64_t*)0x6bd610 = w1;
                }
                stack_40[0] = xzr; stack_40[1] = xzr;
                stack_50 = wzr;
                x0 += 0x5a0;
                sub_30bda0();
            }
            sub_3652d0();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

