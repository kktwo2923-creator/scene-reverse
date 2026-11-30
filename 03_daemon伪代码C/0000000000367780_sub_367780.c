// sub_367780 at 0x367780, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_367780()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_367a28:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0);
    w3 = *(void*)(x2);
    x4 = 0x645dff6b;
    wzr = w3 + w4;
    if (wzr != 0) {
label_367a14:
        sub_365130("", 0x1d);
        goto label_367a28;
    }
    w3 = *(void*)(x2 + 4);
    if (w3 != 0) {
        goto label_367a14;
    }
    w3 = *(void*)(x2 + 5);
    if (w3 != 0) {
        goto label_367a14;
    }
    w3 = *(void*)(x2 + 6);
    if (w3 != 4) {
        goto label_367a14;
    }
    w2 = *(void*)(x2 + 7);
    if (w2 != 8) {
        goto label_367a14;
    }
    stack_98 = x0;
    x2 = *(void*)(x0 + 0x80)[0]; x3 = *(void*)(x0 + 0x80)[1];
    x4 = x3 - 1;
    x1 = xzr;
    while (true) {
        if (x1 >= x4) {
            break;
        } else {
            x5 = x2 + (x1 << 3);
            w6 = *(void*)(x5);
            x7 = x1 + 1;
            x8 = x2 + (x7 << 3);
            w9 = *(void*)(x8);
            if (w9 >= w6 /* unsigned */) {
                x1 = x7;
                continue;
            } else {
                goto label_367818;
            }
        }
        break;
    }
    if (x3 == 0) {
label_367990:
        sub_36bea0();
label_367994:
        x1 = x2 + 1;
        x2 = stack_38;
label_36799c:
        if (x1 <= x2) {
            x3 = *(void*)(x0 + 0x68)[0]; x4 = *(void*)(x0 + 0x68)[1];
            x5 = *(void*)(x0 + 0x80)[0]; x6 = *(void*)(x0 + 0x80)[1];
            if (x1 >= x6 /* unsigned */) {
label_3679f0:
                sub_36bea0();
            } else {
                x5 += (x1 << 3);
                w5 = *(void*)(x5 + 4);
                if (x5 >= x4 /* unsigned */) {
label_3679ec:
                    sub_36bea0();
                    goto label_3679f0;
                } else {
                    stack_30 = x1;
                    x2 = x5 + x3;
                    sub_352000(x0, *(void*)(x2 + 4));
                    x0 = stack_98;
                    x2 = *(void*)(x0 + 0x80)[0]; x3 = *(void*)(x0 + 0x80)[1];
                    x2 = stack_30;
                    if (x2 < x3 /* unsigned */) {
                        goto label_367994;
                    } else {
                        sub_36bea0();
                        goto label_3679ec;
                    }
                }
            }
        }
        sub_365130("", 0x1c);
label_367a04:
        sub_36bea0();
label_367a08:
        sub_36bea0();
label_367a0c:
        sub_36bea0();
label_367a10:
        sub_36bea0();
        goto label_367a14;
    }
    sub_351f50(x0, *(void*)(x2), x2, x3, x4);
    x2 = stack_98;
    x3 = *(void*)(x2 + 0x80)[0]; x4 = *(void*)(x2 + 0x80)[1];
    x5 = stack_20;
    if (x4 <= x5 /* unsigned */) {
label_36798c:
        sub_36bea0();
        goto label_367990;
    }
    stack_28 = x0;
    x3 += (x5 << 3);
    sub_351f50(x2, *(void*)(x3));
    x2 = stack_98;
    x3 = *(void*)(x2 + 0xa0)[0]; x4 = *(void*)(x2 + 0xa0)[1];
    x5 = stack_28;
    if (x5 != x3) {
label_36797c:
        sub_365130("ress changedprotocol not availableprotocol not supportedaddress already in usenetwork is unreachableunexpected method st...", 0x16);
        goto label_36798c;
    }
    if (x0 != x4) {
        goto label_36797c;
    }
    x27 = x2 + 0x200;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    stack_48 = x4;
    x0 = xzr;
    while (true) {
        if (x0 >= x4) {
            break;
        } else {
            x5 = *(void*)(x3)[0]; x6 = *(void*)(x3)[1];
            x7 = *(void*)(x3 + 16)[0]; x8 = *(void*)(x3 + 16)[1];
            x9 = *(void*)(x3 + 0x20);
            stack_50[0] = x5; stack_50[1] = x6;
            stack_60[0] = x7; stack_60[1] = x8;
            stack_70 = x9;
            x5 = stack_60[0]; x2 = stack_60[1];
            x6 = stack_70;
            x1 = *(void*)(x6)[0]; x6 = *(void*)(x6)[1];
            if (x2 != x6) {
                goto label_36796c;
            } else {
                stack_40 = x0;
                x0 = sub_2f3790(x5, x1, x2, x3);
                if (((w0 >> 0) & 1) != 0) {
                    x5 = stack_78;
                    x3 = x5 + 0x28;
                    x5 = stack_40;
                    x0 = x5 + 1;
                    x4 = stack_48;
                    continue;
                } else {
                    goto label_36795c;
                }
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_367818:
    x2 = *(void*)(x0 + 0x68)[0]; x3 = *(void*)(x0 + 0x68)[1];
    w5 = *(void*)(x5 + 4);
    if (x5 < x3 /* unsigned */) {
        w6 = *(void*)(x8 + 4);
        x5 = x2 + x5;
        if (x6 < x3 /* unsigned */) {
            stack_38 = x1;
            stack_48 = x7;
            x2 += x6;
            if (x4 > x7) {
                sub_352000(x0, *(void*)(x2 + 4), x2, x3, x4, x5);
                x0 = stack_98;
                x5 = stack_80;
            }
            sub_352000(x0, *(void*)(x5 + 4));
            x0 = stack_98;
            x2 = *(void*)(x0 + 0x80)[0]; x3 = *(void*)(x0 + 0x80)[1];
            x2 = stack_38;
            if (x2 < x3 /* unsigned */) {
                x3 = *(void*)(x0 + 0x80)[0]; x4 = *(void*)(x0 + 0x80)[1];
                x3 = stack_48;
                if (x4 > x3 /* unsigned */) {
                    x1 = xzr;
                    goto label_36799c;
                }
                goto label_367a04;
            }
            goto label_367a08;
        }
        goto label_367a0c;
    }
    goto label_367a10;
label_36796c:
    sub_365130("", 12);
    goto label_36797c;
}

