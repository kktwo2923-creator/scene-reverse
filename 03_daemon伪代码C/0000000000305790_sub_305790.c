// sub_305790 at 0x305790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_305790()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_305958:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3057e4:
    stack_50 = x1;
    stack_28 = x3;
    if (x5 == 0) {
        x0 = sub_362fc0(0x70, xzr, 1);
        x27 = *(void*)(x0);
        x3 = x0 + 16;
        w4 = *(uint64_t*)0x6e5aa0;
        if (w4 != 0) {
            sub_36bbd0(x0, *(void*)(x0 + 16));
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x1;
        }
        *(void*)(x0 + 16) = x3;
        x1 = x0;
    } else {
        x4 = *(void*)(x3 + 8);
        if (x4 == 0) {
            x0 = sub_362fc0(x5 + 0x70, xzr, 1);
            x27 = *(void*)(x0);
            x3 = x0 + 0x70;
            w4 = *(uint64_t*)0x6e5aa0;
            if (w4 != 0) {
                sub_36bbd0(x0, *(void*)(x0 + 16));
                *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x1;
            }
            *(void*)(x0 + 16) = x3;
            x1 = x0;
        } else {
            x0 += 0xe40;
            x0 = sub_30e0a0(x0, x1, x2, x3, x4, x5);
            stack_30 = x0;
            sub_362fc0(stack_20, stack_28, 1);
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                x1 = stack_30;
                x0 = sub_36bbd0(x0, x1, *(void*)(x1 + 16));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
            } else {
                x1 = stack_30;
            }
            *(void*)(x1 + 16) = x0;
        }
    }
    x2 = stack_28;
    x3 = *(void*)(x2);
    *(void*)(x1 + 0x18) = w3;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x28));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
    }
    *(void*)(x1 + 0x28) = x2;
    x2 = stack_50;
    *(void*)(x1 + 8) = x2;
    x2 = *(void*)(x28 + 0x188);
    if (x2 != 0) {
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x60));
            *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
        }
        *(void*)(x1 + 0x60) = x2;
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0 + 0x30);
    x4 = *(void*)(x3);
    if (x4 >= 0x10000 /* unsigned */) {
label_305944:
        sub_365130("", 0x26);
        goto label_305958;
    }
    w5 = *(void*)(x3 + 0x15);
    if (w5 > 8 /* unsigned */) {
label_305934:
        sub_365130("", 0x17);
        goto label_305944;
    }
    x5 = x4 * x1;
    __asm("umulh x4, x4, x1");
    if (x4 != 0) {
label_305920:
        x0 += 0xf20;
        x1 += 0x430;
        sub_364d90();
        goto label_305934;
    }
    x4 = 0xffffffffff90;
    if (x5 > x4 /* unsigned */) {
        goto label_305920;
    }
    if (((x1 >> 63) & 1) != 0) {
        goto label_305920;
    }
    goto label_3057e4;
}

