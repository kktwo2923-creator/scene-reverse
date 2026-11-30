// sub_357cc0 at 0x357cc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357cc0(int64_t x0, int64_t x3)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    if (x3 == 0) {
        x5 = 1;
    } else {
        x5 = *(void*)(x3 + 16);
        x6 = 0xffe0;
        x5 = x6 - x5;
        __asm("cset x5, gt");
    }
    if (((w5 >> 0) & 1) != 0) {
        sub_357dd0(x0, x1, x2, x3, x4, w5);
        w5 = stack_37;
    }
    x4 = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

