// sub_3693a0 at 0x3693a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3693a0(int64_t x0, int64_t x1)
{
    stack_e0 = x30;
    stack_8 = x29;
    stack_b8[0] = x0; stack_b8[1] = x1;
    while (true) {
        x0 = *(void*)(x28 + 0x30);
        x0 = *(void*)(x0 + 0xd0);
        x1 = *(void*)(x0 + 0x2550);
        x27 = *(void*)(x0 + 0x2558);
        x1 += x25;
        if (x1 > x27 /* unsigned */) {
            stack_8[0] = x2; stack_8[1] = x3;
            stack_18[0] = x4; stack_18[1] = x5;
            stack_28[0] = x6; stack_28[1] = x7;
            stack_38[0] = x8; stack_38[1] = x9;
            stack_48[0] = x10; stack_48[1] = x11;
            stack_58[0] = x12; stack_58[1] = x13;
            stack_68[0] = x14; stack_68[1] = x15;
            stack_78[0] = x19; stack_78[1] = x20;
            stack_88[0] = x21; stack_88[1] = x22;
            stack_98[0] = x23; stack_98[1] = x24;
            stack_a8[0] = x25; stack_a8[1] = x26;
            sub_36d2b0();
            x2 = stack_8[0]; x3 = stack_8[1];
            x4 = stack_18[0]; x5 = stack_18[1];
            x6 = stack_28[0]; x7 = stack_28[1];
            x8 = stack_38[0]; x9 = stack_38[1];
            x10 = stack_48[0]; x11 = stack_48[1];
            x12 = stack_58[0]; x13 = stack_58[1];
            x14 = stack_68[0]; x15 = stack_68[1];
            x19 = stack_78[0]; x20 = stack_78[1];
            x21 = stack_88[0]; x22 = stack_88[1];
            x23 = stack_98[0]; x24 = stack_98[1];
            x25 = stack_a8[0]; x26 = stack_a8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    *(void*)(x0 + 0x2550) = x1;
    x25 = x1 - x25;
    x0 = stack_b8[0]; x1 = stack_b8[1];
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

