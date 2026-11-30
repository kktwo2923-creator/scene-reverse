// sub_3387a0 at 0x3387a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3387a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_338800:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3387cc:
    sub_338710(x0, x1, x2, x3);
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6bd5c8;
    x3 = x2 + 1;
    if (x2 > x3) {
        sub_365130("", 0x1b);
        goto label_338800;
    }
    goto label_3387cc;
}

