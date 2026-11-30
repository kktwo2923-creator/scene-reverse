// sub_343450 at 0x343450, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_343450()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    sub_3434c0(x0);
    x1 = stack_28;
    x2 = *(void*)(x1 + 0x30);
    x2 = *(void*)(x2 + 0x718);
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x60));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
    }
    sub_310b90(*(void*)(x1 + 0x38), x1, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

