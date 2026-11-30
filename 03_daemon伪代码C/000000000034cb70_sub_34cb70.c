// sub_34cb70 at 0x34cb70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34cb70(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_30 = xzr;
    w1 = w0;
    x2 = x1 - 1;
    __asm("asr x2, x2, #0x3f");
    x1 += ((uint64_t)x2 >> 59);
    x1 -= 1;
    __asm("asr x1, x1, #0x5");
    if (x1 >= 2 /* unsigned */) {
        sub_36bea0();
    } else {
        x2 = sp + 0x30;
        w3 = *(void*)(x2 + (x1 << 2));
        x0 -= 1;
        x0 &= 0x1f;
        x4 = 1;
        __asm("lsl x0, x4, x0");
        x0 = x3 | x0;
        *(void*)(x2 + (x1 << 2)) = w0;
        x0 = 1;
        stack_8 = w0;
        stack_10[0] = x2; stack_10[1] = xzr;
        x0 = 8;
        sub_36c890(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

