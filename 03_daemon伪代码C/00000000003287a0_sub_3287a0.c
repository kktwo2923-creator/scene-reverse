// sub_3287a0 at 0x3287a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3287a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_328814:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3287d0:
    x2 = *(void*)(x0);
    *(void*)(x1) = x2;
    x2 = *(void*)(x0);
    if (x2 == 0) {
        *(void*)(x0 + 8) = x1;
    } else {
        *(void*)(x2 + 8) = x1;
    }
    *(void*)(x0) = x1;
    *(void*)(x1 + 16) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x1);
    if (x2 != 0) {
label_328800:
        sub_365130("", 16);
        goto label_328814;
    }
    x2 = *(void*)(x1 + 8);
    if (x2 != 0) {
        goto label_328800;
    }
    x2 = *(void*)(x1 + 16);
    if (x2 != 0) {
        goto label_328800;
    }
    goto label_3287d0;
}

