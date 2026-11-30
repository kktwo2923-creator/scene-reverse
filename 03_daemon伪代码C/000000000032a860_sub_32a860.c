// sub_32a860 at 0x32a860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32a860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32a98c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        }
    }
label_32a888:
    stack_40 = x1;
    stack_50 = w3;
    x27 = *(void*)(x0);
    x4 = 0x10090;
    x4 = x0 + x4;
    x5 = 0x100b8;
    x5 = x0 + x5;
    stack_20 = x5;
    w6 = *(uint64_t*)0x6e5aa0;
    if (w6 != 0) {
        x27 = x0 + 0x10000;
        sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x27 + 0x120));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x6;
    }
    stack_38 = x0;
    stack_48 = x2;
    x27 = x0 + 0x10000;
    *(void*)(x27 + 0x120) = x2;
    sub_32fa00(x4, x2);
    sub_32c430(stack_38, stack_50);
    x2 = *(uint64_t*)0x697470;
    x3 = stack_38;
    x27 = x3 + 0x10000;
    *(void*)(x27 + 0x78) = x2;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x27 = x3 + 0x10000;
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x27 + 0x118));
        x5 = stack_40;
        *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x4;
    } else {
        x5 = stack_40;
    }
    x27 = x3 + 0x10000;
    x0 = sub_3227f0(stack_20, stack_50, stack_48, x3, x4, x5);
    x3 = stack_38;
    x27 = x3 + 0x10000;
    x4 = *(void*)(x27 + 0x128);
    x4 += x0;
    x27 = x3 + 0x10000;
    *(void*)(x27 + 0x128) = x4;
    w4 = stack_50;
    x27 = x3 + 0x10000;
    *(void*)(x27 + 0x131) = w4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x4 = *(uint64_t*)0x697e00;
    if (x4 > 0x15 /* unsigned */) {
        sub_365130("", 0x2b);
        goto label_32a98c;
    }
    goto label_32a888;
}

