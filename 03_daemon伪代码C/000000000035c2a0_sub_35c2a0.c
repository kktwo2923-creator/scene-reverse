// sub_35c2a0 at 0x35c2a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35c2a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_78[0] = x2; stack_78[1] = x3;
    x27 = *(void*)(x0);
    x0 += 16;
    sub_358ff0(x0, x2, x3);
    if (((w1 >> 0) & 1) != 0) {
        stack_28 = x0;
        x1 = &sub_35c340;
        stack_30 = x1;
        x1 = stack_68;
        x2 = stack_70;
        stack_38[0] = x1; stack_38[1] = x2;
        x1 = sp + 0x78;
        stack_48[0] = x0; stack_48[1] = x1;
        x0 = sp + 0x30;
        sub_3699f0(x0);
        x0 = stack_28;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

