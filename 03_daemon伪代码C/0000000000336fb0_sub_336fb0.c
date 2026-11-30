// sub_336fb0 at 0x336fb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336fb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_28[0] = x0; stack_28[1] = x1;
    x0 = stack_28[0]; x1 = stack_28[1];
    sub_336b10(x0, x1, stack_30);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

