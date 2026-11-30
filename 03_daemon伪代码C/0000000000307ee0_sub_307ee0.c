// sub_307ee0 at 0x307ee0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307ee0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_307fe8:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_307f90:
    w0 = *(void*)(x4 + 0x288);
    x1 = stack_40;
    *(void*)(x1) = w0;
    *(void*)(x4 + 0x288) = wzr;
    x0 = x3;
    *(void*)(x4 + 0x180) = x3;
    *(void*)(x0 + 0xd0) = x4;
    *(void*)(x2 + 0xd0) = xzr;
    x1 = 1;
    *(void*)(x2 + 0xb4) = w1;
    *(void*)(x2 + 0xa0) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x5 = *(void*)(x26 + 0x18)[0]; x6 = *(void*)(x26 + 0x18)[1];
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    x0 += 16;
    x0 = sub_340c90(x0, x1, x2, xzr, xzr, x5, x6);
    stack_30 = x0;
    x0 += 0x600;
    x0 = sub_30e0a0();
    x5 = stack_28;
    *(void*)(x0) = x5;
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbc0();
        x2 = stack_38;
        *(void*)(x25) = x2;
    } else {
        x2 = stack_38;
    }
    *(void*)(x0 + 8) = x2;
    x3 = stack_30;
    x27 = *(void*)(x3);
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        x0 = sub_36bbd0(x0, x1, x2, x3, *(void*)(x3 + 0x88));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x4;
    }
    *(void*)(x3 + 0x88) = x0;
    x4 = *(void*)(x2 + 0x30);
    x5 = *(void*)(x2 + 0xd0);
    if (x5 != x4) {
        sub_365130("kedmnotetsleep not on g0bad system page size/gc/scan/stack:bytes/gc/scan/total:bytes/gc/heap/frees:bytes/gc/gomemlimit:b...", 0x14);
        goto label_307fe8;
    }
    goto label_307f90;
}

