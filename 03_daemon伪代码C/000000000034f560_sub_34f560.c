// sub_34f560 at 0x34f560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34f560()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34f5e0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_34f598:
    x3 = *(void*)(x0 + 8);
    *(void*)(x0 + 0x20) = x3;
    *(void*)(x0 + 8) = x2;
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        sub_36bbd0(x0, x1, *(void*)(x0 + 0x18));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
    }
    *(void*)(x0 + 0x18) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x1 == 0) {
        x2 = &sub_34f550;
    } else {
        x2 = *(void*)(x1);
    }
    x3 = *(void*)(x0 + 0x20);
    if (x3 != 0) {
        sub_365130("", 0x1a);
        goto label_34f5e0;
    }
    goto label_34f598;
}

