// sub_30fe40 at 0x30fe40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30fe40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30fef0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    __asm("lsr x3, x1, #0x3");
    x3 += 7;
    __asm("lsr x3, x3, #0x3");
    stack_20 = x3;
    x0 = x3 + 1;
    x2 += 0xb98;
    x0 = sub_30e2d0(x0, 1);
    x27 = *(void*)(x0);
    x3 = stack_28;
    x4 = 0x40000000;
    if (x3 > x4 /* unsigned */) {
label_30fee4:
        sub_36bea0(0x40000000);
        goto label_30fef0;
    }
    stack_30 = x0;
    x2 = stack_20;
    x3 = -0x5f;
    sub_30ff10(stack_48, x0, x2, w3);
    x2 = stack_20;
    x1 = stack_30;
    w2 = *(void*)(x1 + x2);
    if (w2 != 0xa1) {
        sub_365130("", 0x1b);
        goto label_30fee4;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

