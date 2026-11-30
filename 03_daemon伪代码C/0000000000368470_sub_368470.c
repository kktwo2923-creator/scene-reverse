// sub_368470 at 0x368470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_368470()
{
    stack_30 = x30;
    stack_8 = x29;
    x26 = *(uint64_t*)0x6b9e58;
    if (x26 == 0) {
        stack_8[0] = x0; stack_8[1] = x1;
        sub_36c520(x0, x1, w2);
        x0 = stack_20;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        (*x3)(x0, x1, x2, *(void*)(x26));
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

