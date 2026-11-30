// sub_339430 at 0x339430, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_339430()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33949c:
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_14;
            continue;
        }
    }
label_339464:
    *(void*)(x0 + 0xb0) = w2;
    sub_339050(x0, x1, 4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    __asm("ubfx x3, x2, #0x0, #0x8");
    if (x3 >= 0x2f /* unsigned */) {
label_339490:
        sub_36bea0(0x2f);
        goto label_33949c;
    }
    x4 += 0xec0;
    w3 = *(void*)(x4 + x3);
    if (((w3 >> 0) & 1) == 0) {
        sub_365130("", 0x42);
        goto label_339490;
    }
    goto label_339464;
}

