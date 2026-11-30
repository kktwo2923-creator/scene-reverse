// sub_3434c0 at 0x3434c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3434c0(int64_t x0)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_10 = x28;
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    if (x1 != 0) {
        x0 += 0x3f8;
        sub_3699f0(x0);
        x0 = stack_38;
    }
    x1 = *(void*)(x0 + 0x30);
    if (x1 != 0) {
label_343504:
        x1 = &sub_343550;
        stack_18[0] = x1; stack_18[1] = x0;
        x0 = sp + 0x18;
        sub_3699f0(x0);
        x0 = stack_38;
    } else {
        w1 = *(void*)(x0 + 4);
        if (w1 != 0) {
            goto label_343504;
        }
    }
    x1 = stack_10;
    x2 = *(void*)(x1 + 0x30);
    x3 = x0;
    *(void*)(x2 + 0xd0) = x0;
    x0 = *(void*)(x1 + 0x30);
    *(void*)(x3 + 0x30) = x0;
    x0 = 1;
    *(void*)(x3 + 4) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

