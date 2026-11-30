// sub_323130 at 0x323130, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323130()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32321c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_3231e0:
    x3 = x2 + 0x20;
    *(void*)(x3 + (x0 << 3)) = x1;
    x0 = *(void*)(x2 + 16);
    x0 += 1;
    *(void*)(x2 + 16) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0);
    if (x1 < x3 /* unsigned */) {
label_323208:
        sub_365130("", 0x1b);
        goto label_32321c;
    }
    x3 = *(void*)(x0 + 8);
    if (x1 >= x3 /* unsigned */) {
        goto label_323208;
    }
    x3 = x0 + 0x18;
    if (((w2 >> 0) & 1) != 0) {
        x3 = x0 + 0x28;
    }
    stack_40 = x1;
    stack_20 = x3;
    x2 = *(void*)(x3);
    if (x2 == 0) {
        x0 = sub_325c40();
        *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
        x1 = stack_20;
        *(void*)(x1) = x0;
        x1 = stack_40;
        x2 = x0;
    } else {
        x4 = *(void*)(x2 + 16);
        if (x4 == 0xfc) {
            x2 = *(void*)(x0 + 0x20);
            if (x2 == 0) {
                x0 = sub_325c40();
                x1 = stack_40;
                x3 = stack_20;
                x2 = x0;
            } else {
                *(void*)(x0 + 0x20) = xzr;
            }
            *(void*)(x2 + 16) = xzr;
            x0 = *(void*)(x3);
            *(void*)(x2 + 0x18) = x0;
            *(void*)(x3) = x2;
        }
    }
    x0 = *(void*)(x2 + 16);
    if (x0 >= 0xfc /* unsigned */) {
        sub_36bea0(x0, 0xfc);
        goto label_323208;
    }
    goto label_3231e0;
}

