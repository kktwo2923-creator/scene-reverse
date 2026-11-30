// sub_32f930 at 0x32f930, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f930()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32f9dc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_32f960:
    x0 = xzr;
    x1 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x0 < x2 /* unsigned */) {
label_32f974:
        if (/* AboveEq */ flags) {
label_32f980:
            if (x1 <= x3 /* unsigned */) {
label_32f9a8:
                if (/* AboveEq */ flags) {
label_32f9b4:
                    x2 = x1;
                } else {
                    if (x1 <= x2 /* unsigned */) {
                        goto label_32f9b4;
                    }
                }
            } else {
                if (x0 >= x3 /* unsigned */) {
                    goto label_32f9a8;
                } else {
                    x2 = x1;
                    x0 = x3;
                }
            }
            x1 = x2;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x1 > x3 /* unsigned */) {
                sub_365130("", 9);
                goto label_32f9dc;
            } else {
                goto label_32f980;
            }
        }
    } else {
        if (x1 <= x3 /* unsigned */) {
            goto label_32f960;
        } else {
            goto label_32f974;
        }
    }
}

