// sub_352ab0 at 0x352ab0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_352ab0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = x3;
            sub_369b70(x0, x1, w2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            x3 = stack_20;
            w4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    w5 = *(void*)(x0 + 0x1c);
    if (w2 < w5 /* unsigned */) {
        x5 = x0 + 0x2b;
        __asm("ubfiz x6, x2, #0x2, #0x20");
        x6 += 1;
        sub_352240(x0, x1, *(void*)(x5 + x6));
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = -1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

