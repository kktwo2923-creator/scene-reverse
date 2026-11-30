// sub_328700 at 0x328700, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_328700()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32878c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_328724:
    x2 = *(void*)(x0);
    if (x1 != x2) {
        x2 = *(void*)(x1)[0]; x3 = *(void*)(x1)[1];
        *(void*)(x3) = x2;
    } else {
        x2 = *(void*)(x1);
        *(void*)(x0) = x2;
    }
    x2 = *(void*)(x0 + 8);
    if (x1 != x2) {
        x0 = *(void*)(x1)[0]; x2 = *(void*)(x1)[1];
        *(void*)(x0 + 8) = x2;
    } else {
        x2 = *(void*)(x1 + 8);
        *(void*)(x0 + 8) = x2;
    }
    *(void*)(x1) = xzr;
    *(void*)(x1 + 8)[0] = xzr; *(void*)(x1 + 8)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x1 + 16);
    if (x0 != x2) {
        sub_365130("", 16);
        goto label_32878c;
    }
    goto label_328724;
}

