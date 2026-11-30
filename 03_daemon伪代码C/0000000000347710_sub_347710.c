// sub_347710 at 0x347710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    *(uint64_t*)0x6e562c = w0;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        sub_36bbd0(x0, x1, *(uint64_t*)0x6b8b70);
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
    }
    sub_3324d0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

