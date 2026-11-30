// sub_346020 at 0x346020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_346020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3460fc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_346080:
    __asm("udiv w7, w3, w6");
    w3 = w7 * w6;
    x7 = x1 + x3;
    x7 += 2;
    x8 = x3 + x4;
    x8 -= x6;
    x2 = x5 + x2;
    x5 = x2 + 2;
    __asm("csel x3, x3, xzr, ge");
    __asm("csel x4, x8, x4, lt");
    x3 += x1;
    x1 = x4 - x1;
    x4 = x1 - 2;
    x2 += x3;
    x2 += 4;
    x1 = x3 + x1;
    x1 -= x6;
    __asm("csel x1, x1, x4, lt");
    __asm("cset x0, ge");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x3 = x0 + 8;
    x4 = *(void*)(x0);
    __asm("lsr x5, x4, #0x22");
    x3 = *(void*)(x3);
    x6 = *(void*)(x0 + 0x50);
    x5 -= ((uint64_t)x3 >> 34);
    __asm("sbfx x5, x5, #0x0, #0x1e");
    x5 = x6 + x5;
    if (x5 < 2) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = *(void*)(x0 + 0x28);
        x4 -= x3;
        __asm("sbfx x4, x4, #0x0, #0x1e");
        x1 = x5 + x1;
        x6 = *(void*)(x0 + 0x38);
        x4 = x6 + x4;
        if (w6 == 0) {
            sub_333200();
            goto label_3460fc;
        } else {
            goto label_346080;
        }
    }
}

