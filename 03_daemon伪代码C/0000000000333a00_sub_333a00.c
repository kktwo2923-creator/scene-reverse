// sub_333a00 at 0x333a00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333a00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_90 = x30;
    stack_8 = x29;
    x0 = sp + 0x20;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
    *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
    *(void*)(x0 + 0x60) = xzr;
    x3 = 1;
    sub_333aa0(x0, stack_0, sp + 0x90, w3);
    while (true) {
        sub_333c00(sp + 0x20);
        if (((w1 >> 0) & 1) != 0) {
            x26 = x0;
            (*x1)(x0, *(void*)(x0));
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

