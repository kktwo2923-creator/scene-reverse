// sub_3582d0 at 0x3582d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3582d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3583c4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_3582f4:
    x0 += 0x378;
    sub_362510(x0, xzr);
    x0 += 0x380;
    sub_362510(x0, xzr);
    sub_3466b0(*(uint64_t*)0x6be360);
    sub_3466b0(*(uint64_t*)0x6be368);
    sub_356360(*(uint64_t*)0x6be388);
    sub_306850(*(uint64_t*)0x6be390, xzr);
    w2 = *(uint64_t*)0x6e6aa0;
    if (w2 != 0) {
        x27 += 0x360;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        sub_36bbe0(x0, *(uint64_t*)0x6be390);
        *(void*)(x25) = x1;
        *(void*)(x25 + 8)[0] = x2; *(void*)(x25 + 8)[1] = x3;
    }
    *(uint64_t*)0x6be390 = xzr;
    x27 += 0x360;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    sub_3563e0(*(uint64_t*)0x6be388);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6be530;
    if (((w2 >> 0) & 1) != 0) {
        sub_365130("out with interface rec", 0x2a);
        goto label_3583c4;
    }
    goto label_3582f4;
}

