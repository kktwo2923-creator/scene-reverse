// sub_313350 at 0x313350, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_313350()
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
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_60 = x0;
    x2 = 0xe2;
    stack_10[0] = x0; stack_10[1] = x1;
    stack_20[0] = xzr; stack_20[1] = xzr;
    stack_30[0] = xzr; stack_30[1] = xzr;
    sub_2f9e40(x0, x1, x2);
    x0 = stack_78;
    x1 = stack_80;
    stack_8[0] = x0; stack_8[1] = x1;
    x0 = 4;
    sub_36cbd0(w0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

