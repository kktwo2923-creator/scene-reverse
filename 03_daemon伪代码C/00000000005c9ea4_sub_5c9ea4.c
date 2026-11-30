// sub_5c9ea4 at 0x5c9ea4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c9ea4(int64_t x0)
{
    stack_10[0] = x20; stack_10[1] = x19;
    x20 = *(void*)(x0);
    x19 = x0;
    x0 = sub_5cb210(x20);
    if (x0 == 0) {
        if (x20 == 0) {
            sub_5cb210(1);
        } else {
            x0 = xzr;
        }
    }
    *(void*)(x19 + 8) = x0;
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

