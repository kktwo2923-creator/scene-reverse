// sub_3044a0 at 0x3044a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3044a0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_88 = x2;
    stack_58 = x28;
    x3 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x3 + 0xb8);
    if (x28 != x3) {
        x0 = 2;
        sub_36c4a0(w0);
    }
    x3 = stack_58;
    x0 = *(void*)(x3 + 0x30);
    x3 = *(void*)(x0);
    x3 = *(void*)(x3)[0]; x4 = *(void*)(x3)[1];
    stack_38 = x3;
    w3 = *(void*)(x0 + 0x121);
    sub_3043a0(x0, *(void*)(x3 + 0x38), xzr, w3, x4);
    x3 = *(void*)(x28 + 0x30);
    w4 = *(void*)(x3 + 0x28c);
    x4 += 1;
    *(void*)(x3 + 0x28c) = w4;
    x3 = *(void*)(x28 + 0x30);
    x4 = x28;
    *(void*)(x3 + 0x180) = x4;
    x3 = *(void*)(x28 + 0x30);
    *(void*)(x28 + 0xd0) = x3;
    x3 = stack_58;
    x4 = *(void*)(x3 + 0x30);
    stack_60 = x4;
    x27 = *(void*)(x4);
    x4 = *(void*)(x3 + 0x68)[0]; x5 = *(void*)(x3 + 0x68)[1];
    x3 = *(void*)(x3 + 0x78);
    sub_365740(x0, x1, x2, x3, x4, x5);
    x3 = stack_58;
    x4 = *(void*)(x3 + 0x30);
    *(void*)(x4 + 0x118) = wzr;
    x4 = *(void*)(x3 + 0x30);
    w5 = *(void*)(x4 + 0x119);
    if (((w5 >> 0) & 1) != 0) {
        *(void*)(x4 + 0x11a) = wzr;
    }
    w4 = *(void*)(x3 + 0xbd);
    if (((w4 >> 0) & 1) != 0) {
        x0 += 0x60;
        x1 += 0x420;
        sub_364d90();
        __halt(); /* stops here */
    } else {
        sub_304660(stack_78, stack_80, stack_88);
        x3 = stack_58;
        x3 = *(void*)(x3 + 0x30);
        x4 = 1;
        sub_341b10(x0, x1, x2, x3, w4);
        x3 = stack_58;
        x4 = *(void*)(x3 + 0x30);
        w5 = *(void*)(x4 + 0x119);
        if (((w5 >> 0) & 1) != 0) {
            x5 = *(void*)(x4 + 0x148);
            if (w5 == 0) {
                x5 = 1;
                *(void*)(x4 + 0x11a) = w5;
            }
        }
        x4 = *(void*)(x3 + 0x30);
        x5 = stack_60;
        if (x4 != x5) {
            sub_365130("", 0x26);
            x0 += 0x60;
            x1 += 0x420;
            sub_364d90();
            __halt(); /* stops here */
        } else {
            sub_33fc40(stack_30, stack_48, stack_50);
            x3 = stack_58;
            x4 = *(void*)(x3 + 0x30);
            x4 = *(void*)(x4);
            x5 = stack_38;
            x6 = stack_40;
            *(void*)(x4)[0] = x5; *(void*)(x4)[1] = x6;
            x4 = *(void*)(x3 + 0x30);
            x4 = *(void*)(x4);
            x5 += 0x3a0;
            *(void*)(x4 + 16) = x5;
            x4 = *(void*)(x3 + 0x30);
            x4 = *(void*)(x4);
            x5 = *(void*)(x4 + 16);
            *(void*)(x4 + 0x18) = x5;
            x3 = *(void*)(x3 + 0x30);
            w4 = stack_2f;
            *(void*)(x3 + 0x121) = w4;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

