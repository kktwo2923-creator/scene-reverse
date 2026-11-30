// sub_357a60 at 0x357a60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357a60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_357ae8:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_357ab4:
    stack_18[0] = x0; stack_18[1] = xzr;
    stack_28[0] = x1; stack_28[1] = x2;
    x26 = x3;
    (*x2)(*(uint64_t*)0x6a59f8, sp + 0x18, *(void*)(x3));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_50 = x1;
    x3 += 0x61c;
    w3 = *(uint64_t*)0x6e561c;
    if (w3 != 0) {
label_357a9c:
        x3 += 0xfc8;
    } else {
        x3 = *(void*)(x28 + 0x30);
        x3 = *(void*)(x3 + 0xb8);
        if (x28 == x3) {
            x3 += 0xfe8;
        } else {
            goto label_357a9c;
        }
    }
    if (x2 == 0) {
        sub_36bea0();
        goto label_357ae8;
    }
    goto label_357ab4;
}

