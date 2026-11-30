// sub_5ca78c at 0x5ca78c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5ca78c(int64_t x0, int64_t x1)
{
    stack_20[0] = x20; stack_20[1] = x19;
    x8 = sp;
    __asm("csel x20, x8, x1, eq");
    x19 = x0;
    sub_5cac04(x20);
    x2 = *(void*)(x20);
    x3 = *(void*)(x19 + 8);
    *(void*)(x19) = x2;
    if (x2 >= x3 /* unsigned */) {
        x8 = *(uint64_t*)0x695d08;
        sub_5cb610(*(void*)(x8), "runtime/cgo: bad stack bounds: lo=%p hi=%p\n");
        w0 = sub_5cb580();
        return sub_5cb5a0(*(uint64_t*)0x6e5548, x0); /* tail call */
    } else {
        x20 = stack_20[0]; x19 = stack_20[1];
        return w0;
    }
}

