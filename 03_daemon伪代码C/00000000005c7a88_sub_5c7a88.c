// sub_5c7a88 at 0x5c7a88, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7a88(int64_t x0)
{
    stack_10 = x21;
    stack_20[0] = x20; stack_20[1] = x19;
    x19 = x0;
    x0 = sub_36bb30();
    w21 = *(void*)(x19);
    x20 = x0;
    arg_18 = wzr;
    x0 = sub_5cb3e0(w21, 0x40000005, x29 + 0x18);
    if (w0 == 0) {
        x0 = sub_5cb3a0(x0, w21, 0x13);
        wzr = w0 + 1;
        __asm("csetm w21, eq");
    } else {
        w21 = -1;
    }
    x0 = sub_36bb30();
    x8 = x0 - x20;
    x8 = x19 + x8;
    *(void*)(x8 + 8) = w21;
    x20 = stack_20[0]; x19 = stack_20[1];
    x21 = stack_10;
    return x0;
}

