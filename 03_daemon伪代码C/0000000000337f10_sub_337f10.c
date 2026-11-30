// sub_337f10 at 0x337f10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337f10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_338078:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_337fe4:
    x1 = *(uint64_t*)0x6b95f0;
    x2 = *(uint64_t*)0x6b8b48;
    if (x1 != x2) {
        w2 = *(uint64_t*)0x6e6aa0;
        if (((w2 >> 0) & 1) != 0) {
            x0 += 0xb48;
            sub_362490(x0, x1);
            x1 = stack_50;
        }
        x2 += 0xb48;
        *(uint64_t*)0x6b9b48 = x1;
    }
    x1 = *(uint64_t*)0x6ba5f8;
    x2 += 0x840;
    x0 += 0x838;
    sub_30bda0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x2 = x0 + 0x90;
    w2 = *(void*)(x2);
    if (w2 == 0) {
label_338064:
        sub_365130("", 0x19);
        goto label_338078;
    }
    stack_68 = x0;
    x0 += 0x838;
    sub_30b8d0();
    x27 += 0x5f0;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    x1 += 1;
    x2 = *(uint64_t*)0x6b9600;
    if (x2 < x1 /* unsigned */) {
        x4 += 0xc60;
        sub_366eb0(x0, x1, x2, 1);
        *(uint64_t*)0x6b9600 = x2;
        w5 = *(uint64_t*)0x6e5aa0;
        if (w5 != 0) {
            x0 = sub_36bbd0(x0, x1, *(uint64_t*)0x6b95f0);
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
        }
        *(uint64_t*)0x6b95f0 = x0;
    }
    *(uint64_t*)0x6b95f8 = x1;
    x2 = x1 - 1;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x0 + (x2 << 3)));
        x4 = stack_68;
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x3;
    } else {
        x4 = stack_68;
    }
    *(void*)(x0 + (x2 << 3)) = x4;
    if (x1 == 0) {
        sub_36bea0();
        goto label_338064;
    }
    goto label_337fe4;
}

