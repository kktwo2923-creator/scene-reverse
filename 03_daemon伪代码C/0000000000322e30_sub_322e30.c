// sub_322e30 at 0x322e30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322e30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322ed4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_322e94:
    x0 += (x1 << 3);
    w1 = stack_c;
    __asm("ubfx x2, x2, #0x10, #0xa");
    x1 |= (x2 << 16);
    x2 = x5 & 0xfe;
    x1 |= (x2 << 26);
    x1 |= (x4 << 32);
    *(void*)(x0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    if (x1 >= x3 /* unsigned */) {
label_322ecc:
        sub_36bea0();
        goto label_322ed4;
    }
    x2 += (x1 << 3);
    x2 = *(void*)(x2);
    __asm("ubfx x3, x2, #0x10, #0xa");
    __asm("lsr x4, x2, #0x20");
    __asm("ubfx x5, x2, #0x1a, #0x6");
    x6 = x5 & -2;
    stack_c = w2;
    stack_e = w3;
    stack_10 = w4;
    stack_14 = w6;
    x0 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    if (x1 >= x3 /* unsigned */) {
        sub_36bea0();
        goto label_322ecc;
    }
    goto label_322e94;
}

