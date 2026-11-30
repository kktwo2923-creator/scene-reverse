// sub_356710 at 0x356710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3567ac:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_35673c:
    stack_68 = x2;
    stack_70 = x3;
    sub_358bc0(x0, x1, 2, 1);
    x4 = stack_70;
    __asm("clz x4, x4");
    x5 = 0x40;
    x4 = x5 - x4;
    x5 = *(uint64_t*)0x6bd558;
    x6 = stack_68;
    x5 = x6 - x5;
    __asm("lsr x5, x5, #0xb");
    stack_38[0] = x5; stack_38[1] = x4;
    x4 = 2;
    sub_358eb0(x0, x1, -0x79, sp + 0x38, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x4 = x3 - 1;
    if ((x3 & x4) != 0) {
        sub_365130("", 0x28);
        goto label_3567ac;
    }
    goto label_35673c;
}

