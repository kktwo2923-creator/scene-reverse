// sub_334ef0 at 0x334ef0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334ef0()
{
    stack_20 = x30;
    stack_8 = x29;
    x0 = sub_367bd0();
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w1 = *(void*)(x0 + 0x28);
        __asm("cset x0, eq");
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

