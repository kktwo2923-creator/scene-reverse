// sub_341810 at 0x341810, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341810()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 = sub_34dfe0(*(uint64_t*)0x697388, x1);
    x2 = stack_10;
    *(void*)(x2)[0] = x0; *(void*)(x2)[1] = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

