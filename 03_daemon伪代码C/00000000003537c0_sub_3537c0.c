// sub_3537c0 at 0x3537c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3537c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_353918:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3538d4:
    x0 = *(void*)(x3);
    x1 = stack_70;
    if (x1 == x0) {
        x0 = *(void*)(x3 + 8);
        x1 = x2 + 0x30;
        *(void*)(x1) = x0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    x27 = *(void*)(x0);
    x5 += 0x610;
    w5 = *(uint64_t*)0x6e5610;
    if (w5 == 0) {
        sub_330f60();
        x0 = stack_68;
        x1 = stack_70;
    }
    x5 = *(void*)(x1 + 0x48);
    if (x5 != 0) {
label_353904:
        sub_365130("", 15);
        goto label_353918;
    }
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        x0 = sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x1 + 0x48));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x5;
    }
    *(void*)(x1 + 0x48) = x0;
    x5 = *(void*)(x0 + 8)[0]; x6 = *(void*)(x0 + 8)[1];
    x2 = *(void*)(x0 + 0x18);
    x6 += 1;
    x7 = *(void*)(x1 + 0x18);
    if (x2 < x6 /* unsigned */) {
        x4 += 0xba0;
        sub_366eb0(x5, x6, x2, 1, x4, x5, x6, x7);
        x5 = stack_68;
        *(void*)(x5 + 0x18) = x2;
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            x0 = sub_36bbd0(x0, x1, *(void*)(x5 + 8));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
        }
        *(void*)(x5 + 8) = x0;
        x7 = stack_50;
        x6 = x1;
        x5 = x0;
        x0 = stack_68;
        x1 = stack_70;
    }
    *(void*)(x0 + 16) = x6;
    x2 = x6 - 1;
    x2 = x5 + (x2 << 4);
    *(void*)(x2 + 8) = x7;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x2));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
    }
    *(void*)(x2) = x1;
    x2 = *(void*)(x0 + 16);
    sub_355270(x0, x2 - 1);
    x2 = stack_68;
    x3 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
    if (x4 == 0) {
        sub_36bea0();
        goto label_353904;
    }
    goto label_3538d4;
}

