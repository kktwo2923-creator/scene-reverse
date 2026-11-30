// sub_3598b0 at 0x3598b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3598b0()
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
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x4 = *(void*)(x0 + 0xd0);
    stack_50 = x4;
    x4 = x1 & 1;
    sub_358bc0(x0, x1, 3, 2, x4);
    x4 = stack_50;
    x27 = *(void*)(x4);
    x5 = 0x11e8;
    x5 = x4 + x5;
    x6 = stack_38;
    x7 = *(void*)(x5 + (x6 << 3));
    x7 += 1;
    *(void*)(x5 + (x6 << 3)) = x7;
    stack_40[0] = xzr; stack_40[1] = xzr;
    x4 = *(void*)(x4);
    stack_40[0] = x4; stack_40[1] = x7;
    x4 = 2;
    sub_358eb0(x0, x1, 10, sp + 0x40, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

