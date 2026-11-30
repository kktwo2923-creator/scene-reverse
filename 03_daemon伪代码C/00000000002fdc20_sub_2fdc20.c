// sub_2fdc20 at 0x2fdc20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fdc20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fdccc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        }
    }
label_2fdc7c:
    x3 = x1 - 1;
    __asm("clz x3, x3");
    x4 = 0x40;
    x3 = x4 - x3;
    x4 = 1;
    __asm("lsl x2, x4, x3");
    sub_2fdcf0(x0, stack_38);
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x0 += 0x9a0;
    x0 = sub_30e0a0(x0, x1, x2, w3);
    x1 = stack_48;
    *(void*)(x0 + 8) = x1;
    w1 = stack_50;
    *(void*)(x0 + 6) = w1;
    x1 = stack_40;
    x2 = 8;
    __asm("csel x1, x2, x1, lo");
    if (x1 > 0x400 /* unsigned */) {
        x0 += 0x60;
        x1 += 0xe70;
        sub_364d90();
        goto label_2fdccc;
    }
    goto label_2fdc7c;
}

