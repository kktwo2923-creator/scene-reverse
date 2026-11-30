// sub_322bd0 at 0x322bd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322bd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322c88:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_322c50:
    x0 = x3 + (x5 << 3);
    w1 = stack_2c[0]; w2 = stack_2c[1];
    w3 = stack_34;
    x1 |= (x3 << 26);
    x1 |= (x2 << 32);
    *(void*)(x0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
    if (x1 >= x4 /* unsigned */) {
label_322c80:
        sub_36bea0();
        goto label_322c88;
    }
    stack_48 = x0;
    stack_50 = x1;
    x3 += (x1 << 3);
    x3 = *(void*)(x3);
    __asm("ubfx x4, x3, #0x10, #0xa");
    __asm("lsr x5, x3, #0x20");
    __asm("ubfx x6, x3, #0x1a, #0x6");
    stack_2c = w3;
    w3 = *(void*)(x0 + 0x48);
    sub_322ef0(sp + 0x2c, x2, x3, x3, w4, w5, w6);
    x3 = stack_48;
    x3 = *(void*)(x3)[0]; x4 = *(void*)(x3)[1];
    x5 = stack_50;
    if (x5 >= x4 /* unsigned */) {
        sub_36bea0();
        goto label_322c80;
    }
    goto label_322c50;
}

