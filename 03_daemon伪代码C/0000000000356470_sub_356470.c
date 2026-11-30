// sub_356470 at 0x356470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_78 = x2;
    sub_358bc0(x0, x1, 2, 1);
    x4 = *(uint64_t*)0x6be558;
    x5 = stack_78;
    x6 = *(void*)(x5 + 0x18);
    x7 = x5 + 0x63;
    x4 = x6 - x4;
    w6 = *(void*)(x7);
    __asm("ubfx x6, x6, #0x0, #0x8");
    if (w6 != 1) {
        x6 = 1;
    } else {
        w6 = *(void*)(x5 + 0x62);
        __asm("ubfiz x6, x6, #0x1, #0x8");
    }
    x3 = sp + 0x40;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16) = xzr;
    __asm("lsr x7, x4, #0xd");
    stack_40 = x7;
    x7 = *(void*)(x5 + 0x20);
    stack_48[0] = x7; stack_48[1] = x6;
    x4 = 3;
    sub_358eb0(x0, x1, -0x7f, x3, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

