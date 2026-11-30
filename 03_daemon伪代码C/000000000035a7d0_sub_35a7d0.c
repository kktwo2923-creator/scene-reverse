// sub_35a7d0 at 0x35a7d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a7d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    if (((w2 >> 0) & 1) == 0) {
        x4 = *(void*)(x0 + 0xd0);
        x27 = *(void*)(x4);
        x5 = -1;
        *(void*)(x4 + 0x11f8) = x5;
        x2 = 0x17;
        x3 = 3;
    } else {
        x2 = 0x18;
        x3 = 1;
    }
    stack_47 = w2;
    sub_358bc0(x0, x1, 3);
    sub_358eb0(x0, x1, stack_47, xzr, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

