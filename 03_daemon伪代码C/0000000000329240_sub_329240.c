// sub_329240 at 0x329240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_329240()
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
    stack_20 = x30;
    stack_8 = x29;
    x0 = sub_326510(x0, x1);
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = *(void*)(x0 + 0x18);
        x2 = stack_28;
        x1 = x2 - x1;
        x2 = x0 + 0x80;
        while (true) {
            x3 = *(void*)(x2);
            if (x3 == 0) {
                goto label_3292e0;
            } else {
                x4 = *(void*)(x3 + 8);
                if (x4 != x1) {
label_3292b8:
                    if (/* Above */ flags) {
                        goto label_3292d8;
                    } else {
                        if (/* Ne */ flags) {
label_329290:
                            x2 = x3;
                            continue;
                        } else {
                            w2 = *(void*)(x3 + 16);
                            if (w2 <= 8 /* unsigned */) {
                                goto label_329290;
                            } else {
                                goto label_3292cc;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                } else {
                    w5 = *(void*)(x3 + 16);
                    if (w5 == 8) {
                        goto label_3292d0;
                    } else {
                        goto label_3292b8;
                    }
                    break;
                }
                break;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_3292d8:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3292d0:
    x3 = stack_30;
    while (true) {
        x4 = *(void*)(x2);
        if (x4 == 0) {
            goto label_329358;
        } else {
            x5 = *(void*)(x4 + 8);
            if (x5 != x1) {
label_32932c:
                if (/* Above */ flags) {
                    goto label_329350;
                } else {
                    if (/* Ne */ flags) {
label_3292f0:
                        x2 = x4;
                        continue;
                    } else {
                        w2 = *(void*)(x4 + 16);
                        if (w2 <= 8 /* unsigned */) {
                            goto label_3292f0;
                        } else {
                            goto label_329340;
                        }
                        break;
                    }
                    break;
                }
                break;
            } else {
                w6 = *(void*)(x4 + 16);
                if (w6 != 8) {
                    goto label_32932c;
                } else {
                    x6 = *(void*)(x4 + 0x18);
                    if (x3 == x6) {
                        goto label_329344;
                    } else {
                        goto label_32932c;
                    }
                    break;
                }
                break;
            }
            break;
        }
        break;
    }
label_32935c:
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3292e0:
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_329350:
    x4 = xzr;
    goto label_32935c;
label_329344:
    x1 = *(void*)(x4);
    *(void*)(x2) = x1;
    goto label_32935c;
label_329358:
    x4 = xzr;
    goto label_32935c;
}

