// sub_2ff2f0 at 0x2ff2f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2ff2f0()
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
    stack_30 = x30;
    stack_8 = x29;
    w4 = *(void*)(x0 + 2);
    __asm("ubfiz x5, x4, #0x1, #0xf");
    if (w5 > 0x400 /* unsigned */) {
        sub_2ff360();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        sub_2ff530(x0, x1, x2, x4 + x4);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

