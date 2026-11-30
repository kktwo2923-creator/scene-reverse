// sub_31fc40 at 0x31fc40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31fc40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x3 = 0x400000;
    *(void*)(x0 + 16) = x3;
    x3 = -1;
    *(void*)(x0 + 0x58) = x3;
    x3 = x0 + 8;
    w4 = *(void*)(x0);
    x4 = -1;
    __asm("csel x4, x4, x1, lt");
    __asm("sbfiz x5, x4, #0x16, #0x20");
    __asm("lsr x5, x5, #0x1");
    x6 = -0x5c28f5c28f5c28f5;
    __asm("umulh x5, x5, x6");
    __asm("lsr x5, x5, #0x5");
    *(void*)(x0 + 16) = x5;
    *(void*)(x0) = w4;
    x4 = *(void*)(x3);
    if (((x2 >> 63) & 1) == 0) {
        *(void*)(x3) = x2;
    }
    sub_321030(x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

