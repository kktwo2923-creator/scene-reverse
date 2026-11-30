// sub_2fbcb0 at 0x2fbcb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fbcb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fbed4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_2fbe30:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x4 = *(void*)(x0 + 0x28)[0]; x5 = *(void*)(x0 + 0x28)[1];
    stack_40 = x4;
    __asm("cset x5, ge");
    while (true) {
        stack_37 = w5;
        if (((w5 >> 0) & 1) == 0) {
label_2fbd90:
            if (((w5 >> 0) & 1) == 0) {
                *(void*)(x0 + 0x28) = xzr;
            }
            x6 = *(void*)(x0 + 16)[0]; x7 = *(void*)(x0 + 16)[1];
            x8 = *(void*)(x0 + 0x20)[0]; x9 = *(void*)(x0 + 0x20)[1];
            if (x7 < x9 /* unsigned */) {
                goto label_2fbec0;
            } else {
                x26 = *(void*)(x0)[0]; x0 = *(void*)(x0)[1];
                x5 = x9 - x8;
                x5 = x9 & ((int64_t)x5 >> 63);
                (*x4)(x0, x5 + x6, x7 - x9, x8 - x9, *(void*)(x26));
                if (x1 != 0) {
                    goto label_2fbea4;
                } else {
                    x4 = stack_58;
                    x5 = *(void*)(x4 + 0x28);
                    x1 = x5 + x0;
                    *(void*)(x4 + 0x28) = x1;
                    if (x1 == 0) {
                        goto label_2fbe8c;
                    } else {
                        x2 = *(void*)(x4 + 0x20);
                        if (x2 < x1 /* unsigned */) {
                            goto label_2fbebc;
                        } else {
                            stack_38 = x0;
                            x0 = sub_2f3af0(*(void*)(x4 + 16), x1, x2, 10);
                            x4 = stack_58;
                            *(void*)(x4 + 0x30) = x0;
                            w1 = stack_37;
                            if (((w1 >> 0) & 1) != 0) {
                                goto label_2fbe5c;
                            } else {
                                x1 = stack_40;
                                if (x1 == 0) {
                                    goto label_2fbe5c;
                                } else {
                                    if (((x0 >> 63) & 1) == 0) {
                                        x0 = 1;
label_2fbce0:
                                        x4 = x1;
                                        x5 = x0;
                                        x0 = stack_58;
                                        continue;
                                    } else {
                                        x0 = stack_38;
                                        if (x0 == 0) {
                                            goto label_2fbe44;
                                        } else {
                                            x0 = xzr;
                                            goto label_2fbce0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            x6 = *(void*)(x0 + 16)[0]; x7 = *(void*)(x0 + 16)[1];
            x8 = *(void*)(x0 + 0x20)[0]; x9 = *(void*)(x0 + 0x20)[1];
            if (x8 < x9 /* unsigned */) {
                goto label_2fbecc;
            } else {
                x10 = *(void*)(x0 + 0x30);
                x11 = x10 + 1;
                if (x9 < x11 /* unsigned */) {
                    goto label_2fbec8;
                } else {
                    x8 -= x10;
                    x9 -= x10;
                    x9 -= 1;
                    x8 -= 1;
                    x8 = xzr - x8;
                    __asm("csel x2, x9, x7, gt");
                    x7 = x11 & ((int64_t)x8 >> 63);
                    x1 = x7 + x6;
                    if (x7 != 0) {
                        sub_36c0b0(x6);
                        x0 = stack_58;
                        x4 = stack_40;
                        w5 = stack_37;
                    }
                    x6 = *(void*)(x0 + 0x28)[0]; x7 = *(void*)(x0 + 0x28)[1];
                    x6 -= x7;
                    x1 = x6 - 1;
                    *(void*)(x0 + 0x28) = x1;
                    x2 = *(void*)(x0 + 0x20);
                    if (x2 < x1 /* unsigned */) {
                        goto label_2fbec4;
                    } else {
                        x0 = sub_2f3af0(*(void*)(x0 + 16), x1, x2, 10);
                        x4 = stack_58;
                        *(void*)(x4 + 0x30) = x0;
                        if (((x0 >> 63) & 1) == 0) {
                            break;
                        } else {
                            x0 = x4;
                            x4 = stack_40;
                            w5 = stack_37;
                            goto label_2fbd90;
                        }
                    }
                }
            }
        }
    }
    goto label_2fbe30;
label_2fbe44:
    x27 += 0xad0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fbe5c:
    if (((x0 >> 63) & 1) == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0xab0;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_2fbe8c:
    x27 += 0xad0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fbea4:
    x27 += 0xac0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fbebc:
    sub_36bea0();
label_2fbec0:
    sub_36bea0();
label_2fbec4:
    sub_36bea0();
label_2fbec8:
    sub_36bea0();
label_2fbecc:
    sub_36bea0();
    goto label_2fbed4;
}

