// sub_367680 at 0x367680, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_367680()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_36771c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3676a4:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x0 = sub_3513d0(x0);
    if (x0 != 0) {
        sub_362fc0(x0, xzr, xzr);
        x1 = stack_28;
        if (((x1 >> 63) & 1) != 0) {
label_367714:
            sub_35e910();
            goto label_36771c;
        } else {
            x3 = x0;
            x3 = xzr - x3;
            if (x1 > x3 /* unsigned */) {
                if (x0 != 0) {
                    sub_35e910();
                }
                sub_35e950();
                goto label_367714;
            } else {
                sub_36c0b0(x0, stack_48, x1);
                x0 = stack_30;
                x1 = stack_28;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    } else {
        goto label_3676a4;
    }
}

