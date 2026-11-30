// sub_31b400 at 0x31b400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31b400()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31b488:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_31b424:
    x6 = *(void*)(x0 + 8);
    __asm("udiv x6, x6, x5");
    x7 = *(void*)(x1 + 0x18);
    x5 *= x6;
    w6 = *(void*)(x1 + 0x62);
    if (((w6 >> 0) & 1) == 0) {
        stack_48 = x0;
        stack_58 = x2;
        sub_31f930(x5, x2);
        x0 = stack_48;
        x2 = stack_58;
    }
    x0 += 0x18;
    x2 += 0x342;
    sub_31d1f0(x0, 8, x2, x2, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x5 = *(void*)(x1 + 0x68);
    if (x5 == 0) {
        sub_333200();
        goto label_31b488;
    }
    goto label_31b424;
}

