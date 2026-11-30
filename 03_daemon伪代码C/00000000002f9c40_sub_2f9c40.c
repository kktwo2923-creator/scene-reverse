// sub_2f9c40 at 0x2f9c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9c40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_10[0] = x1; stack_10[1] = x2;
            stack_20 = x3;
            stack_28[0] = w4; stack_28[1] = w5;
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            x1 = stack_10[0]; x2 = stack_10[1];
            x3 = stack_20;
            w4 = stack_28[0]; w5 = stack_28[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_80 = x1;
    if (x2 == 0) {
        x1 += 0x960;
    }
    __asm("sxtw x0, w0");
    stack_60 = x1;
    x2 = 0x16;
    stack_10[0] = x0; stack_10[1] = x1;
    __asm("sxtw x0, w4");
    __asm("sxtw x1, w5");
    stack_20[0] = x0; stack_20[1] = x1;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40(x0, x1, x2);
    x0 = stack_40;
    x1 = stack_50;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

