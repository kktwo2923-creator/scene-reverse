// sub_327130 at 0x327130, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327130()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
label_327178:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
    sub_327490(x0, x1, x2, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    __asm("ubfx x4, x2, #0x0, #0x8");
    if (w4 == 0) {
        sub_365130("", 0x3c);
        goto label_327178;
    }
    sub_327490(x0, x1, x2, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

