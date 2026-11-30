// sub_345b60 at 0x345b60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345b60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_345c30:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_345be4:
    x1 = x5 + 0x194;
    *(void*)(x1) = w3;
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    w4 = *(void*)(x0 + 0x194);
    stack_2c = w4;
    x5 = x0 + 0x198;
    stack_30 = x5;
    x0 = sub_345980(x1, x5, x4, x2);
    if (w0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = stack_2c;
        x3 = x0 + x2;
        x3 -= 1;
        x4 = x3 & 0xff;
        x5 = stack_30;
        x4 = *(void*)(x5 + (x4 << 3));
        if (w0 == 1) {
            x0 = x4;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x5 = stack_48;
            x6 = x5 + 0x190;
            w6 = *(void*)(x6);
            x2 -= x6;
            x2 += x0;
            x2 -= 1;
            if (w2 >= 0x100 /* unsigned */) {
                sub_365130("", 0x18);
                goto label_345c30;
            } else {
                goto label_345be4;
            }
        }
    }
}

