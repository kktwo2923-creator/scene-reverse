// sub_352d70 at 0x352d70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352d70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_352e24:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_352da0:
    stack_58 = x0;
    x2 = x3 + (x2 << 4);
    x2 = *(void*)(x2 + 8);
    x3 = *(void*)(x0)[0]; x0 = *(void*)(x0)[1];
    stack_40 = x2;
    w2 = *(void*)(x3);
    x3 = *(void*)(x3 + 4);
    x4 = 0x7cd0b7fd;
    w3 *= w4;
    x0 = sub_351f50(x0, x2 ^ x3);
    x2 = stack_40;
    x3 = x0 + x2;
    x2 = stack_58;
    x0 = *(void*)(x2)[0]; x1 = *(void*)(x2)[1];
    x0 = sub_352ab0(x0, x1, 2, x3, xzr);
    x1 = x0;
    x0 = stack_38;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    if (((w2 >> 31) & 1) != 0) {
        x0 = xzr;
        x1 = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0 + 16);
        x27 = *(void*)(x3);
        __asm("sxtw x2, w2");
        if (x2 >= 0x100000 /* unsigned */) {
            sub_36bea0(0x100000);
            goto label_352e24;
        } else {
            goto label_352da0;
        }
    }
}

