// sub_336c50 at 0x336c50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336c50()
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
    x0 += 0xcc8;
    sub_336fb0(x0, 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

