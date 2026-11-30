// sub_33bcf0 at 0x33bcf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33bcf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33bddc:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_33bd24:
    stack_20 = x28;
    x0 += 0x5a0;
    sub_30b8d0();
    x1 = stack_20;
    sub_344db0(*(void*)(x1 + 0x30));
    x0 += 0x5a0;
    sub_30bda0();
    stack_18 = x28;
    x1 = *(void*)(x28 + 0x30);
    x27 = *(void*)(x1);
    sub_30b410(x1 + 0x158);
    x1 = stack_18;
    x1 = *(void*)(x1 + 0x30);
    *(void*)(x1 + 0x158) = xzr;
    x1 = stack_20;
    x1 = *(void*)(x1 + 0x30);
    sub_343390(*(void*)(x1 + 0xd8));
    x1 = stack_20;
    x1 = *(void*)(x1 + 0x30);
    *(void*)(x1 + 0xd8) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    if (w3 != 0) {
label_33bdc8:
        sub_365130("stopm holding locks", 0x13);
        goto label_33bddc;
    }
    x3 = *(void*)(x2 + 0xd0);
    if (x3 != 0) {
label_33bdb8:
        sub_365130("", 15);
        goto label_33bdc8;
    }
    w2 = *(void*)(x2 + 0x114);
    if (((w2 >> 0) & 1) != 0) {
        sub_365130("", 14);
        goto label_33bdb8;
    }
    goto label_33bd24;
}

