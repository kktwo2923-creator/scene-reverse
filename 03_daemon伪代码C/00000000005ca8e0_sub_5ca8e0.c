// sub_5ca8e0 at 0x5ca8e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5ca8e0(int64_t x0)
{
    stack_60 = x19;
    x19 = x0;
    sub_5cb660(x29 + 0x18);
    sub_5cb670(2, x29 + 0x18, sp + 16);
    sub_5cb5c0(sp + 0x18);
    sub_5cb5d0(sp + 0x18, 1);
    sub_5cb680(sp + 0x18, sp);
    x8 = stack_0;
    x2 += 0x310;
    x9 = *(void*)(x19);
    *(void*)(x9 + 8) = x8;
    x0 = sub_5ca5e4(sp + 8, sp + 0x18, x2, x19);
    w19 = w0;
    sub_5cb670(2, sp + 16, xzr);
    if (w19 != 0) {
        x0 = sub_5cb600(w19);
        sub_5ca2fc("pthread_create failed: %s", x0);
    } else {
        x19 = stack_60;
        return x0;
    }
}

