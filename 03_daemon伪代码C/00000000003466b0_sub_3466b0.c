// sub_3466b0 at 0x3466b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3466b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_346708:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3466d8:
    x1 = 1;
    sub_346720(x0, w1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x2 = x0 + 0x20;
    w3 = *(void*)(x2);
    if (w3 != 0) {
        sub_365130("", 0x1f);
        goto label_346708;
    }
    goto label_3466d8;
}

