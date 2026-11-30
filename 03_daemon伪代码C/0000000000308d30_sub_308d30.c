// sub_308d30 at 0x308d30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_308d30()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    stack_30 = x1;
    if (x0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x0 + 16);
        __asm("ubfx x2, x2, #0x5, #0x6");
        x3 += 0x300;
        x27 = *(void*)(x3 + (x2 << 3));
        goto *x27; /* computed jump */
    }
}

