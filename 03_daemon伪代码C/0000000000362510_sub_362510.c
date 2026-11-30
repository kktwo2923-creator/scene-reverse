// sub_362510 at 0x362510, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_362510()
{
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e6aa0;
    if (((w2 >> 0) & 1) != 0) {
        sub_362490(x0, x1);
        x0 = stack_28;
        x1 = stack_30;
    }
    *(void*)(x0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

