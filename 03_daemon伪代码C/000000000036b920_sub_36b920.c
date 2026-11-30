// sub_36b920 at 0x36b920, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36b920()
{
    stack_10 = x30;
    stack_8 = x29;
    if (x28 == 0) {
label_36b9cc:
        x2 = sp;
        x13 = x2;
        x13 -= 16;
        x4 = xzr;
        x0 = (*x1)(stack_20, stack_18, x2, x3, x4);
        x2 = stack_8;
        stack_28 = x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x8 = *(void*)(x28 + 0x30);
        x3 = *(void*)(x8 + 0x48);
        if (x28 == x3) {
            goto label_36b9cc;
        } else {
            x3 = *(void*)(x8);
            if (x28 == x3) {
                goto label_36b9cc;
            } else {
                x0 = stack_20;
                x9 = x0;
                sub_369340(x0, stack_18, sp, x3, x28);
                x28 = x3;
                sub_36ce40();
                x0 = *(void*)(x28 + 0x38);
                x29 = *(void*)(x28 + 0x60);
                x13 = sp;
                x13 -= 16;
                stack_0 = x4;
                x4 = *(void*)(x4 + 8);
                x4 -= x2;
                x0 = (*x1)(x9, x1, x2, x3, x4);
                x9 = x0;
                x28 = stack_0;
                sub_36ce40();
                x5 = *(void*)(x28 + 8);
                x6 = stack_8;
                x5 -= x6;
                x0 = x9;
                stack_28 = w0;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

