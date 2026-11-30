// sub_3329c0 at 0x3329c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3329c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_332a50:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_332a04:
    x1 = stack_18;
    stack_34 = w1;
    stack_8 = w1;
    x1 = stack_48;
    sub_36c540(w0, x1);
    x0 = stack_20;
    stack_30 = w0;
    x0 = stack_34;
    sub_36c500(w0);
    x0 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x27 += 0x960;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    if (x3 == 0) {
label_332a48:
        sub_36bea0();
        goto label_332a50;
    }
    stack_8[0] = x2; stack_8[1] = xzr;
    sub_36c4d0(x0, x1);
    x0 = stack_50;
    if (x0 == 0) {
        sub_36bea0();
        goto label_332a48;
    }
    goto label_332a04;
}

