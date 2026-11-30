// sub_331b00 at 0x331b00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_331b00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_331c1c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_331bd0:
    x0 = stack_68;
    *(uint64_t*)0x6e57f0 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x0 = 0x14;
    stack_8 = x0;
    x0 = 0x80000;
    stack_10[0] = x0; stack_10[1] = xzr;
    stack_20[0] = xzr; stack_20[1] = xzr;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40();
    x0 = stack_40;
    x1 = stack_50;
    *(uint64_t*)0x697378 = w0;
    if (x1 != 0) {
label_331c08:
        sub_365130("", 0x1b);
        goto label_331c1c;
    }
    x0 = 0x13;
    stack_8 = x0;
    x0 = 0x80800;
    stack_10[0] = xzr; stack_10[1] = x0;
    stack_20[0] = xzr; stack_20[1] = xzr;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40();
    x0 = stack_50;
    if (x0 != 0) {
label_331bf8:
        sub_365130("", 0x17);
        goto label_331c08;
    }
    x27 += 0x690;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x2 = stack_40;
    stack_58[0] = x0; stack_58[1] = x1;
    x0 += 0x7f0;
    stack_60 = x0;
    x0 = *(uint64_t*)0x697378;
    __asm("sxtw x1, w2");
    stack_68 = x1;
    x2 = sp + 0x58;
    stack_70 = x2;
    x3 = 0x15;
    stack_8 = x3;
    x3 = 1;
    stack_10[0] = x0; stack_10[1] = x3;
    stack_20[0] = x1; stack_20[1] = x2;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40();
    x0 = stack_50;
    if (x0 != 0) {
        sub_365130("", 0x18);
        goto label_331bf8;
    }
    goto label_331bd0;
}

