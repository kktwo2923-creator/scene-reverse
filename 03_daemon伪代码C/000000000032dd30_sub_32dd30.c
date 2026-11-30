// sub_32dd30 at 0x32dd30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32dd30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32e10c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4, w5);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            w5 = stack_30;
            continue;
        }
    }
label_32ddbc:
    x2 += 0xb28;
    *(uint64_t*)0x6b8b28 = x0;
    x1 = x0;
label_32ddd0:
    x0 += 0x7b0;
    sub_30bda0(x0, x1);
    x0 = stack_68;
    x1 = stack_70;
    x2 = stack_78;
    x3 = stack_80;
    w5 = stack_90;
    x4 = stack_50;
label_32ddfc:
    x6 = xzr;
    x7 = xzr;
    while (true) {
        if (x3 > x6) {
            x8 = *(void*)(x2 + (x6 << 3));
            x8 = x7 + x8;
            x8 += (x8 << 10);
            x7 = x8 ^ ((uint64_t)x8 >> 6);
            x6 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x27 = *(void*)(x4);
    x6 = x7 + x1;
    x6 += (x6 << 10);
    x6 ^= ((uint64_t)x6 >> 6);
    x6 += (x6 << 3);
    x6 ^= ((uint64_t)x6 >> 11);
    stack_28 = x6;
    x7 = -0x4595e043ace6e56e;
    __asm("umulh x7, x6, x7");
    __asm("lsr x7, x7, #0x11");
    x8 = 0x2bf1f;
    x7 = x8 * x7;
    x4 += (x7 << 3);
    stack_48 = x4;
    x7 = *(void*)(x4);
    while (true) {
        if (x7 == 0) {
            break;
        } else {
            x8 = *(void*)(x7 + 16);
            if (x0 != x8) {
label_32de74:
                x7 = *(void*)(x7);
                continue;
            } else {
                x8 = *(void*)(x7 + 0x18);
                if (x8 != x6) {
                    goto label_32de74;
                } else {
                    x8 = *(void*)(x7 + 0x20);
                    if (x1 != x8) {
                        goto label_32de74;
                    } else {
                        stack_38 = x7;
                        sub_32dbe0(x7);
                        x2 = stack_80;
                        if (x1 == x2) {
                            x3 = stack_78;
                            x4 = xzr;
                            while (true) {
                                if (x1 <= x4) {
                                    goto label_32e0e8;
                                } else {
                                    x5 = *(void*)(x0 + (x4 << 3));
                                    x6 = *(void*)(x3 + (x4 << 3));
                                    if (x6 == x5) {
                                        x4 += 1;
                                        continue;
                                    } else {
                                        break;
                                    }
                                }
                            }
                            x0 = stack_68;
                            x1 = stack_70;
                            x2 = x3;
                            x3 = stack_80;
                            x4 = stack_48;
                            w5 = stack_90;
                            x6 = stack_28;
                            x7 = stack_38;
                            goto label_32de74;
                        } else {
                            x0 = stack_68;
                            x1 = stack_70;
                            x2 = stack_78;
                            x3 = stack_80;
                            x4 = stack_48;
                            w5 = stack_90;
                            x6 = stack_28;
                            x7 = stack_38;
                            goto label_32de74;
                        }
                    }
                }
            }
        }
    }
    if (((w5 >> 0) & 1) == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 += 0x7b0;
        sub_30b8d0();
        x1 = stack_48;
        x2 = *(void*)(x1);
        x3 = stack_70;
        x4 = stack_28;
        x5 = stack_68;
        while (true) {
            if (x2 == 0) {
                break;
            } else {
                x6 = *(void*)(x2 + 16);
                if (x5 != x6) {
label_32df28:
                    x2 = *(void*)(x2);
                    continue;
                } else {
                    x6 = *(void*)(x2 + 0x18);
                    if (x6 != x4) {
                        goto label_32df28;
                    } else {
                        x6 = *(void*)(x2 + 0x20);
                        if (x3 != x6) {
                            goto label_32df28;
                        } else {
                            stack_30 = x2;
                            sub_32dbe0(x2);
                            x2 = stack_80;
                            if (x1 == x2) {
                                x3 = stack_78;
                                x4 = xzr;
                                while (true) {
                                    if (x1 <= x4) {
                                        goto label_32e084;
                                    } else {
                                        x5 = *(void*)(x0 + (x4 << 3));
                                        x6 = *(void*)(x3 + (x4 << 3));
                                        if (x6 == x5) {
                                            x4 += 1;
                                            continue;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                x1 = stack_48;
                                x2 = stack_30;
                                x3 = stack_70;
                                x4 = stack_28;
                                x5 = stack_68;
                                goto label_32df28;
                            } else {
                                x1 = stack_48;
                                x2 = stack_30;
                                x3 = stack_70;
                                x4 = stack_28;
                                x5 = stack_68;
                                goto label_32df28;
                            }
                        }
                    }
                }
            }
        }
        x0 = sub_32db40(x5, stack_80);
        x0 = sub_32dbe0(x0);
        x2 = stack_80;
        __asm("csel x2, x2, x1, gt");
        x1 = stack_78;
        if (x0 != x1) {
            __asm("lsl x2, x2, #0x3");
            sub_36c0b0();
        }
        x1 = stack_28;
        x2 = stack_70;
        x3 = stack_40;
        *(void*)(x3 + 0x18)[0] = x1; *(void*)(x3 + 0x18)[1] = x2;
        x1 = stack_68;
        if (x1 != 1) {
            if (x1 != 3) {
                x0 += 0xb18;
            } else {
                x0 += 0xb20;
            }
        } else {
            x0 += 0xb10;
        }
        x1 = stack_48;
        x2 = *(void*)(x1);
        *(void*)(x3) = x2;
        x2 = *(void*)(x0);
        *(void*)(x1) = x3;
        x0 += 0x7b0;
        sub_30bda0(x0, x1, x2, x3);
        x0 = stack_40;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_90 = w5;
    stack_80 = x3;
    stack_78 = x2;
    x4 += 0xb28;
    x4 = *(uint64_t*)0x6b8b28;
    if (x4 == 0) {
        x0 += 0x7b0;
        sub_30b8d0();
        x1 += 0xb28;
        x1 = *(uint64_t*)0x6b8b28;
        if (x1 != 0) {
            goto label_32ddd0;
        } else {
            x1 += 0xb98;
            x0 = sub_312ca0(0x15f8f8, x1, "g", 0x15);
            if (x0 == 0) {
                sub_365130("", 0x1f);
                goto label_32e10c;
            } else {
                goto label_32ddbc;
            }
        }
    }
    goto label_32ddfc;
label_32e084:
    x0 += 0x7b0;
    sub_30bda0();
    x0 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32e0e8:
    x0 = stack_38;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

