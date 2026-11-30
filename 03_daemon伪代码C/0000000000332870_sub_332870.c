// sub_332870 at 0x332870, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332870()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33295c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3328a4:
    stack_8[0] = x0; stack_8[1] = xzr;
    sub_36c4d0();
    x0 = stack_18;
    if (((w0 >> 31) & 1) != 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_44 = w0;
        stack_8 = w0;
        x0 = sp + 0x2c;
        stack_10 = x0;
        x0 = 0x14;
        sub_36c540(w0);
        x0 = stack_20;
        stack_40 = w0;
        x0 = stack_44;
        sub_36c500(w0);
        x0 = stack_40;
        if (w0 <= 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = x0 - 1;
            __asm("sxtw x1, w2");
            sub_2f5a70(sp + 0x2c);
            if (x1 != 0) {
label_332908:
                x0 = xzr;
            } else {
                if (((x0 >> 63) & 1) != 0) {
                    goto label_332908;
                }
            }
            x1 = x0 - 1;
            if ((x0 & x1) == 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
    stack_50 = x30;
    stack_8 = x29;
    x0 = sp + 0x2c;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 12) = xzr;
    x27 += 0x940;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    if (x1 == 0) {
        sub_36bea0();
        goto label_33295c;
    }
    goto label_3328a4;
}

