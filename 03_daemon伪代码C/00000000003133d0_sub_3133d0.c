// sub_3133d0 at 0x3133d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3133d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_60 = x3;
    stack_58 = x2;
    sub_304080(x0, x1, xzr, 0x22, -1, xzr);
    if (x1 == 0) {
        sub_34af40(x0, stack_50, stack_58, stack_60);
        x0 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

