// sub_2fd020 at 0x2fd020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fd020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0x14);
    if (((w2 >> 3) & 1) != 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_60 = x1;
        w2 = *(void*)(x0 + 0x17);
        x3 = x2;
        if (w3 <= 0x11 /* unsigned */) {
            x2 -= 13;
            __asm("ubfx x2, x2, #0x0, #0x8");
            if (w2 > 3 /* unsigned */) {
                if (w3 != 0x11) {
label_2fd15c:
                    x1 = x0;
                    x0 += 0x580;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    stack_58 = x0;
                    x2 = xzr;
                    while (true) {
                        x3 = *(void*)(x0 + 0x40);
                        if (x2 >= x3 /* unsigned */) {
                            goto label_2fd1c8;
                        } else {
                            stack_18 = x2;
                            x0 = *(void*)(x0 + 0x30);
                            x3 = *(void*)(x0);
                            x0 = sub_2fd020(x0, x3 * x2);
                            if (x0 == 0) {
                                x3 = stack_18;
                                x2 = x3 + 1;
                                x0 = stack_58;
                                x1 = stack_60;
                                continue;
                            } else {
                                break;
                            }
                        }
                    }
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
label_2fd134:
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            if (w3 == 0x14) {
                x2 = *(void*)(x0 + 0x40);
                if (x2 != 0) {
                    x2 = *(void*)(x1);
                    if (x2 == 0) {
                        x0 = xzr;
                        x1 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x2 = *(void*)(x2 + 8);
                        x3 = x1 + 8;
label_2fd0b8:
                        x4 = *(void*)(x2 + 0x18);
                        if (x4 == 0) {
                            x0 += 0x580;
                            x1 = x2;
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            w4 = *(void*)(x2 + 0x14);
                            if (((w4 >> 5) & 1) == 0) {
                                sub_2fd020(x2, *(void*)(x3));
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                sub_2fd020(x2, x3);
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    }
                } else {
                    x2 = *(void*)(x1);
                    if (x2 == 0) {
                        x0 = xzr;
                        x1 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x3 = x1 + 8;
                        goto label_2fd0b8;
                    }
                }
            } else {
                if (w3 == 0x18) {
                    goto label_2fd134;
                } else {
                    if (w3 != 0x19) {
                        goto label_2fd15c;
                    } else {
                        x2 = *(void*)(x0 + 0x38)[0]; x3 = *(void*)(x0 + 0x38)[1];
                        stack_30 = x3;
                        x0 = xzr;
                        while (true) {
                            if (x0 >= x3) {
                                goto label_2fd240;
                            } else {
                                stack_28 = x0;
                                stack_40 = x2;
                                x0 = *(void*)(x2)[0]; x1 = *(void*)(x2)[1];
                                stack_38 = x1;
                                x1 = *(void*)(x2 + 16);
                                x0 = sub_2f2070(x0, x1);
                                if (((w0 >> 0) & 1) != 0) {
label_2fd1dc:
                                    x4 = stack_40;
                                    x2 = x4 + 0x18;
                                    x4 = stack_28;
                                    x0 = x4 + 1;
                                    x1 = stack_60;
                                    x3 = stack_30;
                                    continue;
                                } else {
                                    x2 = stack_60;
                                    x3 = stack_20;
                                    x0 = sub_2fd020(stack_38, x2 + x3);
                                    if (x0 == 0) {
                                        goto label_2fd1dc;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            }
        }
    }
label_2fd1c8:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fd240:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

