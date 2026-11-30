// sub_31a960 at 0x31a960, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a960()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31a9d4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_31a998:
    stack_20 = xzr;
    x1 = &sub_31a9e0;
    x2 = sp + 0x20;
    stack_28[0] = x1; stack_28[1] = x2;
    sub_338140(sp + 0x28);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x2 += 0xa98;
    w2 = *(uint64_t*)0x6bba98;
    x3 += 0xa9c;
    w3 = *(uint64_t*)0x6bba9c;
    if (w3 > w2 /* unsigned */) {
        sub_365130("", 0x17);
        goto label_31a9d4;
    }
    goto label_31a998;
}

