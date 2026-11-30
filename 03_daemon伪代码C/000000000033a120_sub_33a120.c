// sub_33a120 at 0x33a120, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33a120()
{
    stack_30 = x30;
    stack_8 = x29;
    stack_20 = x28;
    x0 = *(void*)(x28);
    stack_18 = x0;
    if (x0 != 0) {
        x2 = stack_20;
    } else {
        x1 = *(void*)(x28 + 8);
        stack_10 = x1;
        if (x1 == 0) {
            x1 = 0x4000;
            stack_10 = x1;
        }
        x1 = sp + 16;
        x2 = stack_20;
        *(void*)(x2 + 8) = x1;
        x3 = stack_10;
        x1 -= x3;
        x1 += 0x400;
        *(void*)(x2) = x1;
    }
    x0 = *(void*)(x2);
    x0 += 0x3a0;
    *(void*)(x2 + 16)[0] = x0; *(void*)(x2 + 16)[1] = x0;
    sub_33a1a0();
    x0 = stack_18;
    __asm("cset x0, eq");
    sub_33a310();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

