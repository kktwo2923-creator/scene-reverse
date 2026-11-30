// sub_30b6f0 at 0x30b6f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b6f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30b75c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_30b718:
    sub_3654d0(x0, x1);
    x0 = sub_30b4f0(stack_38, stack_40);
    sub_365740(w0);
    w0 = stack_27;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2);
    if (x28 == x2) {
        sub_365130("", 0x11);
        goto label_30b75c;
    }
    goto label_30b718;
}

