// sub_32dbe0 at 0x32dbe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32dbe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32dc30:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32dc08:
    x0 += 0x30;
    x1 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 0x28);
    if (x2 > 0x400 /* unsigned */) {
        sub_365130("", 0x17);
        goto label_32dc30;
    }
    goto label_32dc08;
}

