// sub_2f1da0 at 0x2f1da0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f1da0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f1e6c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_2f1e2c:
    __asm("cset x2, ne");
    __asm("cset x3, ne");
    x1 = x7;
    x4 = x8;
    x5 = x11;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x6 = -0x1c71c71c71c71c71;
    __asm("smulh x6, x0, x6");
    x6 = x0 + x6;
    __asm("asr x6, x6, #0x3");
    x6 -= ((int64_t)x0 >> 63);
    x7 = x6 + (x6 << 3);
    x0 -= x7;
    __asm("asr x7, x6, #0x2");
    if (((w6 >> 0) & 1) == 0) {
        x8 = x7 & 0x1f;
        __asm("asr x9, x6, #0x7");
        x7 = xzr;
    } else {
        __asm("asr x8, x6, #0x3");
        x8 &= 15;
        __asm("asr x9, x6, #0x7");
        __asm("cset x7, ne");
    }
    __asm("asr x10, x6, #0x1");
    if (((w10 >> 0) & 1) == 0) {
        x11 = x9 & 0x1f;
        __asm("asr x9, x9, #0x5");
    } else {
        x11 = x9 & 15;
        __asm("asr x9, x9, #0x4");
    }
    if (x9 != 0) {
        x0 += 0x60;
        x1 += 0xdc0;
        sub_364d90();
        goto label_2f1e6c;
    }
    goto label_2f1e2c;
}

