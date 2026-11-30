// sub_2f28f0 at 0x2f28f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f28f0()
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
    stack_20 = x30;
    stack_8 = x29;
    sub_2f2df0(x0, x1);
    sub_2f2960(stack_28, stack_30);
    x26 = *(uint64_t*)0x6b8d88;
    if (x26 != 0) {
        (*x0)(*(void*)(x26));
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

