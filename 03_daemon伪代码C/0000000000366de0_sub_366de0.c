// sub_366de0 at 0x366de0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_366de0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_366e8c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    sub_362fc0(x4, x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0);
    x4 = x3 * x2;
    __asm("umulh x5, x3, x2");
    if (x5 != 0) {
label_366e3c:
        x2 = x3 * x1;
        __asm("umulh x3, x3, x1");
        if (x3 != 0) {
label_366e48:
            x0 += 0xec0;
            x1 += 0x500;
            sub_364d90();
        }
        x3 = 0x1000000000000;
        if (x2 > x3 /* unsigned */) {
            goto label_366e48;
        }
        if (((x1 >> 63) & 1) != 0) {
            goto label_366e48;
        }
        x0 += 0xec0;
        x1 += 0x510;
        sub_364d90();
        goto label_366e8c;
    }
    x5 = 0x1000000000000;
    if (x4 > x5 /* unsigned */) {
        goto label_366e3c;
    }
    if (((x1 >> 63) & 1) != 0) {
        goto label_366e3c;
    }
    if (x2 < x1) {
        goto label_366e3c;
    }
    sub_362fc0(x4, x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

