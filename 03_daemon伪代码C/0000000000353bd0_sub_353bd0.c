// sub_353bd0 at 0x353bd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_353bd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_353d18:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_353c90:
    *(void*)(x0 + 16) = x4;
    if (x4 > 0) {
        sub_3553b0(x0, xzr, x2, x3);
        x0 = stack_38;
        x3 = stack_20;
    }
    x1 = *(void*)(x0 + 8)[0]; x2 = *(void*)(x0 + 8)[1];
    if (x2 != 0) {
        x1 = *(void*)(x1 + 8);
        x2 = x0 + 0x30;
        *(void*)(x2) = x1;
    } else {
        x1 = x0 + 0x30;
        *(void*)(x1) = xzr;
    }
    if (x3 == 1) {
        x0 += 0x38;
        *(void*)(x0) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
    if (x3 == 0) {
label_353d10:
        sub_36bea0();
        goto label_353d18;
    }
    x2 = *(void*)(x2);
    x3 = *(void*)(x2 + 0x48);
    if (x0 != x3) {
label_353d00:
        sub_365130("", 12);
        goto label_353d10;
    }
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbc0(x0, x1, x2, *(void*)(x2 + 0x48));
        *(void*)(x25) = x3;
    }
    *(void*)(x2 + 0x48) = xzr;
    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
    x4 = x3 - 1;
    if (x4 > 0) {
        x5 = x2 + (x4 << 4);
        x5 = *(void*)(x5)[0]; x6 = *(void*)(x5)[1];
        *(void*)(x2 + 8) = x6;
        w6 = *(uint64_t*)0x6e5aa0;
        if (w6 != 0) {
            sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x2));
            *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
        }
        *(void*)(x2) = x5;
    }
    x2 = *(void*)(x0 + 8)[0]; x5 = *(void*)(x0 + 8)[1];
    if (x5 <= x4 /* unsigned */) {
label_353cfc:
        sub_36bea0();
        goto label_353d00;
    }
    x2 += (x4 << 4);
    *(void*)(x2 + 8) = xzr;
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbc0(x0, x1, x2, x3, x4, *(void*)(x2));
        *(void*)(x25) = x5;
    }
    *(void*)(x2) = xzr;
    x2 = *(void*)(x0 + 0x18);
    if (x2 < x4 /* unsigned */) {
        sub_36bea0();
        goto label_353cfc;
    }
    goto label_353c90;
}

