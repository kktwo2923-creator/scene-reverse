// sub_359e50 at 0x359e50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359e50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_359efc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_359e80:
    x27 = x4 + 0x1000;
    w5 = *(void*)(x27 + 0x201);
    if (((w5 >> 0) & 1) != 0) {
        sub_358bc0(x0, x1, 2, 1, x4);
        stack_40[0] = xzr; stack_40[1] = xzr;
        x4 = stack_50;
        x5 = *(void*)(x4 + 0x1208);
        stack_40 = x5;
        x4 = *(void*)(x4 + 0x1210);
        stack_48 = x4;
        x4 = 2;
        sub_358eb0(x0, x1, 0x21, sp + 0x40, x4, x4);
        x4 = stack_50;
        x27 = x4 + 0x1000;
        *(void*)(x27 + 0x201) = wzr;
    }
    x27 = x4 + 0x1000;
    *(void*)(x27 + 0x200) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x4 = *(void*)(x0 + 0xd0);
    x27 = *(void*)(x4);
    x27 = x4 + 0x1000;
    w5 = *(void*)(x27 + 0x200);
    if (((w5 >> 0) & 1) == 0) {
        sub_365130("", 0x19);
        goto label_359efc;
    }
    goto label_359e80;
}

