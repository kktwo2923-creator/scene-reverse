// sub_33b020 at 0x33b020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b020()
{
    stack_20 = x30;
    stack_8 = x29;
    sub_33ae00(xzr);
    x1 = *(uint64_t*)0x6a6a08;
    if (x1 != 0) {
        x0 = *(void*)(x1);
        if (x0 != 0) {
            sub_33b560();
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

