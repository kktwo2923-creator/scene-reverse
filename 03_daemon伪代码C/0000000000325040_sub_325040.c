// sub_325040 at 0x325040, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325040()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325188:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            stack_50 = x30;
            stack_8 = x29;
            sub_336a30(x0);
            x0 = stack_58;
            x1 = *(void*)(x0 + 0x68);
            x1 -= 16;
            if (x1 > 0x1f0 /* unsigned */) {
                x2 = *(void*)(x0 + 0x48);
                x27 = *(void*)(x2);
label_32509c:
                stack_18 = x2;
                x2 = 1;
                stack_20 = w2;
                stack_28 = xzr;
                x3 = *(void*)(x0 + 0x40);
                x27 = *(void*)(x3);
                stack_30 = x3;
                stack_38 = w2;
                stack_40 = xzr;
                x1 = xzr;
                while (true) {
                    w3 = *(void*)(x0 + 0x32);
                    if (x1 >= x3 /* unsigned */) {
                        break;
                    } else {
                        w3 = *(void*)(x0 + 0x30);
                        if (x1 < x3 /* unsigned */) {
label_3250fc:
                            x3 = stack_18;
                            x27 = *(void*)(x3);
                            w4 = stack_20;
                            x5 = x4;
                            if (w5 != 0x80) {
                                x3 = x4 + x4;
                                stack_20 = w3;
label_325134:
                                x3 = stack_28;
                                x3 += 1;
                                stack_28 = x3;
                                w3 = stack_38;
                                x4 = x3;
                                if (w4 != 0x80) {
                                    x3 += x3;
                                    stack_38 = w3;
label_3250cc:
                                    x3 = stack_40;
                                    x3 += 1;
                                    stack_40 = x3;
                                    x1 += 1;
                                    continue;
                                } else {
                                    x3 = stack_30;
                                    x3 += 1;
                                    stack_30 = x3;
                                    stack_38 = w2;
                                    goto label_3250cc;
                                }
                            } else {
                                x3 += 1;
                                stack_18 = x3;
                                stack_20 = w2;
                                goto label_325134;
                            }
                        } else {
                            x3 = stack_30;
                            x27 = *(void*)(x3);
                            goto label_3250fc;
                        }
                    }
                }
                sub_365130("", 0x1c);
                goto label_325188;
            } else {
                x2 = *(void*)(x0 + 0x18);
                x3 = 0x1f80;
                x2 += x3;
                x27 = *(void*)(x2);
                x2 += 0x40;
                goto label_32509c;
            }
        }
    }
}

