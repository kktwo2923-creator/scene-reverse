// sub_3178a0 at 0x3178a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3178a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_317a58:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_317a0c:
    w3 = *(uint64_t*)0x6bbafc;
    x3 += x4;
    if (w2 < w3 /* unsigned */) {
        *(uint64_t*)0x6bbad8 = x4;
        *(void*)(x1) = w3;
    }
    __asm("cset x0, lo");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x1 += 0xa9c;
    w2 = *(uint64_t*)0x6bba9c;
    stack_14 = w2;
    x27 += 0xad0;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    while (true) {
label_3178ec:
        if (x3 <= x4) {
            break;
        } else {
            x27 += 0xb08;
            x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
            if (x4 >= x6 /* unsigned */) {
                goto label_317a50;
            } else {
                stack_18 = x4;
                x0 = sub_317790(*(void*)(x5 + (x4 << 3)), x1, x2, x3);
                if (((w0 >> 0) & 1) == 0) {
                    x1 = stack_20;
                    x1 -= 1;
                    while (true) {
                        x2 = stack_18;
                        if (x1 == x2) {
                            goto label_317a00;
                        } else {
                            x27 += 0xb08;
                            x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
                            if (x1 >= x4 /* unsigned */) {
                                goto label_317a4c;
                            } else {
                                stack_28 = x1;
                                x0 = *(void*)(x3 + (x1 << 3));
                                x0 = sub_317790(x0);
                                if (((w0 >> 0) & 1) == 0) {
                                    x2 = stack_28;
                                    x1 = x2 - 1;
                                    continue;
                                } else {
                                    goto label_317978;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    }
                } else {
                    x1 = stack_18;
                    x1 += 1;
                    x5 = stack_20;
                    x4 = x1;
label_3178dc:
                    x1 += 0xa9c;
                    w2 = stack_14;
                    x3 = x5;
                    continue;
                }
            }
        }
        break;
    }
    goto label_317a0c;
label_317978:
    x27 += 0xb08;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x3 = stack_18;
    if (x3 >= x2 /* unsigned */) {
label_317a48:
        sub_36bea0();
label_317a4c:
        sub_36bea0();
label_317a50:
        sub_36bea0();
        goto label_317a58;
    } else {
        x4 = *(void*)(x1 + (x3 << 3));
        x5 = stack_28;
        if (x5 >= x2 /* unsigned */) {
label_317a44:
            sub_36bea0();
            goto label_317a48;
        } else {
            w2 = *(uint64_t*)0x6e5aa0;
            if (w2 != 0) {
                sub_36bbd0(x0, x1, *(void*)(x1 + (x5 << 3)));
                *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x2;
            }
            *(void*)(x1 + (x5 << 3)) = x4;
            x27 += 0xb08;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            if (x3 >= x2 /* unsigned */) {
                sub_36bea0();
                goto label_317a44;
            } else {
                w2 = *(uint64_t*)0x6e5aa0;
                if (w2 != 0) {
                    sub_36bbd0(x0, x1, *(void*)(x1 + (x3 << 3)));
                    x4 = stack_30;
                    *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x2;
                } else {
                    x4 = stack_30;
                }
                *(void*)(x1 + (x3 << 3)) = x4;
                x4 = x3 + 1;
                goto label_3178dc;
            }
        }
    }
    goto label_3178ec;
label_317a00:
    x5 = x1;
    x4 = x2;
    goto label_3178dc;
}

