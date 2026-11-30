// sub_340ab0 at 0x340ab0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340ab0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = w0;
    x0 += 0xaa0;
    sub_30e0a0();
    x1 = stack_58;
    if (((w1 >> 31) & 1) == 0) {
        x2 = xzr;
        while (true) {
            x3 = 1;
            __asm("lsl x4, x3, x2");
            __asm("csel x4, x4, xzr, lo");
            if (w1 > w4) {
                x2 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
        stack_28 = x0;
        x1 = &sub_340b70;
        stack_30[0] = x1; stack_30[1] = x0;
        x0 = sp + 0x30;
        sub_3699f0(x0, x1, x2, x3, w4);
        x0 = stack_28;
        x1 = *(void*)(x0);
        x1 += 0x3a0;
        x2 = -1;
        *(void*)(x0 + 16)[0] = x1; *(void*)(x0 + 16)[1] = x2;
        x1 = *(void*)(x0);
        *(void*)(x1) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

