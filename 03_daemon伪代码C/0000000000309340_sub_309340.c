// sub_309340 at 0x309340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_309340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_309438:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w3 = *(uint64_t*)0x6e65bd;
    if (((w3 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w3 = *(uint64_t*)0x6e65be;
        if (((w3 >> 0) & 1) != 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = 0x6c756e2f7665642f;
            stack_26 = x3;
            x3 = 0x6c;
            stack_2e = w3;
            x0 = xzr;
            while (true) {
                if (x0 >= 3) {
                    goto label_3093f8;
                } else {
                    x0 = sub_364d40(x0, 1, xzr);
                    if (((w0 >> 31) & 1) != 0) {
                        if (w1 != 9) {
                            goto label_309424;
                        } else {
                            x0 = sp + 0x26;
                            x1 = 2;
                            stack_8[0] = x0; stack_8[1] = x1;
                            sub_36c4d0();
                            x0 = stack_18;
                            if (((w0 >> 31) & 1) != 0) {
                                goto label_309414;
                            } else {
                                x3 = stack_30;
                                if (w3 == w0) {
label_3093a0:
                                    x0 = x3 + 1;
                                    continue;
                                } else {
                                    break;
                                }
                            }
                        }
                    } else {
                        x3 = stack_30;
                        goto label_3093a0;
                    }
                }
            }
            sub_365130("", 0x18);
label_309414:
            sub_365130("", 0x18);
label_309424:
            sub_365130("", 0x18);
            goto label_309438;
        }
    }
label_3093f8:
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

