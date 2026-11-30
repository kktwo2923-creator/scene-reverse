// sub_357770 at 0x357770, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357770()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    x3 = *(void*)(x26 + 0x18);
    x4 = *(void*)(x26 + 0x20);
    if (x0 == x1) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x0 != x2) {
            x27 = *(void*)(x0);
            x1 = x0 + 0x90;
            w2 = *(void*)(x1);
            if (w2 == 6) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                if (w2 != 11) {
                    stack_20 = x1;
                    x26 = x3;
                    x0 = (*x1)(x0, *(void*)(x3), x2, x3, w4);
                    if (((w0 >> 0) & 1) == 0) {
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x0 = sub_357870(stack_38, xzr);
                        if (((w0 >> 0) & 1) == 0) {
label_35781c:
                            x0 = stack_38;
                            x0 = *(void*)(x0 + 0x30);
                            x1 = *(void*)(x28 + 0x30);
                            if (x1 != x0) {
                                x0 = stack_20;
                                w0 = *(void*)(x0);
                            }
                            x29 = stack_8;
                            x30 = stack_0;
                            return x0;
                        } else {
                            x0 = stack_1c;
                            if (w0 >= 2) {
                                goto label_35781c;
                            } else {
                                x29 = stack_8;
                                x30 = stack_0;
                                return x0;
                            }
                        }
                    }
                } else {
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

