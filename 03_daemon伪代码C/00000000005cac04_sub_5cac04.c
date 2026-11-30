// sub_5cac04 at 0x5cac04, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5cac04(int64_t x0)
{
    stack_50 = x19;
    x19 = x0;
    sub_5cb5c0(sp + 8);
    sub_5cb6f0();
    sub_5cb700(x0, sp + 8);
    sub_5cb710(sp + 8, x29 + 0x18, sp);
    sub_5cb720(sp + 8);
    x8 = arg_18;
    x9 = stack_0;
    x9 += x8;
    *(void*)(x19)[0] = x8; *(void*)(x19)[1] = x9;
    x19 = stack_50;
    return x0;
}

