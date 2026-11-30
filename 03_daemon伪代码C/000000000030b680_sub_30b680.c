// sub_30b680 at 0x30b680, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b680()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b6d4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    sub_30b4f0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2);
    if (x28 != x3) {
        x2 = *(void*)(x2 + 0x100);
        if (x2 != 0) {
            sub_365130("n g0bad system page size/gc/scan/stack:bytes/gc/scan/total:bytes/gc/heap/frees:bytes/gc/gomemlimit:bytesp mcache not flu...", 0x14);
            goto label_30b6d4;
        }
    }
    sub_30b4f0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

