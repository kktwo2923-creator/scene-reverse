// sub_31a9e0 at 0x31a9e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a9e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31aa5c:
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_31aa18:
    x0 = x3 + 1;
    *(void*)(x2) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    x3 = *(void*)(x2);
    x4 = *(uint64_t*)0x6bbad0;
    if (x4 <= x3) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(void*)(x0 + 0xb6);
        if (((w4 >> 0) & 1) == 0) {
            x2 = x0 + 0x90;
            sub_365130("", 15, *(void*)(x2));
            goto label_31aa5c;
        } else {
            goto label_31aa18;
        }
    }
}

