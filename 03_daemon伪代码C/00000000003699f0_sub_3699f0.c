// sub_3699f0 at 0x3699f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3699f0()
{
    stack_10 = x30;
    stack_8 = x29;
    x3 = stack_18;
    x26 = x3;
    x4 = *(void*)(x28 + 0x30);
    x5 = *(void*)(x4 + 0x48);
    if (x5 == x28) {
        x3 = *(void*)(x26);
        x30 = stack_0;
        goto *x3; /* computed jump */
    } else {
        x5 = *(void*)(x4);
        if (x5 == x28) {
            x3 = *(void*)(x26);
            x30 = stack_0;
            goto *x3; /* computed jump */
        } else {
            x6 = *(void*)(x4 + 0xb8);
            if (x6 == x28) {
                sub_369340();
                x28 = x5;
                sub_36ce40();
                x3 = *(void*)(x28 + 0x38);
                (*x3)(x0, x1, x2, *(void*)(x26));
                x3 = *(void*)(x28 + 0x30);
                x28 = *(void*)(x3 + 0xb8);
                sub_36ce40();
                x0 = *(void*)(x28 + 0x38);
                x29 = *(void*)(x28 + 0x60);
                *(void*)(x28 + 0x38) = xzr;
                *(void*)(x28 + 0x60) = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                (*x3)(x0, x1, x2, &sub_36d430);
                return sub_36bb90(); /* tail call */
            }
        }
    }
}

