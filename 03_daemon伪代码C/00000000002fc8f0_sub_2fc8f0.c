// sub_2fc8f0 at 0x2fc8f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fc8f0()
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
    stack_28 = x0;
    sub_363310(*(void*)(x1 + 0x40), 1);
    x2 = stack_28;
    x27 = *(void*)(x2);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x0 = sub_36bbd0(x0, *(void*)(x2 + 16));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
    }
    *(void*)(x2 + 16) = x0;
    x1 = -0x7f7f7f7f7f7f7f80;
    *(void*)(x0) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

