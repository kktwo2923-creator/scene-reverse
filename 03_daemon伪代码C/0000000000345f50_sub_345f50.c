// sub_345f50 at 0x345f50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345f50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_346000:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_345fb0:
    x5 = x1 + 2;
    __asm("udiv w6, w2, w4");
    w2 = w6 * w4;
    x1 += x2;
    x1 += 2;
    x2 += x3;
    x2 -= x4;
    __asm("csel x1, x2, x3, lt");
    __asm("cset x0, ge");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x2 = x0 + 8;
    x3 = *(void*)(x0);
    __asm("lsr x4, x3, #0x22");
    x2 = *(void*)(x2);
    x5 = *(void*)(x0 + 0x50);
    x4 -= ((uint64_t)x2 >> 34);
    __asm("sbfx x4, x4, #0x0, #0x1e");
    xzr = x5 + x4;
    if (xzr < 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (/* Eq */ flags) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = *(void*)(x0 + 0x28);
            x3 -= x2;
            __asm("sbfx x3, x3, #0x0, #0x1e");
            x1 = x4 + x1;
            x4 = *(void*)(x0 + 0x38);
            x3 = x4 + x3;
            if (w4 == 0) {
                sub_333200();
                goto label_346000;
            } else {
                goto label_345fb0;
            }
        }
    }
}

