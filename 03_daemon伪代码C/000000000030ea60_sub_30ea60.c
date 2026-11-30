// sub_30ea60 at 0x30ea60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30ea60(int64_t x0, int64_t x1, int64_t x2)
{
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    stack_68 = x2;
    x2 = *(void*)(x0 + 0x68);
    x3 = *(void*)(x0 + 0x18);
    x4 = x1 - x3;
    w5 = *(void*)(x0 + 0x5c);
    x4 *= x5;
    __asm("lsr x4, x4, #0x20");
    x1 = x2 * x4;
    sub_30eaf0(x0, x1);
    x4 = stack_60;
    x5 = stack_40;
    if (x4 != x5) {
        x7 = stack_68;
label_30ead4:
        x6 = x4 - x1;
        sub_30edc0(x0, x1, x2, x3, x6, x7 + x4);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x6 = stack_58;
        x6 = *(void*)(x6 + 0x68);
        x7 = stack_68;
        if (x7 != x6) {
            goto label_30ead4;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

