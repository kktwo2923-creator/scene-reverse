// sub_359ce0 at 0x359ce0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359ce0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_359d48:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_359d10:
    x0 = 1;
    x27 = x2 + 0x1000;
    *(void*)(x27 + 0x200) = w0;
    x27 = x2 + 0x208;
    x27 += 0x1000;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x2 = *(void*)(x0 + 0xd0);
    x27 = *(void*)(x2);
    x27 = x2 + 0x1000;
    w3 = *(void*)(x27 + 0x200);
    if (((w3 >> 0) & 1) != 0) {
        sub_365130("", 0x18);
        goto label_359d48;
    }
    goto label_359d10;
}

