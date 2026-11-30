// sub_357610 at 0x357610, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357610()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_a0 = x30;
    stack_8 = x29;
    stack_c8 = x4;
    stack_b0 = x1;
    stack_c0 = x3;
    stack_b8 = x2;
    x6 = sp + 0x38;
    *(void*)(x6)[0] = xzr; *(void*)(x6)[1] = xzr;
    *(void*)(x6 + 16)[0] = xzr; *(void*)(x6 + 16)[1] = xzr;
    *(void*)(x6 + 0x20)[0] = xzr; *(void*)(x6 + 0x20)[1] = xzr;
    *(void*)(x6 + 0x30)[0] = xzr; *(void*)(x6 + 0x30)[1] = xzr;
    *(void*)(x6 + 0x40)[0] = xzr; *(void*)(x6 + 0x40)[1] = xzr;
    *(void*)(x6 + 0x50)[0] = xzr; *(void*)(x6 + 0x50)[1] = xzr;
    x1 = -1;
    sub_356850(x6, x1, x1, x1, x0, 2);
    sub_3571d0(sp + 0x38, stack_b0, stack_b8, stack_c0, stack_c8);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

