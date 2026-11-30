// sub_335ce0 at 0x335ce0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_335ce0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_3360c0:
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_335d74:
    stack_28 = x6;
    stack_30 = x1;
    stack_20 = w4;
    stack_58 = x3;
    stack_1d = w2;
    x10 += 0x960;
    x27 = *(void*)(x10 + (x9 << 3));
    goto *x27; /* computed jump */
    stack_70 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xb8);
    if (x3 != 0) {
        x3 += 0x90;
        w3 = *(void*)(x3);
        if (w3 == 2) {
label_3360ac:
            sub_365130("", 0x27);
            goto label_3360c0;
        }
    }
    stack_78 = x0;
    x1 = xzr;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x5 = xzr;
    x6 = xzr;
    while (true) {
        stack_38 = x5;
        x27 = *(void*)(x0);
        x7 = x0 + 0x90;
        w8 = *(void*)(x7);
        w9 = w8;
        x9 -= 1;
        if (x9 > 10 /* unsigned */) {
            if (((w8 >> 12) & 1) == 0) {
                goto label_33607c;
            } else {
                stack_48 = x1;
                stack_24 = w4;
                stack_60 = x3;
                stack_1f = w2;
                if (x5 == 0) {
                    sub_36c7b0();
                    x0 = stack_8;
                    x1 = 0x2710;
                    x6 = x1 + x0;
                }
                sub_36c7b0(x0, x1, x2, x3, x4, x5, x6);
                x0 = stack_8;
                x1 = stack_40;
                if (x1 <= x0) {
                    sub_36ccf0();
                    sub_36c7b0();
                    x0 = stack_8;
                    x1 = 0x1388;
                    x6 = x0 + x1;
                } else {
                    x0 = 10;
                    sub_36b8d0(w0);
                    x6 = stack_40;
                }
                x7 = stack_38;
                x5 = x7 + 1;
                x0 = stack_78;
                x1 = stack_48;
                w2 = stack_1f;
                x3 = stack_60;
                w4 = stack_24;
                continue;
            }
        } else {
            break;
        }
        break;
    }
    goto label_335d74;
label_33607c:
    w2 = *(void*)(x7);
    x27 = *(void*)(x28);
    x2 = x28 + 0x90;
    sub_365130("", 16, *(void*)(x2));
    goto label_3360ac;
}

