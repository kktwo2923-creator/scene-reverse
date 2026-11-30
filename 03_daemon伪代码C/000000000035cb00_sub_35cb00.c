// sub_35cb00 at 0x35cb00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35cb00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35cb98:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35cb78:
    *(void*)(x1 + (x2 << 3)) = x3;
    sub_359270(stack_48);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x5 = *(void*)(x0);
    if (x5 != 0) {
        x0 = sub_35cbb0(x5, xzr, x1, 1, xzr);
        x4 = x3;
        x3 = x0;
    } else {
        x2 = 1;
        x3 = xzr;
        x4 = xzr;
    }
    x0 = sub_357d10(x3, x1, x2, x4);
    if (x0 != 0) {
        x4 = x0 + 0x328;
        x1 &= 1;
        x1 = x4 + (x1 << 4);
        if (x2 >= 2 /* unsigned */) {
            sub_36bea0();
            goto label_35cb98;
        } else {
            goto label_35cb78;
        }
    }
    sub_359270(stack_48);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

