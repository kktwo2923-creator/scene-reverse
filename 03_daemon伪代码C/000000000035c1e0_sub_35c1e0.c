// sub_35c1e0 at 0x35c1e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c1e0(int64_t x0)
{
    stack_20 = x30;
    stack_8 = x29;
    x2 = 0xffffefff;
    x2 = x0 & x2;
    x2 -= 1;
    if (x2 > 10 /* unsigned */) {
        sub_365130("", 0x3b);
        sub_365130("", 0x1d);
        __halt(); /* stops here */
    } else {
        x3 += 0x9c0;
        x27 = *(void*)(x3 + (x2 << 3));
        goto *x27; /* computed jump */
    }
}

