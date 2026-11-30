// sub_3508e0 at 0x3508e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3508e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3509c0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    if (x2 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x2 != 1) {
            stack_40 = x1;
            stack_48 = x2;
            if (x0 == 0) {
label_350944:
                sub_362fc0(x2, xzr, xzr);
                x1 = stack_40;
                x2 = stack_48;
            } else {
                if (x2 > 0x20) {
                    goto label_350944;
                }
            }
            sub_36c0b0(x0);
            x0 = stack_48;
            if (((x0 >> 63) & 1) != 0) {
label_3509b4:
                sub_35e910();
label_3509b8:
                sub_35e910();
                goto label_3509c0;
            } else {
                x2 = stack_20;
                x3 = x2;
                x2 = xzr - x2;
                if (x0 > x2 /* unsigned */) {
                    if (x3 != 0) {
                        sub_35e910();
                    }
                    sub_35e950();
                    goto label_3509b4;
                } else {
                    x1 = x0;
                    x0 = x3;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        } else {
            w2 = *(void*)(x1);
            x3 += 0xe60;
            x0 = x3 + (x2 << 3);
            x2 = x0;
            x2 = xzr - x2;
            if (x2 == 0) {
                goto label_3509b8;
            } else {
                x1 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

