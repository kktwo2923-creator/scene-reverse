// sub_343660 at 0x343660, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_343660()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_343704:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3436a4:
    x0 += 0x960;
    sub_320910(x0, x1);
    x2 = stack_18;
    x2 = *(void*)(x2 + 0x30);
    *(void*)(x2 + 0xd0) = xzr;
    x0 = stack_20;
    *(void*)(x0 + 0x30) = xzr;
    *(void*)(x0 + 4) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x2 + 0xd0);
    if (x1 == 0) {
label_3436f0:
        sub_365130("", 0x15);
        goto label_343704;
    }
    stack_18 = x28;
    x3 = *(void*)(x1 + 0x30);
    if (x3 != x2) {
label_3436d8:
        x2 = stack_18;
        x27 = *(void*)(x2);
        sub_365130("", 0x19);
        goto label_3436f0;
    }
    w2 = *(void*)(x1 + 4);
    if (w2 != 1) {
        goto label_3436d8;
    }
    goto label_3436a4;
}

