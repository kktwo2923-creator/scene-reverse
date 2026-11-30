// sub_336740 at 0x336740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336740(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x190);
    if (x2 == 0) {
        sub_365130("", 0x32);
        __halt(); /* stops here */
    } else {
        x1 = *(void*)(x0 + 0x30);
        x1 = *(void*)(x1 + 0xd0);
        x27 = *(void*)(x1);
        x2 = *(void*)(x1 + 0x37e8);
        if (x2 != 0) {
            stack_48 = x0;
            stack_20 = x1;
            x0 = &sub_3367c0;
            stack_28[0] = x0; stack_28[1] = x1;
            x0 = sp + 0x28;
            sub_3699f0(x0);
            x0 = stack_48;
            x1 = stack_20;
        }
        x2 = *(void*)(x0 + 0x190);
        *(void*)(x1 + 0x37e8) = x2;
        *(void*)(x0 + 0x190) = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

