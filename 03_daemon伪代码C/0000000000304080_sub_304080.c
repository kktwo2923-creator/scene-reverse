// sub_304080 at 0x304080, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304080()
{
    stack_80 = x30;
    stack_8 = x29;
    x6 = *(uint64_t*)0x6a6a28;
    if (x6 == 0) {
        stack_8[0] = x0; stack_8[1] = x1;
        stack_18[0] = w2; stack_18[1] = w3;
        stack_20[0] = w4; stack_20[1] = w5;
        sub_36cad0();
        x0 = stack_28[0]; x1 = stack_28[1];
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_40 = xzr;
        x6 = &sub_304120;
        x7 = sp + 0x40;
        stack_48[0] = x6; stack_48[1] = x7;
        stack_58[0] = x0; stack_58[1] = x1;
        stack_68[0] = w2; stack_68[1] = w3;
        stack_70[0] = w4; stack_70[1] = w5;
        x0 = sp + 0x48;
        sub_3699f0(x0);
        x0 = stack_40;
        if (x0 >= 0x1000 /* unsigned */) {
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 = x0;
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

