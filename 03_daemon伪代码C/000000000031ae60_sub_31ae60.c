// sub_31ae60 at 0x31ae60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ae60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31af80:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_31aeec:
    stack_1e = w1;
    stack_38 = x0;
    x0 = sub_31c160(x3, stack_30, w2);
    x2 = stack_40;
    x3 = *(void*)(x2);
    x3 += x0;
    *(void*)(x2) = x3;
    x2 = 1;
    x3 = stack_28;
    *(void*)(x3 + 0xb6) = w2;
    sub_3360e0(stack_38, stack_1e, stack_1f);
    w0 = stack_1d;
    if (((w0 >> 0) & 1) != 0) {
        sub_339050(stack_20, 4, 2);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x3 = *(void*)(x26 + 8)[1];
    x4 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x4 + 0xb8);
    x5 = *(void*)(x26 + 0x18);
    if (x4 != x0) {
        x6 = xzr;
    } else {
        x27 = *(void*)(x4);
        x6 = x4 + 0x90;
        w6 = *(void*)(x6);
        __asm("cset x6, eq");
    }
    stack_28 = x0;
    stack_40 = x3;
    stack_30 = x5;
    stack_20 = x4;
    stack_1d = w6;
    if (((w6 >> 0) & 1) != 0) {
        sub_339430(x4, 2, 5);
        x0 = stack_28;
    }
    sub_335ce0();
    if (((w1 >> 0) & 1) != 0) {
        x0 = 1;
        x1 = stack_28;
        *(void*)(x1 + 0xb6) = w0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = stack_28;
        w4 = *(void*)(x3 + 0xb6);
        if (((w4 >> 0) & 1) != 0) {
            sub_365130("", 0x11);
            goto label_31af80;
        } else {
            goto label_31aeec;
        }
    }
}

