// sub_34b2a0 at 0x34b2a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34b2a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_48 = x2;
    x3 = *(void*)(x0 + 8);
    x4 = *(void*)(x3 + 0x1b0);
    x5 = x4 - 16;
    x4 -= 0x18;
    *(void*)(x3 + 0x1b0) = x5;
    x3 = *(void*)(x0 + 8);
    x3 = *(void*)(x3 + 0x1a8);
    *(void*)(x5) = x3;
    x3 = *(void*)(x0 + 8);
    x3 = *(void*)(x3 + 0x1a0);
    *(void*)(x4) = x3;
    x1 = *(void*)(x2 + 0x110);
    x3 = *(void*)(x0 + 8);
    x3 = *(void*)(x3 + 0x1a8);
    x0 = sub_334e50(x2, x1, x3);
    if (((w0 >> 0) & 1) == 0) {
        x0 = stack_38;
    } else {
        x0 = stack_38;
        x1 = *(void*)(x0 + 8);
        x2 = stack_20;
        *(void*)(x1 + 0x1a8) = x2;
    }
    x1 = stack_48;
    x2 = *(void*)(x0 + 8);
    *(void*)(x2 + 0x198) = x1;
    x1 = &sub_366af0;
    x0 = *(void*)(x0 + 8);
    *(void*)(x0 + 0x1b8) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

