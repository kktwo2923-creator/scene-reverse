// sub_33fbd0 at 0x33fbd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33fbd0()
{
    stack_20 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3);
    if (x28 == x4) {
        sub_365130("", 0x1c);
    } else {
        x3 = *(void*)(x3 + 0x48);
        if (x28 == x3) {
            sub_365130("", 0x1c);
        } else {
            *(void*)(x28 + 0x40) = x0;
            *(void*)(x28 + 0x38) = x1;
            *(void*)(x28 + 0x58)[0] = xzr; *(void*)(x28 + 0x58)[1] = x2;
            x2 = *(void*)(x28 + 0x50);
            if (x2 != 0) {
                sub_365130("", 9);
                sub_365130("", 0x1c);
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

