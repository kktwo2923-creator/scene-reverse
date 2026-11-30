// sub_329ee0 at 0x329ee0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_329ee0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32a2f4:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
    stack_48 = x0;
    x3 += 0x960;
    x27 = *(void*)(x3 + (x5 << 3));
    goto *x27; /* computed jump */
    stack_40 = x30;
    stack_8 = x29;
    w5 = *(void*)(x0 + 16);
    x5 -= 1;
    if (x5 > 9 /* unsigned */) {
        sub_365130("", 16);
        goto label_32a2f4;
    }
    stack_48 = x0;
    x3 += 0x960;
    x27 = *(void*)(x3 + (x5 << 3));
    goto *x27; /* computed jump */
}

