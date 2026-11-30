// sub_304240 at 0x304240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304240(int64_t x0)
{
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = w0;
    x3 = *(uint64_t*)0x6a6a38;
    if (x3 == 0) {
label_304330:
        sub_332ba0();
    } else {
        w3 = *(uint64_t*)0x6e65bb;
        if (((w3 >> 0) & 1) != 0) {
            goto label_304330;
        } else {
            stack_34 = wzr;
            w3 = *(uint64_t*)0x6e65b8;
            if (((w3 >> 0) & 1) == 0) {
                x3 = xzr;
            } else {
                stack_38 = x28;
                x3 = stack_38;
            }
            stack_80 = x1;
            stack_88 = x2;
            if (x3 == 0) {
                stack_10[0] = x1; stack_10[1] = x2;
                sub_36c8e0(x0);
                x0 = stack_20;
                stack_34 = w0;
            } else {
                x4 = sp + 0x78;
                x5 = *(void*)(x3);
                if (x4 < x5 /* unsigned */) {
label_3042b0:
                    stack_10[0] = x1; stack_10[1] = x2;
                    sub_36c8e0(x0);
                    x0 = stack_20;
                    stack_34 = w0;
                } else {
                    x3 = *(void*)(x3 + 8);
                    if (x4 < x3 /* unsigned */) {
                        x0 = &sub_304340;
                        stack_40 = x0;
                        x0 = sp + 0x34;
                        x3 = sp + 0x78;
                        stack_48[0] = x0; stack_48[1] = x3;
                        stack_58[0] = x1; stack_58[1] = x2;
                        x0 = sp + 0x40;
                        sub_3699f0(x0);
                    } else {
                        goto label_3042b0;
                    }
                }
            }
            x3 = stack_34;
            if (w3 == 0x16) {
                sub_332ba0(stack_78, stack_80, stack_88);
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

