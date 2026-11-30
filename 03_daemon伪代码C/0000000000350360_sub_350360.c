// sub_350360 at 0x350360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_350360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30, x4, x5, x6);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_70 = x1;
    stack_80 = x3;
    stack_90 = x5;
    stack_28[0] = x1; stack_28[1] = x2;
    stack_38[0] = x3; stack_38[1] = x4;
    stack_48[0] = x5; stack_48[1] = x6;
    x2 = 3;
    sub_350110(x0, sp + 0x28, x2, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

