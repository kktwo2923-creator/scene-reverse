// sub_306260 at 0x306260, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_306260()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_58 = x2;
    x4 = x2;
    x1 = *(void*)(x1 + 0x20);
    x5 = x1;
    sub_30fcd0(x0, x1, x4, *(void*)(x0), x4, x5);
    x4 = stack_48;
    sub_36c0b0(stack_30, stack_58, *(void*)(x4));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

