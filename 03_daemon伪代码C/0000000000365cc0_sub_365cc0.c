// sub_365cc0 at 0x365cc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_365cc0()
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
    stack_10 = x30;
    stack_8 = x29;
    sub_365c40();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

