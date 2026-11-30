// sub_333010 at 0x333010, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333010()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_333058:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x2 = x28;
    if (x2 != 0) {
        x2 = *(void*)(x2 + 0x30);
        if (x2 != 0) {
            x2 = *(void*)(x2 + 0xf0);
            if (w2 != 0) {
                sub_365130();
                goto label_333058;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

