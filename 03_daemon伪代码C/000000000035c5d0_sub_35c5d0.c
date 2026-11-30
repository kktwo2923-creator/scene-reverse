// sub_35c5d0 at 0x35c5d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c5d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 8);
    if (x2 != 0) {
        stack_38 = x0;
        x2 = &sub_35c640;
        stack_18[0] = x0; stack_18[1] = x1;
        x0 = sp + 16;
        sub_3699f0(x0, x1, x2);
        x0 = stack_38;
        *(void*)(x0 + 8) = xzr;
    }
    x0 += 16;
    sub_359270();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

