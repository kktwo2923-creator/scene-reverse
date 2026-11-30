// sub_32dad0 at 0x32dad0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32dad0()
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
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x3 = x0 + 0x40;
    sub_32d2d0(x0, x1, x2, x3);
    sub_32d400(stack_20, stack_40, stack_48);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

