// sub_33c5e0 at 0x33c5e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33c5e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33c66c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_33c610:
    sub_343710(-1, x1, x2);
    x0 = sub_3435a0();
    x1 = stack_20;
    x2 = x1 + 0x158;
    *(void*)(x1 + 0xd8) = x0;
    sub_30b390(x2);
    sub_33bcf0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0xd0);
    x3 = *(void*)(x28 + 0x30);
    if (x2 == x3) {
label_33c658:
        sub_365130("", 0x1a);
        goto label_33c66c;
    }
    x3 = *(void*)(x2 + 0xd8);
    if (x3 != 0) {
        sub_365130("rite after Readsimulated CAST failurecom.microsoft.emmx.betacom.miui.touchassistantcom.miui.securitycenterro.product.man...", 0x15);
        goto label_33c658;
    }
    goto label_33c610;
}

