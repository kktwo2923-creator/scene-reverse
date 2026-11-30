// sub_30e000 at 0x30e000, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e000()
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
    stack_30 = x30;
    stack_8 = x29;
    x2 = x1 + x0;
    stack_18 = x2;
    while (true) {
        if (x1 >= x2 /* unsigned */) {
            break;
        } else {
            w3 = *(void*)(x28 + 0xb1);
            if (((w3 >> 0) & 1) != 0) {
                x0 += 0xc8;
                sub_369970(x0, x1);
                x1 = stack_20;
                x2 = stack_18;
            }
            x2 -= x1;
            x3 = x1 + 0x40000;
            stack_20 = x3;
            x3 = 0x40000;
            __asm("csel x1, x3, x2, hi");
            sub_36bf00(x1);
            x2 = stack_18;
            x1 = stack_20;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

