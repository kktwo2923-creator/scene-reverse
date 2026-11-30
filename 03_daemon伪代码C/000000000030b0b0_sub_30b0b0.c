// sub_30b0b0 at 0x30b0b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b0b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b114:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    sub_3534d0(stack_38, 0xffffff);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x3 = x0;
    x0 = sub_363970(x3, xzr, xzr);
    if (x0 != 0) {
        sub_365130("", 0x24);
        goto label_30b114;
    }
    sub_3534d0(stack_38, 0xffffff);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

