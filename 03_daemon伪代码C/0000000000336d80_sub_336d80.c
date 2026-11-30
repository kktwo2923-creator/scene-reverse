// sub_336d80 at 0x336d80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336d80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_336e2c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_336df8:
    x4 = 0x14;
    x2 = x4 - x3;
    x4 = x3 - 0x14;
    x3 &= ((int64_t)x4 >> 63);
    sub_336b10(x5 + x3, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x4 = sp + 0x34;
    *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
    *(void*)(x4 + 12) = xzr;
    __asm("cneg x3, x0, lt");
    x1 = 0x14;
    sub_2f9860(x4, x1, x1);
    x1 = stack_58;
    if (((x1 >> 63) & 1) == 0) {
        x5 = sp + 0x34;
        x3 = x0;
    } else {
        x3 = x0 - 1;
        if (x3 >= 0x14 /* unsigned */) {
label_336e24:
            sub_36bea0();
            goto label_336e2c;
        } else {
            x4 = 0x2d;
            x5 = sp + 0x34;
            *(void*)(x5 + x3) = w4;
        }
    }
    if (x3 > 0x14 /* unsigned */) {
        sub_36bea0();
        goto label_336e24;
    }
    goto label_336df8;
}

