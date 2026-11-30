// sub_322cb0 at 0x322cb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322cb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322dc0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_322d34:
    x0 = x4 + (x6 << 3);
    w1 = stack_2c[0]; w2 = stack_2c[1];
    w4 = stack_34;
    x5 = stack_60;
    x7 = stack_58;
    x5 += x7;
    x5 -= 1;
    __asm("lsl x6, x6, #0x16");
    x5 = x6 + (x5 << 13);
    x1 |= (x4 << 26);
    x1 |= (x2 << 32);
    *(void*)(x0) = x1;
    x0 = *(void*)(x3 + 0x40);
    if (x0 < x5 /* unsigned */) {
        *(void*)(x3 + 0x40) = x5;
    }
    x0 = x3 + 0x38;
    x1 = *(void*)(x0);
    __asm("cneg x1, x1, lt");
    if (x1 < x5 /* unsigned */) {
        x1 = xzr - x5;
        *(void*)(x0) = x1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x4 = *(void*)(x0)[0]; x5 = *(void*)(x0)[1];
    if (x1 >= x5 /* unsigned */) {
label_322db8:
        sub_36bea0();
        goto label_322dc0;
    }
    stack_48 = x0;
    stack_50 = x1;
    stack_58 = x2;
    stack_60 = x3;
    x4 += (x1 << 3);
    x4 = *(void*)(x4);
    __asm("ubfx x5, x4, #0x10, #0xa");
    __asm("lsr x6, x4, #0x20");
    __asm("ubfx x7, x4, #0x1a, #0x6");
    sub_322fa0(sp + 0x2c, x3, *(void*)(x0 + 0x48), x3, w4, w5, w6, w7);
    x3 = stack_48;
    x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
    x6 = stack_50;
    if (x6 >= x5 /* unsigned */) {
        sub_36bea0();
        goto label_322db8;
    }
    goto label_322d34;
}

