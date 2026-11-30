// sub_33a1a0 at 0x33a1a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33a1a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33a298:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_33a1c8:
    stack_20 = x28;
    x0 = x28;
    *(void*)(x28 + 0x48) = x0;
    x0 = stack_0;
    *(void*)(x28 + 0x40) = x0;
    x0 = sp + 0x30;
    sub_369930(x0);
    sub_332a70();
    x0 = stack_20;
    x1 = *(void*)(x0 + 0x30);
    x2 += 0xc60;
    if (x1 == x2) {
        sub_33a2b0();
        x0 = stack_20;
        x2 += 0xc60;
    }
    x1 = *(uint64_t*)0x6e7108;
    if (w1 == 1) {
        sub_2f3490();
        x0 = stack_20;
        x2 += 0xc60;
    }
    x1 = *(void*)(x0 + 0x30);
    x26 = *(void*)(x1 + 0xb0);
    if (x26 != 0) {
        (*x0)(*(void*)(x26));
        x0 = stack_20;
        x2 += 0xc60;
    }
    x1 = *(void*)(x0 + 0x30);
    if (x1 != x2) {
        sub_343390(*(void*)(x1 + 0xd8));
        x1 = stack_20;
        x1 = *(void*)(x1 + 0x30);
        *(void*)(x1 + 0xd8) = xzr;
    }
    sub_33ec10();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2);
    if (x28 != x2) {
        sub_365130("am %s not foundperf event close: %wpath cannot be emptyread sample size: %wSHF_OS_NONCONFORMINGinvalid ELF shstrndxinval...", 0x13);
        goto label_33a298;
    }
    goto label_33a1c8;
}

