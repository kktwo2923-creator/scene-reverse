// sub_307940 at 0x307940, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307940(int64_t x0)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xb8);
    if (x28 != x2) {
        x0 = "";
        x1 = 0x1d;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = sp + 0x40;
        x3 = *(void*)(x28);
        if (x2 <= x3 /* unsigned */) {
label_3079b4:
            x0 = "";
            x1 = 0x1d;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x3 = *(void*)(x28 + 8);
            if (x2 > x3 /* unsigned */) {
                goto label_3079b4;
            } else {
                stack_10[0] = xzr; stack_10[1] = xzr;
                x0 = &sub_3079f0;
                stack_20 = x0;
                x0 = sp + 0x48;
                x1 = sp + 16;
                stack_28[0] = x0; stack_28[1] = x1;
                x0 = sp + 0x20;
                sub_3699f0(x0);
                x0 = stack_10[0]; x1 = stack_10[1];
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

