// sub_336ab0 at 0x336ab0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336ab0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x117);
    x3 = x2 - 1;
    *(void*)(x1 + 0x117) = w3;
    __asm("ubfx x1, x2, #0x0, #0x8");
    if (w1 == 1) {
        x0 += 0x810;
        sub_30bda0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

