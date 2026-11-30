// sub_313460 at 0x313460, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_313460()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31350c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_3134b4:
    sub_34af40(x0, stack_40, stack_48, stack_50);
    x4 = *(uint64_t*)0x6e70b0;
    if (w4 != 0) {
        sub_3132d0(stack_38, stack_40);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_50 = x3;
    stack_48 = x2;
    sub_304080(x0, x1, 3, 0x32, -1, xzr);
    if (x1 == 12) {
label_3134f8:
        sub_365130("", 0x16);
        goto label_31350c;
    }
    x4 = stack_38;
    if (x0 != x4) {
label_3134e8:
        sub_365130("", 0x30);
        goto label_3134f8;
    }
    if (x1 != 0) {
        goto label_3134e8;
    }
    goto label_3134b4;
}

