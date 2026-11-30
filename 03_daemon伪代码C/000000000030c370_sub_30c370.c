// sub_30c370 at 0x30c370, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30c370()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30c410:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30c3b4:
    __asm("lsl x2, x2, x0");
    __asm("csel x1, x3, xzr, lo");
    __asm("csel x2, x2, xzr, lo");
    *(uint64_t*)0x6e6760 = x2;
    x2 = *(uint64_t*)0x6e6768;
    x2 -= x0;
    *(uint64_t*)0x6e6768 = x2;
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(uint64_t*)0x6e6768;
    if (x0 > x2) {
label_30c3fc:
        sub_365130("", 0x26);
        goto label_30c410;
    }
    x1 = 0x40;
    x1 -= x0;
    if (((x1 >> 63) & 1) != 0) {
label_30c3f8:
        sub_3331a0();
        goto label_30c3fc;
    }
    x2 = *(uint64_t*)0x6e6760;
    __asm("lsr x3, x2, x1");
    if (((x0 >> 63) & 1) != 0) {
        sub_3331a0();
        goto label_30c3f8;
    }
    goto label_30c3b4;
}

