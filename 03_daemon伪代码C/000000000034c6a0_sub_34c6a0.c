// sub_34c6a0 at 0x34c6a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34c6a0(int64_t x0)
{
    stack_20 = x30;
    stack_8 = x29;
    sub_34cb70(w0);
    w1 = stack_28;
    x2 = x1;
    if (x2 >= 0x41 /* unsigned */) {
        sub_36bea0(0x41);
    } else {
        x0 += 0x240;
        x0 += (x2 << 2);
        *(void*)(x0) = wzr;
        sub_36c5d0(x0, w1);
        sub_36ccf0();
        sub_36ccf0();
        sub_36ccf0();
        sub_332ac0(stack_28, xzr);
        w0 = stack_28;
        sub_36c5d0(w0);
        sub_36ccf0();
        sub_36ccf0();
        sub_36ccf0();
        x0 = 2;
        sub_36c4a0(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

