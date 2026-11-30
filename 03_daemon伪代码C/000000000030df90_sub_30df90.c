// sub_30df90 at 0x30df90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30df90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xb8);
    if (x1 == 0) {
        stack_10 = x28;
        x1 = stack_10;
    }
    x2 = *(void*)(x1 + 0x1b8);
    x2 -= x0;
    *(void*)(x1 + 0x1b8) = x2;
    if (((x2 >> 63) & 1) != 0) {
        sub_31b4b0(x1);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

