// sub_35b360 at 0x35b360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35b360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35b41c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35b3fc:
    *(void*)(x1 + (x2 << 3)) = x3;
    sub_359270(stack_58);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    x0 += 0x320;
    x1 = 0x80;
    sub_366de0(x0, x1, x1);
    x3 = stack_58;
    x4 = *(void*)(x3);
    if (x4 != 0) {
        x6 = 0x80;
        sub_35b430(x4, xzr, stack_60, xzr, xzr, x0, x6, x6);
        x4 = x3;
    } else {
        x2 = xzr;
        x1 = stack_60;
        x0 = xzr;
        x4 = xzr;
    }
    x0 = sub_357d10(x0, x1, x2, x4);
    if (x0 != 0) {
        x4 = x0 + 0x328;
        x1 &= 1;
        x1 = x4 + (x1 << 4);
        if (x2 >= 2 /* unsigned */) {
            sub_36bea0();
            goto label_35b41c;
        } else {
            goto label_35b3fc;
        }
    }
    sub_359270(stack_58);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

