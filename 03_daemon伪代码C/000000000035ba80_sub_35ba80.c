// sub_35ba80 at 0x35ba80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ba80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            stack_48[0] = x8; stack_48[1] = x9;
            stack_58[0] = x10; stack_58[1] = x11;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            x8 = stack_48[0]; x9 = stack_48[1];
            x10 = stack_58[0]; x11 = stack_58[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_60 = x1;
    stack_68[0] = x2; stack_68[1] = x3;
    stack_78[0] = x4; stack_78[1] = x5;
    stack_88[0] = x6; stack_88[1] = x7;
    stack_98[0] = x8; stack_98[1] = x9;
    stack_a8[0] = x10; stack_a8[1] = x11;
    x4 = stack_70[0]; x5 = stack_70[1];
    x6 = stack_60;
    stack_30 = x6;
    if (x5 > 0x400) {
        x7 = x5 - 0x400;
        x4 += x7;
        x5 = 0x400;
    }
    stack_58 = x0;
    x6 = x0 & 1;
    x6 = 0x140;
    __asm("csel x6, x6, xzr, ne");
    x7 += 0xe80;
    x6 = x7 + x6;
    stack_40 = x6;
    x0 = sub_35c2a0(x6, x0, x4, x5);
    stack_28 = x0;
    x4 = stack_80[0]; x5 = stack_80[1];
    if (x5 > 0x400) {
        x6 = x5 - 0x400;
        x4 += x6;
        x5 = 0x400;
    }
    x6 = stack_90;
    x0 = sub_35c2a0(stack_40, stack_58, x4, x5, x4, x5, x6);
    x1 = stack_28;
    x2 = x0;
    x3 = stack_38;
    x0 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

