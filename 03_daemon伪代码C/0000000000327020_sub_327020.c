// sub_327020 at 0x327020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_18 = xzr;
    x3 = sp + 0x20;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
    *(void*)(x3 + 0x20) = xzr;
    x4 = &sub_3270a0;
    stack_20[0] = x4; stack_20[1] = x0;
    x0 = sp + 0x18;
    stack_30[0] = x1; stack_30[1] = x0;
    sub_3699f0(x0, x1, w2, x3);
    x0 = stack_18;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

