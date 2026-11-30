// sub_34c8e0 at 0x34c8e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34c8e0(int64_t x0, int64_t x1)
{
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_30 = x1;
    w2 = *(uint64_t*)0x697346;
    if (((w2 >> 0) & 1) == 0) {
        w2 = *(uint64_t*)0x6e55ad;
        if (((w2 >> 0) & 1) == 0) {
            x0 = 2;
            sub_36c4a0(w0);
            x0 = 0x7b;
            x1 = 2;
            *(void*)(x0) = x1;
        }
    }
    sub_33ae00(1);
    x0 = sub_34cf00(stack_28);
    if (((w0 >> 0) & 1) == 0) {
        sub_34c730(stack_28, stack_30);
    }
    sub_33b2c0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

