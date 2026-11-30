// sub_336a30 at 0x336a30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336a30()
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
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x2 = *(void*)(x1 + 0x117);
    x3 = x2 + 1;
    *(void*)(x1 + 0x117) = w3;
    __asm("ubfx x2, x2, #0x0, #0x8");
    if (w2 == 0) {
        x0 += 0x810;
        sub_30b8d0(x0, x1);
        x1 = stack_10;
    }
    x0 = *(void*)(x1 + 0x108);
    x0 -= 1;
    *(void*)(x1 + 0x108) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

