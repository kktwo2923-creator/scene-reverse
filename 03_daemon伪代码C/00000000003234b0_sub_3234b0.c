// sub_3234b0 at 0x3234b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3234b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32356c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_3234ec:
    stack_20 = x0;
    x3 = x1 + 0x20;
    x3 += (x2 << 5);
    stack_28 = x3;
    x4 = x2 + 1;
    if (x2 == 0x3e) {
        x1 = *(void*)(x1 + 0x18);
        x4 = xzr;
    }
    x3 = stack_58;
    x5 = stack_30;
    x3 -= ((int64_t)x5 >> 1);
    x0 = sub_3234b0(x1, x4, x3 - 1);
    x3 = stack_20;
    x4 = stack_28;
    *(void*)(x4 + 16)[0] = x3; *(void*)(x4 + 16)[1] = x0;
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    if (x2 == 0) {
        x2 = x1;
        x1 = x0;
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_58 = x2;
        x3 = x2 + ((uint64_t)x2 >> 63);
        stack_30 = x3;
        __asm("asr x2, x3, #0x1");
        sub_3234b0();
        x27 = *(void*)(x1);
        if (x2 >= 0x3f /* unsigned */) {
            sub_36bea0(0x3f);
            goto label_32356c;
        } else {
            goto label_3234ec;
        }
    }
}

