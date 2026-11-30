// sub_31baa0 at 0x31baa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31baa0()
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
    stack_10 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        sub_36bbd0(x0, x1, *(void*)(x0 + 0x188));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
    }
    *(void*)(x0 + 0x188) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

