// sub_33e560 at 0x33e560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33e560()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x2 += 0x604;
    w2 = *(uint64_t*)0x6e6604;
    if (w2 == 0) {
label_33e5a4:
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 += 0xa50;
        x2 = *(uint64_t*)0x6e7a50;
        __asm("lsr x3, x2, #0x20");
        if (w2 < w3) {
            x0 = sub_318ec0(xzr);
            if (((w0 >> 0) & 1) == 0) {
                x0 = xzr;
                x1 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 += 0x5a0;
                sub_30b8d0();
                x0 = sub_345400(xzr);
                if (x0 == 0) {
                    x0 += 0x5a0;
                    sub_30bda0();
                    x0 = xzr;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    w2 = *(uint64_t*)0x6e6604;
                    if (w2 == 0) {
label_33e610:
                        sub_345010();
                        x0 += 0x5a0;
                        sub_30bda0();
                        x0 = xzr;
                        x1 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        stack_28 = x0;
                        x0 += 0x960;
                        x0 = sub_321310(x0, x1);
                        if (((w0 >> 0) & 1) != 0) {
                            x0 += 0x880;
                            x0 = sub_30afd0();
                            if (x0 == 0) {
                                sub_345010(stack_28, stack_20);
                                x0 += 0x5a0;
                                sub_30bda0();
                                x0 += 0x960;
                                sub_3213c0();
                                x0 = xzr;
                                x1 = xzr;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            } else {
                                stack_30 = x0;
                                x0 += 0x5a0;
                                sub_30bda0();
                                x1 = stack_30;
                                x1 = *(void*)(x1 + 16);
                                x0 = stack_28;
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        } else {
                            x0 = stack_28;
                            x1 = stack_20;
                            goto label_33e610;
                        }
                    }
                }
            }
        } else {
            goto label_33e5a4;
        }
    }
}

