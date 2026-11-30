// sub_5cacc0 at 0x5cacc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5cacc0(int64_t x0)
{
    stack_10 = x19;
    x19 = x0;
    x0 = sub_5cb210(0x18);
    if (x0 == 0) {
        x8 = *(uint64_t*)0x695d08;
        sub_5cb540("runtime/cgo: out of memory in thread_start\n", 0x2b, 1, *(void*)(x8));
        sub_5cb580();
    } else {
        0 = *(void*)(x19);
        x8 = *(void*)(x19 + 16);
        *(void*)(x0) = 0;
        *(void*)(x0 + 16) = x8;
        x19 = stack_10;
        return sub_5ca8e0(); /* tail call */
    }
}

