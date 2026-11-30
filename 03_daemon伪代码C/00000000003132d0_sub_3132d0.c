// sub_3132d0 at 0x3132d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3132d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_313330:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_313300:
    stack_8[0] = x2; stack_8[1] = x1;
    x0 = 15;
    sub_36cbd0(w0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = x0;
    x3 = *(uint64_t*)0x6e6748;
    x3 -= 1;
    if ((x0 & x3) != 0) {
        sub_365130("", 0x19);
        goto label_313330;
    }
    goto label_313300;
}

