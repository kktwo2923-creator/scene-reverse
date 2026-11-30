// sub_348810 at 0x348810, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_348810()
{
    stack_10 = x30;
    stack_8 = x29;
    x0 = sub_36bef0();
    if (x0 != 0) {
        x1 = *(void*)(x0);
        x0 = *(void*)(x1);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

