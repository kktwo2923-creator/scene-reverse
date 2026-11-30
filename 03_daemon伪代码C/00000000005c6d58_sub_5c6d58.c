// sub_5c6d58 at 0x5c6d58, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6d58(int64_t x0)
{
    stack_70 = x21;
    stack_80[0] = x20; stack_80[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    x20 = x0;
    x0 = sub_5cb2d0(*(void*)(x19), sp + 4);
    if (w0 < 1) {
        x21 = xzr;
    } else {
        w0 += 1;
        x0 = sub_5cb210();
        x21 = x0;
        sub_5cb2e0(x0, sp + 4);
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 8) = x21;
    x20 = stack_80[0]; x19 = stack_80[1];
    x21 = stack_70;
    return x0;
}

