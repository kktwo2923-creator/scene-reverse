// sub_3509e0 at 0x3509e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3509e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_350a84:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_350a0c:
    x2 = 0x20;
label_350a4c:
    x3 = x1;
    x4 = x2;
    x2 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    if (x0 == 0) {
label_350a14:
        stack_40 = x1;
        sub_362fc0(x1, xzr, xzr);
        x1 = stack_40;
        if (((x1 >> 63) & 1) != 0) {
label_350a70:
            sub_35e910();
label_350a74:
            sub_36bea0();
label_350a78:
            sub_36bea0(0x20);
            goto label_350a84;
        } else {
            x5 = x0;
            x6 = xzr - x0;
            if (x1 > x6 /* unsigned */) {
                if (x5 != 0) {
                    sub_35e910();
                }
                sub_35e950();
                goto label_350a70;
            } else {
                x0 = x5;
                x2 = x1;
            }
        }
    } else {
        if (x1 > 0x20) {
            goto label_350a14;
        } else {
            if (/* Above */ flags) {
                goto label_350a78;
            } else {
                if (x1 == 0) {
                    goto label_350a74;
                } else {
                    goto label_350a0c;
                }
            }
        }
    }
    goto label_350a4c;
}

