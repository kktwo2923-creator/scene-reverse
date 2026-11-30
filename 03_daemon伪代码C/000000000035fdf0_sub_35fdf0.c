// sub_35fdf0 at 0x35fdf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35fdf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35fed0:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_35fea0:
    x0 += 0x7a0;
    if (x1 != x0) {
        sub_36c0b0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x27 += 0xa00;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    if (x1 == 0) {
label_35fec8:
        sub_36bea0();
        goto label_35fed0;
    }
    x1 = 1;
    stack_8[0] = x0; stack_8[1] = x1;
    sub_36c4d0();
    x0 = stack_18;
    *(uint64_t*)0x6e58c8 = x0;
    if (x0 == 0) {
        x27 = "";
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        x27 = "";
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        x27 = sp + 0x25;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x4;
        x27 = sp + 0x35;
        *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x6;
        x3 = 0x6e69616d2f676f;
        sub_368470(2, sp + 0x25, 0x23, x3);
        x3 = 2;
        sub_36c4a0(x0, x1, x2, w3);
    }
    x27 += 0x9e0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    if (x2 > 0x400 /* unsigned */) {
        sub_36bea0(0x400);
        goto label_35fec8;
    }
    goto label_35fea0;
}

