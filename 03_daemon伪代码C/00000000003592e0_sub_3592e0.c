// sub_3592e0 at 0x3592e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3592e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3593fc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_359380:
    x1 += 16;
    x0 = x1 + x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x2 = x1 + 7;
    x2 &= -8;
    x3 = 0xfff0;
    if (x2 > x3 /* unsigned */) {
label_3593e8:
        sub_365130("", 0x1c);
        goto label_3593fc;
    }
    x27 = *(void*)(x0);
    x4 = x0 + 8;
    w4 = *(void*)(x4);
    __asm("ubfx x4, x4, #0x0, #0x8");
    if (w4 != 0) {
label_3593d8:
        sub_365130("", 0x27);
        goto label_3593e8;
    }
    x1 = x0 + 16;
    x1 = *(void*)(x1);
    stack_28 = x1;
    if (x1 == 0) {
label_359394:
        stack_20 = xzr;
        x1 = &sub_359410;
        stack_30 = x1;
        x1 = sp + 0x28;
        stack_38[0] = x0; stack_38[1] = x1;
        x0 = sp + 0x20;
        stack_48[0] = x2; stack_48[1] = x0;
        x0 = sp + 0x30;
        sub_3699f0(x0);
        x0 = stack_20;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 += 8;
        w4 = *(uint64_t*)0x6e65b0;
        if (((w4 >> 0) & 1) == 0) {
            while (true) {
                __asm("ldaxr x4, [x1]");
                x4 += x2;
                __asm("stlxr w27, x4, [x1]");
                if (x27 == 0) break;
            }
        } else {
            __asm("ldaddal x2, x4, [x1]");
            x4 += x2;
        }
        if (x4 > x3 /* unsigned */) {
            goto label_359394;
        } else {
            x1 = stack_28;
            x27 = *(void*)(x1);
            x2 = x4 - x2;
            if (x2 >= x3 /* unsigned */) {
                sub_36bea0(0xfff0);
                goto label_3593d8;
            } else {
                goto label_359380;
            }
        }
    }
}

