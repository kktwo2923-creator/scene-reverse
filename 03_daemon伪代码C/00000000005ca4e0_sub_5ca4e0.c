// sub_5ca4e0 at 0x5ca4e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca4e0(int64_t x0)
{
    stack_10 = x19;
    x19 = x0;
    sub_5ca8a8();
    if (x19 != 0) {
        x8 = x0;
        if (x0 != 0) {
            arg_18 = x19;
            (*x8)(x29 + 0x18);
        }
    }
    x19 = stack_10;
    return x0;
}

